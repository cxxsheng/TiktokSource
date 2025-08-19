package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166140gLJ {

    @SerializedName("middle")
    public final String LIZ;

    @SerializedName("sug")
    public final String LIZIZ;

    @SerializedName("result")
    public final C1175110gZm LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1166140gLJ)) {
            return false;
        }
        C1166140gLJ c1166140gLJ = (C1166140gLJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1166140gLJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1166140gLJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1166140gLJ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1175110gZm c1175110gZm = this.LIZJ;
        return iHashCode2 + (c1175110gZm != null ? c1175110gZm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchBtmConfigBean(middleBtm=");
        sb.append(this.LIZ);
        sb.append(", sugBtm=");
        sb.append(this.LIZIZ);
        sb.append(", result=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1175110gZm LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1166140gLJ() {
        this(null, null, null);
    }

    public C1166140gLJ(String str, String str2, C1175110gZm c1175110gZm) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1175110gZm;
    }
}
