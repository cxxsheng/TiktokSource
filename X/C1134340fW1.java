package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134340fW1 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C1134380fW5 LIZ;

    @SerializedName("sub_title")
    public C1134380fW5 LIZIZ;

    @SerializedName("text_margin")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134340fW1)) {
            return false;
        }
        C1134340fW1 c1134340fW1 = (C1134340fW1) obj;
        return Intrinsics.areEqual(this.LIZ, c1134340fW1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134340fW1.LIZIZ) && this.LIZJ == c1134340fW1.LIZJ;
    }

    public final int hashCode() {
        C1134380fW5 c1134380fW5 = this.LIZ;
        int iHashCode = (c1134380fW5 == null ? 0 : c1134380fW5.hashCode()) * 31;
        C1134380fW5 c1134380fW52 = this.LIZIZ;
        return ((iHashCode + (c1134380fW52 != null ? c1134380fW52.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CenterText(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", textMargin=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1134380fW5 LIZ() {
        return this.LIZIZ;
    }

    public final C1134380fW5 LIZIZ() {
        return this.LIZ;
    }

    public C1134340fW1() {
        this(null, null, 0);
    }

    public C1134340fW1(C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, int i) {
        this.LIZ = c1134380fW5;
        this.LIZIZ = c1134380fW52;
        this.LIZJ = i;
    }
}
