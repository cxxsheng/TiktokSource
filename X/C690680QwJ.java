package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690680QwJ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        C1295040jhD c1295040jhDLLJJJJ;
        Boolean bool;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c1295040jhDLLJJJJ = iLiveOuterServiceLLLLLLIL.LLJJJJ()) != null && (bool = (Boolean) c1295040jhDLLJJJJ.LIZ("live_new_live_stream_opt_camera_change_time", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f11743a));
    }

    public static boolean LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f117428)) && !Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f11742a)) && !Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f117429)) && !Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f117445)) && !Intrinsics.areEqual(tag, C739390Ssg.LIZJ(R.string.__res_0x7f11742f))) {
            return false;
        }
        return true;
    }
}
