package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Atb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281320Atb {
    public final HashMap<String, String> LIZ;
    public final Uri.Builder LIZIZ;

    public final Uri LIZLLL() {
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            this.LIZIZ.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = this.LIZIZ.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final void LIZ(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.LIZIZ.appendQueryParameter(str, str2);
    }

    public C281320Atb(Uri.Builder uriBuilder, HashMap paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        this.LIZ = paramsMap;
        this.LIZIZ = uriBuilder;
    }

    public final void LIZIZ(String str, String str2) {
        if (str != null && str2 != null && !this.LIZ.containsKey(str)) {
            this.LIZIZ.appendQueryParameter(str, str2);
        }
    }

    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(this.LIZ.get("url"))) {
            this.LIZ.put("url", Uri.parse(this.LIZ.get("url")).buildUpon().appendQueryParameter(key, value).build().toString());
        }
    }
}
