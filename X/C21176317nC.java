package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176317nC {

    @SerializedName("biz_page")
    public final String LIZ;

    @SerializedName("biz_scene")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21176317nC)) {
            return false;
        }
        C21176317nC c21176317nC = (C21176317nC) obj;
        return Intrinsics.areEqual(this.LIZ, c21176317nC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21176317nC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizChannelParams(bizPage=");
        sb.append(this.LIZ);
        sb.append(", bizScene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C21176317nC() {
        this(null, null);
    }

    public C21176317nC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
