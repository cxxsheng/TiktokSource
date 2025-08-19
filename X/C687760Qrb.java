package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687760Qrb {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    public static String LIZIZ(int i) {
        if (i == 0) {
            return "click";
        }
        if (i == 1) {
            return "press";
        }
        if (i == 2) {
            return UGCMonitor.TYPE_PHOTO;
        }
        switch (i) {
            case 5:
                return "live";
            case 6:
                return "story_boom";
            case 7:
                return "story_scene";
            case 8:
                return UGCMonitor.TYPE_VIDEO;
            case 9:
                return "text";
            case 10:
                return "video_15";
            case 11:
                return "video_60";
            case 12:
                return "stitch";
            case 13:
                return "green_screen";
            case 14:
                return "video_180";
            case 15:
                return "fast_shoot";
            case 16:
                return "mv";
            default:
                switch (i) {
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                    case 26:
                        return "now";
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        return UGCMonitor.TYPE_PHOTO;
                    case 28:
                        return "ai_creation";
                    case 29:
                        return "inspire";
                    default:
                        return "";
                }
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue(C2317371Fga.LIZ.getString(R.string.__res_0x7f11742b), "getString(...)");
        String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f117428);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f11742a);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZIZ = string2;
        String string3 = C2317371Fga.LIZ.getString(R.string.__res_0x7f117429);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZJ = string3;
    }

    public static boolean LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!Intrinsics.areEqual(tag, LIZIZ) && !Intrinsics.areEqual(tag, LIZJ)) {
            return false;
        }
        return true;
    }

    public static int LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, LIZ)) {
            return 10;
        }
        if (Intrinsics.areEqual(tag, LIZJ)) {
            return 14;
        }
        if (Intrinsics.areEqual(tag, LIZIZ)) {
            return 11;
        }
        return 8;
    }

    @JvmStatic
    public static final boolean LIZLLL(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117443), tabName) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f11742f), tabName)) {
            FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
            familiarRecordPageUtil.getClass();
            if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, tabName)) {
                familiarRecordPageUtil.getClass();
                if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LJIIZILJ, tabName)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f11744a), tabName) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117428), tabName) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f11742a), tabName) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117429), tabName)) {
            return false;
        }
        return true;
    }
}
