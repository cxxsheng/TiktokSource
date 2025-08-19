package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01I6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I6 {

    @SerializedName("pattern")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01I6) {
            return CheckNpe.checkEqual(((C01I6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecLinkConfigItem:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C01I6() {
        this("", -1);
    }

    public C01I6(String pattern, int i) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.LIZ = pattern;
        this.LIZIZ = i;
    }
}
