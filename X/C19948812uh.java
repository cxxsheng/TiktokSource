package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948812uh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C19948512ue params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String strLJIIIZ = params.LJIIIZ("group_id");
            if (strLJIIIZ != null) {
                if (strLJIIIZ.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return strLJIIIZ;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla", "gawid", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LIZLLL(C19948512ue c19948512ue) {
        if (c19948512ue != null && c19948512ue.LIZJ("duration")) {
            try {
                int iLJFF = c19948512ue.LJFF("duration");
                if (1 <= iLJFF && iLJFF < 60000001) {
                    return iLJFF;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla", "gdu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public static String LIZJ(C19948512ue params) {
        Object objLIZIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (TextUtils.equals(ProfileManager.VERSION, params.LJIIIZ("is_ad_event"))) {
                Object objLIZIZ2 = params.LIZIZ("log_extra");
                if (objLIZIZ2 != null) {
                    objLIZIZ = new JSONObject((String) objLIZIZ2).opt("ad_item_id");
                } else {
                    objLIZIZ = null;
                }
            } else {
                objLIZIZ = params.LIZIZ("group_id");
            }
            if (objLIZIZ != null) {
                String string = objLIZIZ.toString();
                if (string.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return string;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla", "gawidwid1ad", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static String LIZIZ(String key, C19948512ue params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String strLJIIIZ = params.LJIIIZ(key);
            if (strLJIIIZ != null) {
                if (strLJIIIZ.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return strLJIIIZ;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla", "gawidoth", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
