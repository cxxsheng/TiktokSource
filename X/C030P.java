package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030P, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030P {

    @SerializedName("feature_name")
    public final String LIZ;

    @SerializedName("is_strict_session_mode")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030P) {
            return CheckNpe.checkEqual(((C030P) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionIndexFeatureConfigBean:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C030P() {
        this("", 0);
    }

    public C030P(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
    }
}
