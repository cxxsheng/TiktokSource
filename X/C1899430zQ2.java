package X;

import com.bytedance.android.blender.base.core.render.OperationEnum;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899430zQ2 {

    @SerializedName("op")
    public final OperationEnum LIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZIZ;

    @SerializedName("value")
    public final C359270Dw2 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1899430zQ2) {
            return CheckNpe.checkEqual(((C1899430zQ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Operation:%s,%s,%s", LIZ());
    }

    public final OperationEnum LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final C359270Dw2 LIZLLL() {
        return this.LIZJ;
    }

    public C1899430zQ2(OperationEnum op, String path, C359270Dw2 value) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = op;
        this.LIZIZ = path;
        this.LIZJ = value;
    }
}
