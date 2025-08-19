package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GZN, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZN extends AbstractC20310814Sp {
    public final Uri b;
    public final String c;

    public C1GZN() {
        throw null;
    }

    @Override // X.C1GZK
    public final String getUrl() {
        String string = new Uri.Builder().scheme(this.b.getScheme()).authority(this.b.getAuthority()).path(this.b.getPath()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.C1GZJ
    public final JSONObject getFormatData() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append("host");
        jSONObject.put(StringBuilderCache.release(sb), new Uri.Builder().scheme(this.b.getScheme()).authority(this.b.getAuthority()).build());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.c);
        sb2.append(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        jSONObject.put(StringBuilderCache.release(sb2), this.b.getPath());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.c);
        sb3.append("url");
        jSONObject.put(StringBuilderCache.release(sb3), new Uri.Builder().scheme(this.b.getScheme()).authority(this.b.getAuthority()).path(this.b.getPath()).build());
        C0WC6.LIZ(jSONObject, LIZ());
        return jSONObject;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1GZN(Uri uri, String prefix, Map map, int i) {
        prefix = (i & 2) != 0 ? "" : prefix;
        map = (i & 4) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        super(map);
        this.b = uri;
        this.c = prefix;
    }
}
