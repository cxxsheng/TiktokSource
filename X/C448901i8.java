package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448901i8 {

    @SerializedName("benefit_value")
    public final int LIZ;

    @SerializedName("benefit_unit")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C448901i8)) {
            return false;
        }
        C448901i8 c448901i8 = (C448901i8) obj;
        return this.LIZ == c448901i8.LIZ && Intrinsics.areEqual(this.LIZIZ, c448901i8.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRewardGrantResponseData(benefitValue=");
        sb.append(this.LIZ);
        sb.append(", benefitUnit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C448901i8() {
        this(-1, null);
    }

    public C448901i8(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
