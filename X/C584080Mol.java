package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584080Mol {

    @SerializedName("schema_relax_condition")
    public List<String> LIZ;

    @SerializedName("schema_strict_condition")
    public List<String> LIZIZ;

    @SerializedName("schema_inner_condition")
    public List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584080Mol)) {
            return false;
        }
        C584080Mol c584080Mol = (C584080Mol) obj;
        return Intrinsics.areEqual(this.LIZ, c584080Mol.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584080Mol.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584080Mol.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallSevenSplitOpenCondition(schemaRelaxCondition=");
        sb.append(this.LIZ);
        sb.append(", schemaStrictCondition=");
        sb.append(this.LIZIZ);
        sb.append(", schemaInnerCondition=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C584080Mol() {
        this(null, null, null);
    }

    public C584080Mol(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
