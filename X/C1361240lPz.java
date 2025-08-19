package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361240lPz {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("group_info")
    public C1361230lPy LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1361240lPz)) {
            return false;
        }
        C1361240lPz c1361240lPz = (C1361240lPz) obj;
        return this.LIZ == c1361240lPz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1361240lPz.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1361230lPy c1361230lPy = this.LIZIZ;
        return i + (c1361230lPy == null ? 0 : c1361230lPy.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fGroupStruct(status=");
        sb.append(this.LIZ);
        sb.append(", groupInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1361230lPy LIZ() {
        return this.LIZIZ;
    }

    public C1361240lPz() {
        this(0, null);
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public C1361240lPz(int i, C1361230lPy c1361230lPy) {
        this.LIZ = i;
        this.LIZIZ = c1361230lPy;
    }
}
