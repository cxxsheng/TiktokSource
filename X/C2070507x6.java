package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070507x6 {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("degradation_display")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2070507x6)) {
            return false;
        }
        C2070507x6 c2070507x6 = (C2070507x6) obj;
        return Intrinsics.areEqual(this.LIZ, c2070507x6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2070507x6.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CFMessageCard(enable=");
        sb.append(this.LIZ);
        sb.append(", degradationDisplay=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C2070507x6() {
        this(Boolean.FALSE, "该消息类型暂无法展示");
    }

    public C2070507x6(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
