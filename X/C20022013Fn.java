package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20022013Fn {

    @SerializedName("material_type")
    public int LIZ;

    @SerializedName("ad_info")
    public C20021913Fm LIZIZ;

    @SerializedName("disable_optimize_gapN")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20022013Fn)) {
            return false;
        }
        C20022013Fn c20022013Fn = (C20022013Fn) obj;
        return this.LIZ == c20022013Fn.LIZ && Intrinsics.areEqual(this.LIZIZ, c20022013Fn.LIZIZ) && this.LIZJ == c20022013Fn.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C20021913Fm c20021913Fm = this.LIZIZ;
        return ((i + (c20021913Fm == null ? 0 : c20021913Fm.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimilarIncentiveAdQuery(materialType=");
        sb.append(this.LIZ);
        sb.append(", adInfo=");
        sb.append(this.LIZIZ);
        sb.append(", disableOptimizeGapN=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C20022013Fn() {
        this(4, new C20021913Fm(3, "2801002", 0, 28010, 0), false);
    }

    public final C20021913Fm LIZ() {
        C20021913Fm c20021913Fm = this.LIZIZ;
        if (c20021913Fm != null) {
            return c20021913Fm;
        }
        C20021913Fm c20021913Fm2 = new C20021913Fm(3, "2801002", 0, 28010, 0);
        this.LIZIZ = c20021913Fm2;
        return c20021913Fm2;
    }

    public C20022013Fn(int i, C20021913Fm c20021913Fm, boolean z) {
        this.LIZ = i;
        this.LIZIZ = c20021913Fm;
        this.LIZJ = z;
    }
}
