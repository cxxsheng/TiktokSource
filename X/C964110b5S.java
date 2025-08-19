package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964110b5S {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("amount")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964110b5S)) {
            return false;
        }
        C964110b5S c964110b5S = (C964110b5S) obj;
        return Intrinsics.areEqual(this.LIZ, c964110b5S.LIZ) && this.LIZIZ == c964110b5S.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggToast(toast=");
        sb.append(this.LIZ);
        sb.append(", amount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C964110b5S() {
        this(null, 0);
    }

    public C964110b5S(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
