package X;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472120IWp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public C472120IWp(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString("industry_sdk_url");
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"industry_sdk_url\")");
        this.LIZ = strOptString;
        String strOptString2 = json.optString("version");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(\"version\")");
        this.LIZIZ = strOptString2;
        String strOptString3 = json.optString("md5");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(\"md5\")");
        this.LIZJ = strOptString3;
        this.LIZLLL = AppConfigParser.LIZIZ(strOptString2);
        boolean z = true;
        if (strOptString.length() != 0 && strOptString2.length() != 0 && strOptString3.length() != 0) {
            z = false;
        }
        this.LJ = z;
    }
}
