package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14I6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14I6 {

    @SerializedName("strategy")
    public int LIZ;

    @SerializedName("version")
    public String LIZIZ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C14I6() {
        this(0, "10000");
    }

    public C14I6(int i, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = i;
        this.LIZIZ = version;
    }
}
