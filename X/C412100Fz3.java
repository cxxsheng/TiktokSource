package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412100Fz3 {

    @SerializedName("zstd_dict")
    public final C412090Fz2 LIZ;

    public final C412090Fz2 LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZstdDictSetting$ZstdDictConfigWrapper:%s", this.LIZ);
    }

    public C412100Fz3(C412090Fz2 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412100Fz3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C412100Fz3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
