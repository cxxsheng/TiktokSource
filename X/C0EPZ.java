package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EPZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EPZ {

    @SerializedName("cnt_num")
    public final String LIZ;

    @SerializedName("cnt_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0EPZ)) {
            return false;
        }
        C0EPZ c0epz = (C0EPZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0epz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0epz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRateCntTextStruct(cntNum=");
        sb.append(this.LIZ);
        sb.append(", cntText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0EPZ() {
        this(null, null);
    }

    public C0EPZ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
