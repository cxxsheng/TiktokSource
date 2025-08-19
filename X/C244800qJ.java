package X;

import com.ss.android.ugc.aweme.draw.ab.DrawV3GrandAwardSchema;
import com.ss.android.ugc.aweme.draw.ab.DrawV3RetainModelSchema;
import com.ss.android.ugc.aweme.draw.ab.DrawV3SubPendantSchema;
import java.util.Map;

/* renamed from: X.00qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244800qJ {
    public static String LIZ(String str, Map map) {
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        int iHashCode = str.hashCode();
        if (iHashCode != -1369468771) {
            if (iHashCode != -744020550) {
                if (iHashCode == 640216652 && str.equals("retention_modal")) {
                    C405901bC c405901bC = (C405901bC) map.get(str);
                    if (c405901bC == null || (strLIZIZ3 = c405901bC.LIZIZ()) == null) {
                        return DrawV3RetainModelSchema.INSTANCE.getSchema();
                    }
                    return strLIZIZ3;
                }
            } else if (str.equals("grand_modal")) {
                C405901bC c405901bC2 = (C405901bC) map.get(str);
                if (c405901bC2 != null && (strLIZIZ2 = c405901bC2.LIZIZ()) != null) {
                    return strLIZIZ2;
                }
                return DrawV3GrandAwardSchema.INSTANCE.getSchema();
            }
        } else if (str.equals("sub_pendant")) {
            C405901bC c405901bC3 = (C405901bC) map.get(str);
            if (c405901bC3 != null && (strLIZIZ = c405901bC3.LIZIZ()) != null) {
                return strLIZIZ;
            }
            return DrawV3SubPendantSchema.INSTANCE.getSchema();
        }
        C405901bC c405901bC4 = (C405901bC) map.get(str);
        if (c405901bC4 != null) {
            return c405901bC4.LIZIZ();
        }
        return null;
    }
}
