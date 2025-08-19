package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02GO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GO {
    public final Uri LIZ;
    public final String LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        String strRelease = this.LIZIZ;
        if (strRelease.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        }
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("host");
        jSONObject.put(StringBuilderCache.release(sb2), new Uri.Builder().scheme(this.LIZ.getScheme()).authority(this.LIZ.getAuthority()).build());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        jSONObject.put(StringBuilderCache.release(sb3), this.LIZ.getPath());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("url");
        jSONObject.put(StringBuilderCache.release(sb4), new Uri.Builder().scheme(this.LIZ.getScheme()).authority(this.LIZ.getAuthority()).path(this.LIZ.getPath()).build());
        return jSONObject;
    }

    public C02GO(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = "intent_scheme_";
    }
}
