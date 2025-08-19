package X;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817940xIb {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final C1820430xMc LIZLLL = new BroadcastReceiver() { // from class: X.0xMc
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Intent intent) throws PendingIntent.CanceledException {
            boolean zIsFloatWindow;
            Boolean boolValueOf;
            XrEvnModel xrEvnModel;
            AtomicBoolean useStatus;
            XrEvnModel xrEvnModel2;
            AtomicBoolean useStatus2;
            XrEvnModel xrEvnModel3;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && (xrEvnModel3 = xrRoomInfoLIZJ.LJI) != null) {
                zIsFloatWindow = xrEvnModel3.isFloatWindow();
            } else {
                zIsFloatWindow = false;
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive rtc_notify_receiver_action, isFloatWindow=");
            sb.append(zIsFloatWindow);
            sb.append(", useStatus=");
            if (xrRoomInfoLIZJ != null && (xrEvnModel2 = xrRoomInfoLIZJ.LJI) != null && (useStatus2 = xrEvnModel2.getUseStatus()) != null) {
                boolValueOf = Boolean.valueOf(useStatus2.get());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            xrRtcLogger.LJI("RtcNotificationHelper", StringBuilderCache.release(sb));
            if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null && (useStatus = xrEvnModel.getUseStatus()) != null && useStatus.get()) {
                C1818860xK5.LIZJ.LIZIZ.getClass();
                XrFeedShareSceneManager.a.getClass();
                boolean zLJJ = XrFeedShareSceneManager.LJJ();
                C1817510xHu.LJFF(zIsFloatWindow, zLJJ, false, zLJJ);
            }
        }
    };

    public final void LIZ() {
        if (this.LIZ) {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            try {
                Class clsLJIIJ = XrtcHostInquireServiceImpl.LIZ().LJIIJ();
                if (clsLJIIJ == null) {
                    return;
                }
                contextSecurity.stopService(new Intent(contextSecurity, (Class<?>) clsLJIIJ));
                this.LIZ = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.man.x.rtc3", "lonot2sercla", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZIZ(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZIZ) {
            return;
        }
        if (!this.LIZJ) {
            try {
                if (Build.VERSION.SDK_INT < 26) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(XQContext.INSTANCE.getContextSecurity(), this.LIZLLL, new IntentFilter("rtc_notify_receiver_action"));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(XQContext.INSTANCE.getContextSecurity(), this.LIZLLL, new IntentFilter("rtc_notify_receiver_action"), 2);
                }
                this.LIZJ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.bu.man.x.rtc3", "snot2inn", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        try {
            Class clsLJIIJ = XrtcHostInquireServiceImpl.LIZ().LJIIJ();
            if (clsLJIIJ != null) {
                Intent intent = new Intent(contextSecurity, (Class<?>) clsLJIIJ);
                intent.putExtra("userName", name);
                intent.putExtra("is_video", z);
                if (Build.VERSION.SDK_INT > 26) {
                    contextSecurity.startForegroundService(intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(contextSecurity, intent);
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showXrNotification: ");
                sb.append(name);
                sb.append(", isForeground = ");
                sb.append(XQContextImpl.LJIIIIZZ().isAppForeground());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "RtcNotificationHelper", StringBuilderCache.release(sb), 1);
                this.LIZ = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.man.x.rtc3", "lonot2sercla", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
