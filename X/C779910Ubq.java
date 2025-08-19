package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ubq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779910Ubq {

    @SerializedName("uri")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Data:%s", this.LIZ);
    }

    public C779910Ubq(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779910Ubq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C779910Ubq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
