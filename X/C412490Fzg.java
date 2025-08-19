package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412490Fzg {

    @SerializedName("reward_num")
    public final int LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412490Fzg)) {
            return false;
        }
        C412490Fzg c412490Fzg = (C412490Fzg) obj;
        return this.LIZ == c412490Fzg.LIZ && Intrinsics.areEqual(this.LIZIZ, c412490Fzg.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(rewardNum=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C412490Fzg() {
        this(0, null);
    }

    public C412490Fzg(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
