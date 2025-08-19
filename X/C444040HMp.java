package X;

import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.0HMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444040HMp {
    public static String LIZ(Context context, Cert cert) {
        String strLIZIZ;
        if (context == null || (strLIZIZ = C453620Hjp.LIZIZ(cert)) == null) {
            strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (!"46000".equals(strLIZIZ) && !"46002".equals(strLIZIZ) && !"46007".equals(strLIZIZ)) {
            if (!"46001".equals(strLIZIZ) && !"46006".equals(strLIZIZ)) {
                if (!"46003".equals(strLIZIZ) && !"46005".equals(strLIZIZ) && !"46011".equals(strLIZIZ)) {
                    return "NONE";
                }
                return "telecom";
            }
            return "unicom";
        }
        return "mobile";
    }
}
