package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01J8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01J8 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("width")
    public final int LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01J8) {
            return CheckNpe.checkEqual(((C01J8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HeadBgImage:%s,%s,%s", LIZ());
    }

    public C01J8(String url, int i, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
