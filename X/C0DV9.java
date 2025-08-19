package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DV9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DV9 {

    @SerializedName("tag_name")
    public final String LIZ;

    @SerializedName("tag_code")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DV9) {
            return CheckNpe.checkEqual(((C0DV9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiBannerTagStruct:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0DV9(String tagName, long j) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = tagName;
        this.LIZIZ = j;
    }
}
