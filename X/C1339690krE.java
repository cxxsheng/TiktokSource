package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0krE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339690krE {
    public static final C1339690krE LIZ = new C1339690krE();

    public static String LIZ(Aweme aweme) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Object obj = null;
        try {
            String str = aweme.getUploadMiscInfoStruct().commonBusinessMobJson;
            if (str != null) {
                objCreateFailure = new JSONObject(str).optString("general_post_theme_id");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con55.CreativeTemplateConstant", "getGeneralPostThemeId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static String LIZIZ(int i, Integer num) {
        if (num != null && num.intValue() != 0 && num != null) {
            if (num.intValue() == 1) {
                return "jianying_mv";
            }
            if (num.intValue() == 2) {
                return "ai_upload";
            }
            if (num.intValue() == 3) {
                return "smart_mv";
            }
            if (num.intValue() == 14) {
                if (i == 1) {
                    return "music_mv";
                }
                return "xiangsu_mv";
            }
            return "mv";
        }
        return "mv";
    }

    public static String LIZLLL(int i, boolean z, Integer num) {
        if (i == 14) {
            if (z) {
                return "pic_xiangsu_mv";
            }
            if (num != null && num.intValue() == 1) {
                return "music_mv";
            }
            return "xiangsu_mv";
        }
        return "jianying_mv";
    }

    public static String LIZJ(int i, int i2, int i3, Boolean bool) {
        boolean zBooleanValue;
        if (MobMvTypeUnifiedSwitch.LIZ()) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return LIZLLL(i, zBooleanValue, Integer.valueOf(i3));
        }
        if (i2 != 53) {
            if (i2 != 66) {
                if (i2 != 67) {
                    if (i != 14) {
                        return "other";
                    }
                    return "xiangsu_mv";
                }
                return "smart_mv";
            }
            return "ai_upload_mv";
        }
        if (i != 0) {
            if (i != 14) {
                return "jianying_mv";
            }
            if (i3 == 1) {
                return "music_mv";
            }
            return "xiangsu_mv";
        }
        return "mv";
    }
}
