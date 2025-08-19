package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.android.xr.business.ab.XrBackgroundPushOpt;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AudioVolumeManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1819820xLd extends AbstractC1820110xM6 {
    public long o;
    public final Vibrator p;
    public final boolean q;

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final long LIZLLL() {
        return this.o;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final boolean LJFF() {
        return this.q;
    }

    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public void onShow() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "IncomingNotification", "onShow", 1);
        super.onShow();
        if (XrBackgroundPushOpt.LIZ()) {
            return;
        }
        long[] jArr = {500, 1000, 500, 1000};
        AudioVolumeManager.LIZ.getClass();
        if (!AudioVolumeManager.LIZ()) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.p.vibrate(VibrationEffect.createWaveform(jArr, 0));
                IMLog.i("xr/vibrate, XrBaseRingNotification1");
                return;
            } else {
                this.p.vibrate(jArr, 0);
                IMLog.i("xr/vibrate, XrBaseRingNotification2");
                return;
            }
        }
        IMLog.i("xr/vibrate, XrBaseRingNotification3");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void LJIIJ(long j) {
        this.o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1819820xLd(Context context, String token) {
        super(token);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        this.o = -1L;
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.p = (Vibrator) systemService;
        this.q = true;
    }
}
