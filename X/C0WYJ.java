package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYJ {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("open_icon")
    public final C0WY2 LIZIZ;

    @SerializedName("close_icon")
    public final C0WY2 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WYJ)) {
            return false;
        }
        C0WYJ c0wyj = (C0WYJ) obj;
        return this.LIZ == c0wyj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0wyj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wyj.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C0WY2 c0wy2 = this.LIZIZ;
        int iHashCode = (i + (c0wy2 == null ? 0 : c0wy2.hashCode())) * 31;
        C0WY2 c0wy22 = this.LIZJ;
        return iHashCode + (c0wy22 != null ? c0wy22.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetsEye(status=");
        sb.append(this.LIZ);
        sb.append(", openIcon=");
        sb.append(this.LIZIZ);
        sb.append(", closeIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0WY2 LIZ() {
        return this.LIZJ;
    }

    public final C0WY2 LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }

    public C0WYJ(int i, C0WY2 c0wy2, C0WY2 c0wy22) {
        this.LIZ = i;
        this.LIZIZ = c0wy2;
        this.LIZJ = c0wy22;
    }
}
