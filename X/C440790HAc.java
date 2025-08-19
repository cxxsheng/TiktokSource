package X;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440790HAc extends BroadcastReceiver {
    public final Map<String, Set<InterfaceC440810HAe>> LIZ = new ConcurrentHashMap();
    public boolean LIZIZ;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final synchronized void LIZ(InterfaceC440810HAe interfaceC440810HAe) {
        Set hashSet = (Set) ((ConcurrentHashMap) this.LIZ).get(interfaceC440810HAe);
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        hashSet.add(interfaceC440810HAe);
        ((ConcurrentHashMap) this.LIZ).put("com.android.systemui.fsgesture", hashSet);
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        IntentFilter intentFilter = new IntentFilter("com.android.systemui.fsgesture");
        C0HZA.LIZIZ("SystemBroadcastServiceImpl", "register as : com.android.systemui.fsgesture");
        try {
            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(C0HAY.LIZ, this, intentFilter);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.sys6.bro.SystemBroadcastServiceImpl", "addNotificationBarPullDownListener", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("SystemBroadcastServiceImpl", O.C("addNotificationBarPullDownListener failed because exception:", th.getLocalizedMessage()));
        }
    }

    public final void LIZIZ(final Intent intent) {
        Bundle extras;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive:");
        sb.append(intent.getAction());
        C0HZA.LIZIZ("SystemBroadcastServiceImpl", StringBuilderCache.release(sb));
        if (TextUtils.equals(intent.getAction(), "com.android.systemui.fsgesture") && (extras = intent.getExtras()) != null && TextUtils.equals(extras.getString("typeFrom"), "typefrom_status_bar_expansion")) {
            boolean z = extras.getBoolean("isEnter");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notification bar status changed,isEnter:");
            sb2.append(z);
            C0HZA.LIZIZ("SystemBroadcastServiceImpl", StringBuilderCache.release(sb2));
            if (z) {
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Set set = (Set) ((ConcurrentHashMap) this.b.LIZ).get("com.android.systemui.fsgesture");
                        if (set != null) {
                            for (Object obj : set.toArray()) {
                                ((InterfaceC440810HAe) obj).onReceiveFromPushSystemBroadcastService(intent);
                            }
                        }
                    }
                });
            }
        }
    }
}
