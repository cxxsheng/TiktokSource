package X;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GZM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZM extends AbstractC20310814Sp {
    public final Uri b;
    public final C1GZN c;
    public final C1GZN d;
    public final Uri e;

    @Override // X.C1GZJ
    public final JSONObject getFormatData() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C0WC6.LIZ(jSONObject, this.d.getFormatData());
        C0WC6.LIZ(jSONObject, this.c.getFormatData());
        C0WC6.LIZ(jSONObject, LIZ());
        return jSONObject;
    }

    @Override // X.C1GZK
    public final String getUrl() {
        String string = new Uri.Builder().scheme(this.c.b.getScheme()).authority(this.c.b.getAuthority()).path(this.c.b.getPath()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GZM(Uri referrerUri, Uri pageUri, Map<String, String> map) {
        super(map);
        Intrinsics.checkNotNullParameter(referrerUri, "referrerUri");
        Intrinsics.checkNotNullParameter(pageUri, "pageUri");
        this.b = referrerUri;
        this.c = new C1GZN(referrerUri, "referrer_", null, 4);
        this.d = new C1GZN(pageUri, "page_", null, 4);
        this.e = pageUri;
    }
}
