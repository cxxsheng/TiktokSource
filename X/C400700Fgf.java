package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400700Fgf {

    @SerializedName("version")
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelInfo:%s", this.LIZ);
    }

    public C400700Fgf(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400700Fgf)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C400700Fgf) obj).LIZ}, new Object[]{this.LIZ});
    }
}
