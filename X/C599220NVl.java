package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599220NVl {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("num")
    public final int LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C599220NVl(String name, int i, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = url;
    }
}
