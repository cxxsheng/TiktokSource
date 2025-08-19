package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5805028a {
    public final HashMap<String, String> LIZ;
    public final Uri.Builder LIZIZ;

    public final Uri LIZIZ() {
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            this.LIZIZ.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = this.LIZIZ.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "uriBuilder.build()");
        return uriBuild;
    }

    public C5805028a(Uri.Builder uriBuilder, HashMap paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        this.LIZ = paramsMap;
        this.LIZIZ = uriBuilder;
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(this.LIZ.get("rn_schema"))) {
            String str = this.LIZ.get("rn_schema");
            HashMap<String, String> map = this.LIZ;
            String string = Uri.parse(str).buildUpon().appendQueryParameter(key, value).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "parse(rnScheme).buildUpo…              .toString()");
            map.put("rn_schema", string);
        }
        if (!TextUtils.isEmpty(this.LIZ.get("url"))) {
            String str2 = this.LIZ.get("url");
            HashMap<String, String> map2 = this.LIZ;
            String string2 = Uri.parse(str2).buildUpon().appendQueryParameter(key, value).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "parse(urlParam).buildUpo…              .toString()");
            map2.put("url", string2);
        }
    }
}
