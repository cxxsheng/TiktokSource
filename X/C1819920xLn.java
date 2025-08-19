package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819920xLn {
    public static boolean LIZJ;
    public static final C1819920xLn LIZ = new C1819920xLn();
    public static final C1824720xTX<InterfaceC1819080xKR> LIZIZ = new C1824720xTX<>();
    public static final C1820450xMe LIZLLL = new BroadcastReceiver() { // from class: X.0xMe
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), "android.media.RINGER_MODE_CHANGED")) {
                C1819920xLn.LIZ.getClass();
                Iterator<InterfaceC1819080xKR> it = C1819920xLn.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
    };

    public static void LIZ(C1818040xIl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1824720xTX<InterfaceC1819080xKR> c1824720xTX = LIZIZ;
        if (c1824720xTX.contains(listener)) {
            c1824720xTX.remove(listener);
        }
        if (c1824720xTX.isEmpty() && LIZJ) {
            try {
                LIZJ = false;
                Context context = XQContext.INSTANCE.getContext();
                if (context != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, LIZLLL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.rtc1.sys7.rin1", "unregrec4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
