package Y;

import X.AbstractC2211781Baf;
import X.C0IQJ;
import X.C2212041Bb5;
import X.C2212221BbN;
import X.C2212321BbX;
import X.C2215071Bfy;
import X.C2215121Bg3;
import X.C2215151Bg6;
import X.C2215161Bg7;
import X.C2231721CGh;
import android.media.AudioTrack;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.async.ConcurrentSubject;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.bean.SinkInfoBean;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.ConfigManager;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.network.NetworkManager;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.performance.CrashUtil;
import com.byted.cast.common.pin.QRPinEventTrack;
import com.byted.cast.common.sink.CallbackServerInfo;
import com.byted.cast.common.sink.IServer;
import com.byted.cast.common.sink.ServiceInfo;
import com.byted.cast.common.source.IClient;
import com.byted.cast.common.source.IPlayerListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xelement.webview.api.LynxWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.SeedlingCardWidgetProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.cast.sink.api.ByteCastSink;
import com.ss.cast.source.ByteCastSourceImpl;
import com.ss.cast.source.Experiment;
import com.ss.cast.source.MirrorController;
import com.ss.cast.source.PlayerController;
import com.ss.cast.source.api.ByteCastSource;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ARunnableS383S0100000_47 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((DmtTextView) aRunnableS383S0100000_47.l0).lambda$setText$0();
    }

    public static final void run$1(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((DmtTextView) aRunnableS383S0100000_47.l0).lambda$onDraw$1();
    }

    public static final void run$16(ARunnableS383S0100000_47 aRunnableS383S0100000_47) throws JSONException {
        ((MirrorController) aRunnableS383S0100000_47.l0).LIZJ();
    }

    public static final void run$2(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        SeedlingCardWidgetProvider.m746onCreate$lambda0((SeedlingCardWidgetProvider) aRunnableS383S0100000_47.l0);
    }

    public static final void run$28(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        LynxWebView.m570onNodeReady$lambda2((LynxWebView) aRunnableS383S0100000_47.l0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$21(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((AbstractC2211781Baf) aRunnableS383S0100000_47.l0).LIZ();
    }

    public static final void run$3(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        C2231721CGh.LJIILIIL((File) aRunnableS383S0100000_47.l0);
    }

    public static final void run$11(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS383S0100000_47.l0;
        byteCastSource.LIZ.stopBrowse();
        byteCastSource.LIZ.setShouldRestartBrowse(false);
    }

    public static final void run$12(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS383S0100000_47.l0;
        byteCastSource.LIZ.startBrowse();
        byteCastSource.LIZ.setShouldRestartBrowse(true);
    }

    public static final void run$13(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IInitListener iInitListener = (IInitListener) aRunnableS383S0100000_47.l0;
        if (iInitListener != null) {
            iInitListener.onSuccess();
        }
    }

    public static final void run$15(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((Experiment.DetectListener) aRunnableS383S0100000_47.l0).onFailure(3, null);
    }

    public static final void run$17(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((PlayerController) aRunnableS383S0100000_47.l0).LJFF(210010, 210015);
    }

    public static final void run$18(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((PlayerController) aRunnableS383S0100000_47.l0).LJFF(210010, 210016);
    }

    public static final void run$22(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onPause();
        }
    }

    public static final void run$23(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onPlayCommandSuccess();
        }
    }

    public static final void run$24(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onStart();
        }
    }

    public static final void run$25(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onCompletion();
        }
    }

    public static final void run$26(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onLoading();
        }
    }

    public static final void run$27(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS383S0100000_47.l0;
        if (iPlayerListener != null) {
            iPlayerListener.onStop();
        }
    }

    public static final void run$7(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        IInitListener iInitListener = (IInitListener) aRunnableS383S0100000_47.l0;
        if (iInitListener != null) {
            iInitListener.onSuccess();
        }
    }

    public static final void run$14(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        ((ByteCastSourceImpl) aRunnableS383S0100000_47.l0).LJJJJZ.onBrowse(17100002, new ArrayList());
    }

    public static final void run$9(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        CastLogger castLogger = ((ByteCastSourceImpl) aRunnableS383S0100000_47.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current process fds info:");
        sb.append(CrashUtil.getFds());
        castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
    }

    public static final void run$10(ARunnableS383S0100000_47 aRunnableS383S0100000_47) throws JSONException {
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS383S0100000_47.l0;
        ByteCastSourceImpl byteCastSourceImpl = byteCastSource.LIZ;
        byteCastSourceImpl.LIZJ.sendByteCastSourceEvent("bytecast_unbind_sdk", "", null, "");
        byteCastSourceImpl.LIZIZ.d("ByteCastSourceImpl", "destroy");
        byteCastSourceImpl.stopBrowse();
        if (byteCastSourceImpl.LJJJJZ != null) {
            byteCastSourceImpl.LJIL.execute(new ARunnableS383S0100000_47(byteCastSourceImpl, 14));
        }
        ICastSource iCastSource = byteCastSourceImpl.LJII;
        if (iCastSource != null) {
            iCastSource.destroy();
        }
        ICastSource iCastSource2 = byteCastSourceImpl.LJFF;
        if (iCastSource2 != null) {
            iCastSource2.destroy();
        }
        ICastSource iCastSource3 = byteCastSourceImpl.LJIIIIZZ;
        if (iCastSource3 != null) {
            iCastSource3.destroy();
        }
        ICastSource iCastSource4 = byteCastSourceImpl.LJIIIZ;
        if (iCastSource4 != null) {
            iCastSource4.destroy();
        }
        if (byteCastSourceImpl.LJI != null && byteCastSourceImpl.LIZ.getInitConfig().getLocalProtocols() != null && byteCastSourceImpl.LIZ.getInitConfig().getLocalProtocols().contains("LeLink")) {
            byteCastSourceImpl.LJI.destroy();
        }
        ICastSource iCastSource5 = byteCastSourceImpl.LJIIJ;
        if (iCastSource5 != null) {
            iCastSource5.destroy();
        }
        ICastSource iCastSource6 = byteCastSourceImpl.LJIIJJI;
        if (iCastSource6 != null) {
            iCastSource6.destroy();
        }
        ICastSource iCastSource7 = byteCastSourceImpl.LJIIL;
        if (iCastSource7 != null) {
            iCastSource7.destroy();
        }
        ICastSource iCastSource8 = byteCastSourceImpl.LJIILIIL;
        if (iCastSource8 != null) {
            iCastSource8.destroy();
        }
        ICastAuth iCastAuth = byteCastSourceImpl.LJJ;
        if (iCastAuth != null) {
            iCastAuth.destroy();
        }
        byteCastSourceImpl.LIZ.destroy();
        ConcurrentSubject<C2212321BbX> concurrentSubject = byteCastSourceImpl.LJJIIZI;
        if (concurrentSubject != null) {
            concurrentSubject.destroy();
            byteCastSourceImpl.LJJIIZI = null;
        }
        IClient iClient = byteCastSourceImpl.LJIILL;
        if (iClient != null) {
            iClient.destroy();
        }
        C2212221BbN c2212221BbN = byteCastSourceImpl.LJIILLIIL;
        if (c2212221BbN != null) {
            c2212221BbN.LIZ();
        }
        ScheduledExecutorService scheduledExecutorService = byteCastSourceImpl.LJJJI;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            byteCastSourceImpl.LJJJI = null;
        }
        ICastSource iCastSource9 = byteCastSourceImpl.LJIILJJIL;
        if (iCastSource9 != null) {
            iCastSource9.destroy();
        }
        ContextManager.clear(byteCastSourceImpl.LJJJJJL);
        byteCastSourceImpl.LJJIIZ.resetSinkDeviceInfo();
        NetworkManager.stop(byteCastSourceImpl.LJJJJJL);
        byteCastSource.LIZ.setShouldRestartBrowse(false);
    }

    public static final void run$19(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        C2215071Bfy c2215071Bfy = (C2215071Bfy) aRunnableS383S0100000_47.l0;
        c2215071Bfy.getClass();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (C2215071Bfy.class) {
            while (!c2215071Bfy.LIZJ.isEmpty() && jCurrentTimeMillis - ((C2215121Bg3) ((LinkedBlockingQueue) c2215071Bfy.LIZJ).peek()).LJII > c2215071Bfy.LIZ) {
                linkedBlockingQueue.offer(((LinkedBlockingQueue) c2215071Bfy.LIZJ).peek());
                ((LinkedBlockingQueue) c2215071Bfy.LIZJ).poll();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioTrackPool log: exist audioTrack after check expire:");
        sb.append(((LinkedBlockingQueue) c2215071Bfy.LIZJ).size());
        sb.append(", clean size:");
        sb.append(linkedBlockingQueue.size());
        C0IQJ.LIZJ(c2215071Bfy, "AudioTrackPool", StringBuilderCache.release(sb));
        while (!linkedBlockingQueue.isEmpty()) {
            AudioTrack audioTrack = ((C2215121Bg3) linkedBlockingQueue.poll()).LIZ;
            if (audioTrack != null) {
                c2215071Bfy.LIZJ(audioTrack);
            }
        }
    }

    public static final void run$20(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        C2215151Bg6 c2215151Bg6 = (C2215151Bg6) aRunnableS383S0100000_47.l0;
        c2215151Bg6.getClass();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (C2215161Bg7.class) {
            while (!c2215151Bg6.LIZJ.isEmpty() && jCurrentTimeMillis - ((C2215161Bg7) ((LinkedBlockingQueue) c2215151Bg6.LIZJ).peek()).LIZJ > c2215151Bg6.LIZ) {
                linkedBlockingQueue.offer(((LinkedBlockingQueue) c2215151Bg6.LIZJ).peek());
                ((LinkedBlockingQueue) c2215151Bg6.LIZJ).poll();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exist direct buffer after check expire:");
        sb.append(((LinkedBlockingQueue) c2215151Bg6.LIZJ).size());
        sb.append(", clean size:");
        sb.append(linkedBlockingQueue.size());
        C0IQJ.LIZJ(c2215151Bg6, "DirectBufferPool", StringBuilderCache.release(sb));
        while (!linkedBlockingQueue.isEmpty()) {
            ByteBuffer byteBuffer = ((C2215161Bg7) linkedBlockingQueue.poll()).LIZ;
            if (byteBuffer != null) {
                c2215151Bg6.LIZ(byteBuffer);
            }
        }
    }

    public static final void run$4(ARunnableS383S0100000_47 aRunnableS383S0100000_47) throws JSONException {
        C2212041Bb5 c2212041Bb5 = ((ByteCastSink) aRunnableS383S0100000_47.l0).LIZ;
        c2212041Bb5.getClass();
        Logger.i("ByteCastSinkImpl", "deInit");
        ContextManager.getMonitor(c2212041Bb5.LJJIL).sendByteCastSinkEvent("bytecast_unbind_sdk", "", (String) null, (String) null);
        ((HashMap) c2212041Bb5.LJIILJJIL).clear();
        for (String str : ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet()) {
            ICastSink iCastSink = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" deInit");
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
            iCastSink.destroy();
        }
        IServer iServer = c2212041Bb5.LJIIJ;
        if (iServer != null) {
            iServer.deInit();
        }
        NetworkMonitor networkMonitor = c2212041Bb5.LJJIJLIJ;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
        ICastAuth iCastAuth = c2212041Bb5.LJIJI;
        if (iCastAuth != null) {
            iCastAuth.destroy();
        }
        synchronized (c2212041Bb5.LJJIIZ) {
            ConcurrentSubject<CallbackServerInfo> concurrentSubject = c2212041Bb5.LJJIIJZLJL;
            if (concurrentSubject != null) {
                concurrentSubject.destroy();
                c2212041Bb5.LJJIIJZLJL = null;
            }
        }
        ConfigManager.getInstance().destroy();
        ScheduledExecutorService scheduledExecutorService = c2212041Bb5.LJJIJIIJI;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            c2212041Bb5.LJJIJIIJI = null;
        }
        NetworkManager.stop(c2212041Bb5.LJJIL);
    }

    public static final void run$6(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        C2212041Bb5 c2212041Bb5 = ((ByteCastSink) aRunnableS383S0100000_47.l0).LIZ;
        synchronized (c2212041Bb5) {
            if (c2212041Bb5.LJJIIZI && !c2212041Bb5.LJJIJIL) {
                c2212041Bb5.LJJIJIL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopServer, castSinkMap size:");
                sb.append(((ConcurrentHashMap) c2212041Bb5.LJIIJJI).size());
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
                ContextManager.getMonitor(c2212041Bb5.LJJIL).sendByteCastSinkEvent("bytecast_stop_server", "", (String) null, (String) null);
                for (String str : ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet()) {
                    ICastSink iCastSink = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(str);
                    if (iCastSink != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" stopServer");
                        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
                        if (!TextUtils.equals(str, "BDLink") && !TextUtils.equals(str, "BDDLNA") && !TextUtils.equals(str, "ByteLink") && !TextUtils.equals(str, "LeLink")) {
                            iCastSink.stopServer();
                        }
                    }
                }
                c2212041Bb5.LJJIIZI = false;
                Logger.i("ByteCastSinkImpl", "stopServer out");
                Dispatcher.getInstance().printThreadPool(null, "sink", "stop server");
                return;
            }
            Logger.d("ByteCastSinkImpl", "stopServer, service not start or has stopped server.");
        }
    }

    public static final void run$5(ARunnableS383S0100000_47 aRunnableS383S0100000_47) {
        C2212041Bb5 c2212041Bb5 = ((ByteCastSink) aRunnableS383S0100000_47.l0).LIZ;
        c2212041Bb5.getClass();
        String serviceName = ConfigManager.getInstance().getInitConfig().getServiceName();
        if (TextUtils.isEmpty(serviceName)) {
            serviceName = "ByteCast";
        }
        synchronized (c2212041Bb5) {
            if (c2212041Bb5.LJJIIZI) {
                Logger.d("ByteCastSinkImpl", "startServer, service already start");
                if (((ConcurrentHashMap) c2212041Bb5.LJIIJJI).containsKey("ChromeCast")) {
                    c2212041Bb5.LJII.startServer(serviceName);
                }
                return;
            }
            c2212041Bb5.LJJIJIL = false;
            c2212041Bb5.LJJIIZI = true;
            ContextManager.getMonitor(c2212041Bb5.LJJIL).sendByteCastSinkEvent("bytecast_start_server", "", (String) null, (String) null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startServer serviceName:");
            sb.append(serviceName);
            sb.append(", verify:");
            sb.append(c2212041Bb5.LJJIJ);
            sb.append(", gitInfo:");
            sb.append("1.19108c1");
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
            c2212041Bb5.LJIJJLI = serviceName;
            if (c2212041Bb5.LJJIJ) {
                c2212041Bb5.LIZJ();
                for (String str : ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet()) {
                    ICastSink iCastSink = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(str);
                    if (iCastSink != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" startServer serviceName:");
                        sb2.append(serviceName);
                        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
                        if (!TextUtils.equals(str, "BDLink") && !TextUtils.equals(str, "BDDLNA") && !TextUtils.equals(str, "ByteLink") && !TextUtils.equals(str, "LeLink")) {
                            iCastSink.startServer(serviceName);
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startServer, protocols:");
                sb3.append(c2212041Bb5.LJIJJ);
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb3));
                Dispatcher.getInstance().printThreadPool(null, "sink", "start server");
            }
        }
    }

    public static final void run$8(ARunnableS383S0100000_47 aRunnableS383S0100000_47) throws JSONException {
        String privateChannel;
        String string;
        String str;
        C2212041Bb5 c2212041Bb5 = (C2212041Bb5) aRunnableS383S0100000_47.l0;
        c2212041Bb5.getClass();
        Logger.d("ByteCastSinkImpl", "requestQRPingInfo QRPingTask");
        QRPinEventTrack.trackGenerateLinkInfo("", "0", "", "", "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SinkInfoBean sinkInfoBean = new SinkInfoBean();
        Config initConfig = ConfigManager.getInstance().getInitConfig();
        sinkInfoBean.setDevice_name(c2212041Bb5.LJIJJLI);
        sinkInfoBean.setIp(NetworkUtil.getCanConnectLocalIpAddress());
        ICastSink iCastSink = c2212041Bb5.LIZ;
        if (iCastSink != null) {
            ServiceInfo serviceInfo = iCastSink.getServiceInfo();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestQRPingInfo  bdServiceInfo.getServiceInfo():");
            sb.append(serviceInfo);
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
            if (serviceInfo != null) {
                int i = serviceInfo.port;
                if (i <= 0) {
                    i = 3530;
                }
                sinkInfoBean.setPort(i);
            }
        }
        ICastSink iCastSink2 = c2212041Bb5.LIZLLL;
        if (iCastSink2 != null) {
            ServiceInfo serviceInfo2 = iCastSink2.getServiceInfo();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestQRPingInfo  bytelinkSink.getServiceInfo():");
            sb2.append(serviceInfo2);
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb2));
            if (serviceInfo2 != null) {
                int i2 = serviceInfo2.portMirror;
                if (i2 <= 0) {
                    i2 = 3230;
                }
                sinkInfoBean.setMirror_port(i2);
            }
        }
        if (initConfig.getPrivateChannel() == null) {
            privateChannel = "";
        } else {
            privateChannel = initConfig.getPrivateChannel();
        }
        sinkInfoBean.setPrivate_channel(privateChannel);
        StringBuilder sb3 = new StringBuilder();
        if (c2212041Bb5.LIZ != null && ((CopyOnWriteArrayList) c2212041Bb5.LJIJJ).contains("BDLink")) {
            sb3.append("BDLink,");
        }
        if (c2212041Bb5.LIZLLL != null && ((CopyOnWriteArrayList) c2212041Bb5.LJIJJ).contains("ByteLink")) {
            sb3.append("ByteLink,");
        }
        if (c2212041Bb5.LJ != null && ((CopyOnWriteArrayList) c2212041Bb5.LJIJJ).contains("UsbSink")) {
            sb3.append("UsbSink,");
        }
        if (c2212041Bb5.LJI != null && !TextUtils.isEmpty(c2212041Bb5.LJJJIL) && ((CopyOnWriteArrayList) c2212041Bb5.LJIJJ).contains("BDCloud")) {
            sb3.append("BDCloud,");
            sinkInfoBean.setCast_id(c2212041Bb5.LJJJIL);
        }
        String string2 = sb3.toString();
        if (!TextUtils.isEmpty(string2)) {
            sinkInfoBean.setProtocols(string2.substring(0, string2.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        sinkInfoBean.setAid(initConfig.getAppId());
        sinkInfoBean.setProject_id(initConfig.getProjectId());
        sinkInfoBean.setSession_id(ContextManager.getMonitor(c2212041Bb5.LJJIL).getSessionID());
        sinkInfoBean.setDevice_id(initConfig.getDeviceId());
        sinkInfoBean.setSdk_version("6.72.0.15");
        Map<String, String> identityMap = initConfig.getIdentityMap();
        if (identityMap == null || identityMap.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb4 = new StringBuilder();
            for (Map.Entry<String, String> entry : identityMap.entrySet()) {
                sb4.append(entry.getKey());
                sb4.append("=");
                sb4.append(entry.getValue());
                sb4.append(',');
            }
            if (sb4.length() > 0) {
                sb4.deleteCharAt(sb4.length() - 1);
            }
            string = sb4.toString();
        }
        sinkInfoBean.setBusiness_device_id(string);
        sinkInfoBean.setApp_id(initConfig.getAppId());
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("requestQRPingInfo generateSinkInfoBean sinkInfoBean:");
        sb5.append(sinkInfoBean);
        Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("requestQRPingInfo SinkInfoBean ");
        sb6.append(sinkInfoBean);
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb6));
        String strUploadLinkInfo = c2212041Bb5.LJJJJI.uploadLinkInfo(sinkInfoBean);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("requestQRPingInfo uploadLinkInfo i ");
        sb7.append(strUploadLinkInfo);
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb7));
        if (strUploadLinkInfo == null) {
            QRPinEventTrack.trackGenerateLinkInfoFailure(ProfileManager.VERSION, "remote response failure", "0");
        }
        if (c2212041Bb5.LJJIJL != null) {
            Dispatcher.getInstance().runOnMainThread(new ARunnableS46S1200000_47(c2212041Bb5, sinkInfoBean, strUploadLinkInfo, 2));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("");
            sb8.append(jCurrentTimeMillis2);
            String strRelease = StringBuilderCache.release(sb8);
            if (strUploadLinkInfo != null) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            QRPinEventTrack.trackGenerateLinkInfo(strUploadLinkInfo, ProfileManager.VERSION, "0", strRelease, str);
        }
    }

    public ARunnableS383S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
