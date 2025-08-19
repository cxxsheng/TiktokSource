package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.vesdk.settings.VEVideoEncodeProfile;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0bf0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.videoquality.meta.IgnoreNullMutableMap LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r50, X.InterfaceC744940T3x r51) {
        /*
            Method dump skipped, instructions count: 3127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TRC.LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, X.0T3x):com.ss.android.ugc.aweme.videoquality.meta.IgnoreNullMutableMap");
    }

    public static String LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == VEVideoEncodeProfile.ENCODE_PROFILE_BASELINE.ordinal()) {
                return "baseline";
            }
            if (num.intValue() == VEVideoEncodeProfile.ENCODE_PROFILE_MAIN.ordinal()) {
                return "main";
            }
            if (num.intValue() == VEVideoEncodeProfile.ENCODE_PROFILE_HIGH.ordinal()) {
                return "high";
            }
            return "unknown";
        }
        return "unknown";
    }

    public static boolean LJ(InterfaceC744940T3x interfaceC744940T3x) {
        if (ToolsVqMobUpdate.LIZ() && Intrinsics.areEqual(interfaceC744940T3x.getContentSource(), "shoot")) {
            return true;
        }
        return ArraysKt___ArraysKt.contains(new Integer[]{0, 5, 6}, Integer.valueOf(LIZLLL(interfaceC744940T3x)));
    }

    @Deprecated(message = "历史逻辑，重新整理了下，但依然是垃圾代码，抖音线上废弃，后续用shoot_way + content_source + content_type")
    public static int LIZLLL(InterfaceC744940T3x interfaceC744940T3x) {
        String duetItemId;
        if (interfaceC744940T3x.getEditContextModel().getOriginal() == 0) {
            int iKp = interfaceC744940T3x.kp();
            if (iKp != 2) {
                if (iKp != 15) {
                    return 1;
                }
                return 8;
            }
            return 4;
        }
        if (interfaceC744940T3x.getEditContextModel().getOriginal() == 1) {
            if (interfaceC744940T3x.getEditContextModel().getShootMode() != 16 && interfaceC744940T3x.kp() != 2) {
                if (ArraysKt___ArraysKt.contains(new Integer[]{13, 15}, Integer.valueOf(interfaceC744940T3x.kp()))) {
                    return 7;
                }
                if (interfaceC744940T3x.getEditContextModel().getShootMode() != 2 && interfaceC744940T3x.getEditContextModel().getShootMode() != 26) {
                    if (interfaceC744940T3x.getEditContextModel().getVideoType() == 7 || interfaceC744940T3x.getEditContextModel().getVideoType() == 9) {
                        return 2;
                    }
                    EditDuetModel editDuetModelPq = interfaceC744940T3x.Pq();
                    if (editDuetModelPq == null || (duetItemId = editDuetModelPq.getDuetItemId()) == null || duetItemId.length() == 0) {
                        return 0;
                    }
                    return 5;
                }
                return 6;
            }
            return 3;
        }
        return -1;
    }

    public static String LIZIZ(InfiniPackData infiniPackData, InterfaceC744940T3x dataProvider) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        try {
            strLIZJ = C2325508x8.LIZJ(LIZJ(infiniPackData, dataProvider));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.met3.vid222", "gmet1d", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VideoQualityMetaUtils:getMetaData] ");
            sb.append(e.getMessage());
            C756600TfL.LIZJ(StringBuilderCache.release(sb));
        }
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C019Q.LIZ();
        return strLIZJ;
    }
}
