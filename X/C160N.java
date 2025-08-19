package X;

import android.content.Context;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.160N, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160N {
    public final void LJ(String str, Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1565020qif.LIZIZ(str, RouterType.POI, extra);
    }

    public final void LIZLLL(Context context, String str, String str2) {
        C167J.LIZ.getClass();
        C167J.LJII(context, str, str2);
    }

    public final void LIZJ(Context context, String str, String str2) {
        Aweme awemeLJI = AwemeService.LJIJI().LJI(str);
        C167J.LIZ.getClass();
        AnonymousClass1662.LIZIZ().LJIIJ(awemeLJI, str2);
    }

    public final void LIZIZ(String label, String refer, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        C167J.LIZ.getClass();
        C167J.LIZJ("poi_ad", label, refer, str, str2, str3, str4);
    }

    public final void LIZ(String str, String str2, String str3, JSONObject jSONObject, String str4, String str5, JSONObject jSONObject2) throws JSONException {
        C167J.LIZ.getClass();
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LIZ = str;
        c19810812WhLIZ.LIZIZ = str2;
        c19810812WhLIZ.LJIIIZ(str3);
        c19810812WhLIZ.LIZIZ(jSONObject);
        c19810812WhLIZ.LJIIIIZZ(str4);
        c19810812WhLIZ.LIZJ = str5;
        c19810812WhLIZ.LJI(jSONObject2);
        c19810812WhLIZ.LJIIJ(null);
    }
}
