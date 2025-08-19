package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979700bUb {
    public final boolean LIZ;
    public final String LIZIZ;
    public final NearbyPageType LIZJ;
    public JSONObject LIZLLL;

    public final String LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        if (this.LIZLLL.has(key)) {
            String strOptString = this.LIZLLL.optString(key, str);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }
        return str;
    }

    public C979700bUb(NearbyPageType pageType, String routeForceCity, boolean z) {
        Intrinsics.checkNotNullParameter(routeForceCity, "routeForceCity");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = z;
        this.LIZIZ = routeForceCity;
        this.LIZJ = pageType;
        this.LIZLLL = new JSONObject();
    }
}
