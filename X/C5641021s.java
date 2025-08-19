package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5641021s {

    @SerializedName("url_like")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("url_cdn")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C5641021s() {
        this("", "", "");
    }

    public C5641021s(String urlLike, String url, String urlCdn) {
        Intrinsics.checkNotNullParameter(urlLike, "urlLike");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(urlCdn, "urlCdn");
        this.LIZ = urlLike;
        this.LIZIZ = url;
        this.LIZJ = urlCdn;
    }
}
