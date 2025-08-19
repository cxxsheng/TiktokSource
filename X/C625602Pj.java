package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625602Pj {

    @SerializedName("field")
    public final List<String> LIZ;

    @SerializedName("suffix")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C625602Pj) {
            return CheckNpe.checkEqual(((C625602Pj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntCommentAnchorText:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C625602Pj(List<String> fields, String suffix) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.LIZ = fields;
        this.LIZIZ = suffix;
    }
}
