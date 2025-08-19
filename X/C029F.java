package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.029F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029F {
    public final HashMap<String, String> LIZ;
    public final Uri.Builder LIZIZ;

    public final Uri LIZIZ() {
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            this.LIZIZ.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = this.LIZIZ.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final String LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZJ("rn_schema", key);
    }

    public C029F(Uri.Builder uriBuilder, HashMap paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        this.LIZ = paramsMap;
        this.LIZIZ = uriBuilder;
    }

    public final String LIZJ(String str, String str2) {
        String queryParameter;
        if (!TextUtils.isEmpty(this.LIZ.get(str)) && (queryParameter = Uri.parse(this.LIZ.get(str)).buildUpon().build().getQueryParameter(str2)) != null) {
            return queryParameter;
        }
        return null;
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(this.LIZ.get("rn_schema"))) {
            this.LIZ.put("rn_schema", Uri.parse(this.LIZ.get("rn_schema")).buildUpon().appendQueryParameter(key, value).build().toString());
        }
        if (!TextUtils.isEmpty(this.LIZ.get("url"))) {
            this.LIZ.put("url", Uri.parse(this.LIZ.get("url")).buildUpon().appendQueryParameter(key, value).build().toString());
        }
    }

    public final void LJ(String str, HashMap<String, String> map) {
        if (!TextUtils.isEmpty(this.LIZ.get(str))) {
            String str2 = this.LIZ.get(str);
            Uri uriBuild = Uri.parse(str2).buildUpon().build();
            Intrinsics.checkNotNull(str2);
            StringBuilder sb = new StringBuilder((String) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"?"}, false, 0, 6, (Object) null).get(0));
            sb.append("?");
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str3 : queryParameterNames) {
                if (map.get(str3) != null) {
                    sb.append(Uri.encode(str3));
                    sb.append("=");
                    sb.append(Uri.encode(map.get(str3)));
                    sb.append("&");
                } else {
                    String queryParameter = uriBuild.getQueryParameter(str3);
                    if (queryParameter != null) {
                        sb.append(Uri.encode(str3));
                        sb.append("=");
                        sb.append(Uri.encode(queryParameter));
                        sb.append("&");
                    }
                }
            }
            this.LIZ.put(str, Uri.parse(sb.substring(0, sb.length() - 1)).buildUpon().build().toString());
        }
    }
}
