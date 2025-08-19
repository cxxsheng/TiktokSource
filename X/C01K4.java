package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01K4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K4 {

    @SerializedName("value")
    public Map<String, Integer> LIZ;

    public final Map<String, Integer> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPHashCached:%s", this.LIZ);
    }

    public C01K4() {
        this(new LinkedHashMap());
    }

    public C01K4(Map<String, Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01K4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01K4) obj).LIZ}, new Object[]{this.LIZ});
    }
}
