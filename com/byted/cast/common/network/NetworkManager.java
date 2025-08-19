package com.byted.cast.common.network;

import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.network.NetworkChangeReceiver;
import com.byted.cast.common.network.NetworkManager;
import com.byted.cast.common.network.NetworkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* loaded from: classes41.dex */
public final class NetworkManager {
    public static NetworkChangeReceiver sNetworkChangeReceiver;
    public static final String TAG = "NetworkManager";
    public static boolean sIsConnected = false;
    public static PriorityBlockingQueue<NetworkMonitor> sMonitorList = new PriorityBlockingQueue<>();
    public static List<ContextManager.CastContext> sCastContextList = new CopyOnWriteArrayList();
    public static NetworkUtil.NetworkType sOldNetworkType = NetworkUtil.NetworkType.UNKNOWN;
    public static String sCurIp = "";
    public static AtomicInteger sMonitorRefCount = new AtomicInteger();

    public static List<ContextManager.CastContext> getCastContextList() {
        return sCastContextList;
    }

    /* renamed from: com.byted.cast.common.network.NetworkManager$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType;

        static {
            int[] iArr = new int[NetworkUtil.NetworkType.values().length];
            $SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType = iArr;
            try {
                iArr[NetworkUtil.NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType[NetworkUtil.NetworkType.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType[NetworkUtil.NetworkType.WIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType[NetworkUtil.NetworkType.HOTSPOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static boolean isEnableClearCurrentIpWhenNetLost() {
        while (true) {
            boolean z = true;
            for (ContextManager.CastContext castContext : sCastContextList) {
                if (!z || !ContextManager.getConfigManager(castContext).getInitConfig().isEnableClearCurrentIpWhenNetLost()) {
                    z = false;
                }
            }
            return z;
        }
    }

    /* renamed from: com.byted.cast.common.network.NetworkManager$1, reason: invalid class name */
    public class AnonymousClass1 implements NetworkChangeReceiver.NetworkChangeListener {
        public final /* synthetic */ Context val$appContext;

        public AnonymousClass1(Context context) {
            this.val$appContext = context;
        }

        @Override // com.byted.cast.common.network.NetworkChangeReceiver.NetworkChangeListener
        public void onAvailable(Network network) {
            Dispatcher dispatcher = Dispatcher.getInstance();
            final Context context = this.val$appContext;
            dispatcher.runOnByteCastThread(new Runnable() { // from class: X.1A1A
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    NetworkManager.AnonymousClass1.lambda$onAvailable$2(context);
                }
            });
        }

