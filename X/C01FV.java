package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01FV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FV {

    @SerializedName("prefix")
    public final String LIZ;

    @SerializedName("refactor_enable")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FV) {
            return CheckNpe.checkEqual(((C01FV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeeplinkRefactorSetting$DeepLinkRefactorModel:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C01FV(String prefix, boolean z) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = prefix;
        this.LIZIZ = z;
    }
}
