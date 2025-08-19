package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013680cNP {
    public static long LIZJ;
    public static C1013690cNQ LIZLLL;
    public static boolean LJFF;
    public static volatile int LIZ = 1;
    public static volatile int LIZIZ = 1;
    public static boolean LJ = true;

    public static boolean LIZ() {
        C1013690cNQ c1013690cNQ = LIZLLL;
        if (c1013690cNQ != null) {
            return c1013690cNQ.LIZ;
        }
        return false;
    }

    public static String LIZJ() {
        C1013690cNQ c1013690cNQ = LIZLLL;
        if (c1013690cNQ != null) {
            return Integer.valueOf(c1013690cNQ.hashCode()).toString();
        }
        return null;
    }

    public static void LIZLLL(C1013690cNQ ugFeatureInfo) {
        Intrinsics.checkNotNullParameter(ugFeatureInfo, "ugFeatureInfo");
        if (!MLUGFeatureExp.LIZ()) {
            return;
        }
        LIZLLL = ugFeatureInfo;
        LIZ = 1;
        LIZIZ = 1;
        LJFF = true;
        LIZJ = System.currentTimeMillis() / 1000;
    }

    public static void LJ(boolean z) {
        C1013690cNQ c1013690cNQ;
        C1013690cNQ c1013690cNQ2 = LIZLLL;
        if (c1013690cNQ2 != null) {
            String aid = c1013690cNQ2.LIZIZ;
            String position = c1013690cNQ2.LIZJ;
            String str = c1013690cNQ2.LIZLLL;
            Integer num = c1013690cNQ2.LJ;
            Boolean bool = c1013690cNQ2.LJFF;
            Boolean bool2 = c1013690cNQ2.LJI;
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(position, "position");
            c1013690cNQ = new C1013690cNQ(z, aid, position, str, num, bool, bool2);
        } else {
            c1013690cNQ = null;
        }
        LIZLLL = c1013690cNQ;
    }

    public static String LIZIZ(boolean z) {
        if (!LIZ() || LIZLLL == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        C1013690cNQ c1013690cNQ = LIZLLL;
        if (c1013690cNQ != null) {
            if (z) {
                jsonObject.addProperty("ug_info_gid_wakeup_outflow_index", Integer.valueOf(LIZ));
            } else {
                jsonObject.addProperty("ug_info_gid_wakeup_inflow_index", Integer.valueOf(LIZIZ));
            }
            if (c1013690cNQ.LIZIZ.length() > 0) {
                jsonObject.addProperty("ug_info_gid_wakeup", c1013690cNQ.LIZIZ);
            }
            if (c1013690cNQ.LIZJ.length() > 0) {
                jsonObject.addProperty("ug_info_gid_wakeup_position", c1013690cNQ.LIZJ);
            }
            String str = c1013690cNQ.LIZLLL;
            if (str != null && str.length() > 0) {
                jsonObject.addProperty("ug_info_push_wakeup_type", str);
            }
            Integer num = c1013690cNQ.LJ;
            if (num != null) {
                jsonObject.addProperty("ug_info_wakeup_ua_duration", Integer.valueOf(num.intValue()));
            }
            Boolean bool = c1013690cNQ.LJFF;
            if (bool != null) {
                jsonObject.addProperty("ug_info_wakeup_ua_like", Boolean.valueOf(bool.booleanValue()));
            }
            Boolean bool2 = c1013690cNQ.LJI;
            if (bool2 != null) {
                bool2.booleanValue();
                jsonObject.addProperty("ug_info_wakeup_ua_favourite", c1013690cNQ.LJI);
            }
            jsonObject.addProperty("timestamp", Long.valueOf(LIZJ));
        }
        return jsonObject.toString();
    }
}
