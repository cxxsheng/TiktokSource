package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412560Fzn {

    @SerializedName("gold")
    public final C412550Fzm LIZ;

    @SerializedName("energy")
    public final C412550Fzm LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412560Fzn)) {
            return false;
        }
        C412560Fzn c412560Fzn = (C412560Fzn) obj;
        return Intrinsics.areEqual(this.LIZ, c412560Fzn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412560Fzn.LIZIZ);
    }

    public final int hashCode() {
        C412550Fzm c412550Fzm = this.LIZ;
        int iHashCode = (c412550Fzm == null ? 0 : c412550Fzm.hashCode()) * 31;
        C412550Fzm c412550Fzm2 = this.LIZIZ;
        return iHashCode + (c412550Fzm2 != null ? c412550Fzm2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardMap(goldItem=");
        sb.append(this.LIZ);
        sb.append(", energyItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C412550Fzm LIZ() {
        return this.LIZIZ;
    }

    public final C412550Fzm LIZIZ() {
        return this.LIZ;
    }

    public C412560Fzn() {
        this(null, null);
    }

    public C412560Fzn(C412550Fzm c412550Fzm, C412550Fzm c412550Fzm2) {
        this.LIZ = c412550Fzm;
        this.LIZIZ = c412550Fzm2;
    }
}
