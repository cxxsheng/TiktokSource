package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Vibrator;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AudioVolumeManager;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819830xLe {
    public static void LIZIZ(String from) {
        Vibrator vibrator;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/vibrate, stopVibrate from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        Context context = XQContext.INSTANCE.getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            vibrator.cancel();
        }
    }

    public static void LIZ(String from) {
        AudioAttributes audioAttributesBuild;
        Vibrator vibrator;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/vibrate, startVibrate1 from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        AudioVolumeManager.LIZ.getClass();
        if (AudioVolumeManager.LIZ()) {
            return;
        }
        IMLog.i("xr/vibrate, startVibrate2");
        Object systemService = null;
        if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
            audioAttributesBuild = new AudioAttributes.Builder().setUsage(4).build();
        } else {
            audioAttributesBuild = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xr/vibrate, startVibrate...attr = ");
        sb2.append(audioAttributesBuild);
        IMLog.i(StringBuilderCache.release(sb2));
        Context context = XQContext.INSTANCE.getContext();
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            vibrator.vibrate(new long[]{1000, 1000}, 0, audioAttributesBuild);
        }
    }
}