        @Override // com.byted.cast.common.network.NetworkChangeReceiver.NetworkChangeListener
        public void onLost(Network network) {
            Dispatcher dispatcher = Dispatcher.getInstance();
            final Context context = this.val$appContext;
            dispatcher.runOnByteCastThread(new Runnable() { // from class: X.1A1B
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    NetworkManager.AnonymousClass1.lambda$onLost$1(context);
                }
            });
        }

        public static /* synthetic */ void lambda$onLost$1(Context context) throws JSONException {
            CastLogger.getInstance().i(NetworkManager.TAG, "onLost");
            NetworkUtil.updateInstantNetworkInfo(context);
            NetworkUtil.updateExtraNetworkInfo(context);
            NetworkManager.notifyNetworkLost(NetworkManager.generateMonitorType(NetworkManager.sOldNetworkType), NetworkManager.sOldNetworkType);
        }

        public static /* synthetic */ void lambda$onAvailable$2(Context context) throws JSONException {
            CastLogger castLogger = CastLogger.getInstance();
            String str = NetworkManager.TAG;
            castLogger.i(str, "onAvailable");
            NetworkUtil.updateInstantNetworkInfo(context);
            NetworkUtil.updateExtraNetworkInfo(context);
            NetworkUtil.NetworkType currentNetworkType = NetworkUtil.getCurrentNetworkType(context);
            CastLogger castLogger2 = CastLogger.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curNetworkType: ");
            sb.append(currentNetworkType);
            castLogger2.i(str, StringBuilderCache.release(sb));
            if (currentNetworkType == NetworkUtil.NetworkType.WIFI || currentNetworkType == NetworkUtil.NetworkType.MOBILE) {
                NetworkManager.notifyNetworkAvailable(NetworkManager.generateMonitorType(currentNetworkType), NetworkManager.sOldNetworkType, currentNetworkType);
            }
            NetworkManager.sOldNetworkType = currentNetworkType;
        }

        @Override // com.byted.cast.common.network.NetworkChangeReceiver.NetworkChangeListener
        public void onReceive(Context context, final Intent intent) {
            Dispatcher dispatcher = Dispatcher.getInstance();
            final Context context2 = this.val$appContext;
            dispatcher.runOnByteCastThread(new Runnable() { // from class: X.1A19
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    NetworkManager.AnonymousClass1.lambda$onReceive$0(intent, context2);
                }
            });
        }

        public static /* synthetic */ void lambda$onReceive$0(Intent intent, Context context) throws JSONException {
            String action = intent.getAction();
            CastLogger castLogger = CastLogger.getInstance();
            String str = NetworkManager.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive: ");
            sb.append(action);
            castLogger.i(str, StringBuilderCache.release(sb));
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
                int intExtra = intent.getIntExtra("wifi_state", 0);
                CastLogger castLogger2 = CastLogger.getInstance();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceive, network changed, wifiState: ");
                sb2.append(intExtra);
                castLogger2.i(str, StringBuilderCache.release(sb2));
                if (intExtra != 0 && intExtra != 1) {
                    if (intExtra != 3) {
                        if (intExtra != 4) {
                            return;
                        }
                    } else {
                        if (NetworkManager.sIsConnected) {
                            return;
                        }
                        NetworkManager.sIsConnected = true;
                        CastLogger.getInstance().i(str, "onReceive, wifiState network available");
                        return;
                    }
                }
                if (!NetworkManager.sIsConnected) {
                    return;
                }
                NetworkManager.sIsConnected = false;
                CastLogger.getInstance().i(str, "onReceive, wifiState network lost");
                return;
            }
            NetworkUtil.updateInstantNetworkInfo(context);
            NetworkUtil.updateExtraNetworkInfo(context);
            NetworkUtil.NetworkType currentNetworkType = NetworkUtil.getCurrentNetworkType(context);
            CastLogger castLogger3 = CastLogger.getInstance();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("curNetworkType: ");
            sb3.append(currentNetworkType);
            castLogger3.i(str, StringBuilderCache.release(sb3));
            if (currentNetworkType != NetworkUtil.NetworkType.WIFI && currentNetworkType != NetworkUtil.NetworkType.MOBILE) {
                NetworkManager.notifyNetworkLost(NetworkManager.generateMonitorType(NetworkManager.sOldNetworkType), NetworkManager.sOldNetworkType);
            } else {
                NetworkManager.notifyNetworkAvailable(NetworkManager.generateMonitorType(currentNetworkType), NetworkManager.sOldNetworkType, currentNetworkType);
            }
            NetworkManager.sOldNetworkType = currentNetworkType;
        }
    }

    public static int generateMonitorType(NetworkUtil.NetworkType networkType) {
        int i = AnonymousClass4.$SwitchMap$com$byted$cast$common$NetworkUtil$NetworkType[networkType.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            if (i != 4) {
                return 0;
            }
            return 8;
        }
        return 4;
    }

    public static void appendMonitor(NetworkMonitor networkMonitor) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendMonitor: ");
        sb.append(networkMonitor);
        castLogger.i(str, StringBuilderCache.release(sb));
        if (networkMonitor == null) {
            return;
        }
        sMonitorList.offer(networkMonitor);
    }

    public static void removeMonitor(NetworkMonitor networkMonitor) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMonitor: ");
        sb.append(networkMonitor);
        castLogger.i(str, StringBuilderCache.release(sb));
        if (networkMonitor == null) {
            return;
        }
        sMonitorList.remove(networkMonitor);
    }

    public static synchronized void stop(ContextManager.CastContext castContext) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop: ");
        sb.append(castContext);
        castLogger.i(str, StringBuilderCache.release(sb));
        sCastContextList.remove(castContext);
        if (sMonitorRefCount.compareAndSet(1, 0)) {
            NetworkChangeReceiver networkChangeReceiver = sNetworkChangeReceiver;
            if (networkChangeReceiver != null) {
                networkChangeReceiver.unRegister();
            }
        } else if (sMonitorRefCount.get() > 1) {
            sMonitorRefCount.getAndDecrement();
        } else {
            sMonitorRefCount.set(0);
        }
    }

    public static void notifyNetworkLost(int i, NetworkUtil.NetworkType networkType) throws JSONException {
        NetworkMonitor.INetworkChangeListener networkChangeListener;
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyNetworkLost: ");
        sb.append(i);
        sb.append(", oldNetworkType: ");
        sb.append(networkType);
        castLogger.i(str, StringBuilderCache.release(sb));
        if (!isEnableClearCurrentIpWhenNetLost()) {
            sCurIp = "";
        }
        CastLogger.getInstance().i(str, "doNotifyNetworkLost");
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(sMonitorList);
        while (!priorityBlockingQueue.isEmpty()) {
            NetworkMonitor networkMonitor = (NetworkMonitor) priorityBlockingQueue.poll();
            if (networkMonitor != null && (networkMonitor.getMonitorType() & i) != 0 && (networkChangeListener = networkMonitor.getNetworkChangeListener()) != null) {
                networkChangeListener.onLost(networkType);
            }
        }
        Iterator<ContextManager.CastContext> it = sCastContextList.iterator();
        while (it.hasNext()) {
            sendNetworkEvent(it.next(), "lost", networkType);
        }
    }

    public static synchronized void start(Context context, ContextManager.CastContext castContext) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(castContext);
        castLogger.i(str, StringBuilderCache.release(sb));
        sCastContextList.add(castContext);
        if (sMonitorRefCount.getAndIncrement() != 0) {
            return;
        }
        NetworkUtil.checkAndCreateUpdateThread();
        NetworkUtil.updateInstantNetworkInfo(context);
        NetworkUtil.updateExtraNetworkInfo(context);
        if (sNetworkChangeReceiver == null) {
            sNetworkChangeReceiver = new NetworkChangeReceiver(context, new AnonymousClass1(context));
        }
        sNetworkChangeReceiver.register();
        sOldNetworkType = NetworkUtil.getCurrentNetworkType(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(NetworkUtil.getLocalIpAddr(castContext));
        sb2.append("");
        sCurIp = StringBuilderCache.release(sb2);
    }

    public static void sendNetworkEvent(ContextManager.CastContext castContext, String str, NetworkUtil.NetworkType networkType) throws JSONException {
        Config initConfig = ContextManager.getConfigManager(castContext).getInitConfig();
        CastMonitor monitor = ContextManager.getMonitor(castContext);
        String strName = networkType.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid:");
        sb.append(initConfig.getAppId());
        sb.append(",did:");
        sb.append(initConfig.getDeviceId());
        monitor.sendByteCastNetworkEvent(str, strName, StringBuilderCache.release(sb));
        if (TextUtils.equals("source", monitor.role)) {
            ContextManager.getTeaEventTrack(castContext).trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_NETWORK, new HashMap<String, String>(str, networkType) { // from class: com.byted.cast.common.network.NetworkManager.2
                public final /* synthetic */ NetworkUtil.NetworkType val$networkType;
                public final /* synthetic */ String val$state;

                {
                    this.val$state = str;
                    this.val$networkType = networkType;
                    put("state", str);
                    put("net_type", networkType.name());
                }
            });
        } else {
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_NETWORK, new HashMap<String, String>(str, networkType) { // from class: com.byted.cast.common.network.NetworkManager.3
                public final /* synthetic */ NetworkUtil.NetworkType val$networkType;
                public final /* synthetic */ String val$state;

                {
                    this.val$state = str;
                    this.val$networkType = networkType;
                    put("state", str);
                    put("net_type", networkType.name());
                }
            });
        }
    }

    public static void notifyNetworkAvailable(int i, NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) throws JSONException {
        NetworkMonitor.INetworkChangeListener networkChangeListener;
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyNetworkAvailable: ");
        sb.append(i);
        sb.append(", oldNetworkType: ");
        sb.append(networkType);
        sb.append(", newNetworkType: ");
        sb.append(networkType2);
        castLogger.i(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(NetworkUtil.getLocalIpAddr(null));
        sb2.append("");
        String strRelease = StringBuilderCache.release(sb2);
        if (TextUtils.equals(sCurIp, strRelease)) {
            return;
        }
        sCurIp = strRelease;
        CastLogger.getInstance().i(str, "doNotifyNetworkAvailable");
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(sMonitorList);
        while (!priorityBlockingQueue.isEmpty()) {
            NetworkMonitor networkMonitor = (NetworkMonitor) priorityBlockingQueue.poll();
            if (networkMonitor != null && (networkMonitor.getMonitorType() & i) != 0 && (networkChangeListener = networkMonitor.getNetworkChangeListener()) != null) {
                networkChangeListener.onAvailable(networkType, networkType2);
            }
        }
        Iterator<ContextManager.CastContext> it = sCastContextList.iterator();
        while (it.hasNext()) {
            sendNetworkEvent(it.next(), "changed", networkType2);
        }
    }
}
