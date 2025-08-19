package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368460EPx {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName("template_type")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368460EPx) {
            return CheckNpe.checkEqual(((C368460EPx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UlikeMergedTemplateInfo:%s,%s", LIZ());
    }

    public C368460EPx(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
