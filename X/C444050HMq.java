package X;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* renamed from: X.0HMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444050HMq {
    public static String LIZ(Context context, TokenCert tokenCert) {
        String strLIZIZ = C453620Hjp.LIZIZ(tokenCert);
        if (strLIZIZ == null) {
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
