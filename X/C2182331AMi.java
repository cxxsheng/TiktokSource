package X;

import O.O;
import android.content.Context;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1AMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182331AMi {
    public static final int LIZ = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 60.0f);
    public static final int LIZIZ = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 30.0f);
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;

    static {
        int i;
        UIUtils.dip2Px(CukaieManifest.LIZ(), 64.0f);
        if (AVViewConfig.LIZ().LJI.invoke().booleanValue()) {
            i = 16;
        } else {
            i = 12;
        }
        LIZJ = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), i);
        LIZLLL = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 4.0f);
        UIUtils.dip2Px(CukaieManifest.LIZ(), 5.0f);
        LJ = CukaieManifest.LIZ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e9f);
        LJFF = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 20.0f);
    }

    public static RecordingSpeed LIZIZ(float f) {
        RecordingSpeed recordingSpeed = RecordingSpeed.EPIC;
        if (f == recordingSpeed.value()) {
            return recordingSpeed;
        }
        RecordingSpeed recordingSpeed2 = RecordingSpeed.SLOW;
        if (f == recordingSpeed2.value()) {
            return recordingSpeed2;
        }
        RecordingSpeed recordingSpeed3 = RecordingSpeed.NORMAL;
        if (f == recordingSpeed3.value()) {
            return recordingSpeed3;
        }
        RecordingSpeed recordingSpeed4 = RecordingSpeed.FAST;
        if (f == recordingSpeed4.value()) {
            return recordingSpeed4;
        }
        RecordingSpeed recordingSpeed5 = RecordingSpeed.LAPSE;
        if (f == recordingSpeed5.value()) {
            return recordingSpeed5;
        }
        return null;
    }

    public static void LJ(FragmentActivity fragmentActivity) {
        Vibrator vibrator = (Vibrator) fragmentActivity.getSystemService("vibrator");
        if (vibrator != null) {
            try {
                vibrator.vibrate(10L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.mvc1", "vib", "java/lang/Exception", ProfileManager.VERSION);
                CukaieManifest.LJFF().w(O.C("vibrate exception: ", e.getMessage()));
            }
        }
    }

    public static long LIZJ(long j) {
        if (AVViewConfig.LIZ().LJFF.invoke().booleanValue()) {
            if (j > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
            }
            return j;
        }
        if (!AVViewConfig.LIZ().LIZLLL.invoke().booleanValue() && !AVViewConfig.LIZ().LJFF.invoke().booleanValue()) {
            if (j > 15000) {
                return 15000L;
            }
            return j;
        }
        return Math.min(j, AVViewConfig.LIZ().LJ.invoke().longValue());
    }

    public static void LIZLLL(int i, Context context) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator != null) {
            try {
                vibrator.vibrate(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.mvc1", "vib", "java/lang/Exception", ProfileManager.VERSION);
                CukaieManifest.LJFF().w(O.C("vibrate exception: ", e.getMessage()));
            }
        }
    }

    public static float LIZ(FragmentActivity fragmentActivity, C2182321AMh c2182321AMh, float f, VideoSegment videoSegment, int i) {
        if (videoSegment.LJ() - videoSegment.LJIIIIZZ() == videoSegment.c) {
            return (C706770RhA.LJIIIZ(fragmentActivity) - i) - LIZJ;
        }
        return f + LIZJ + ((videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * c2182321AMh.LJ));
    }
}
