package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409240FuR {

    @SerializedName("keyword")
    public final String LIZ;

    @SerializedName("media_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409240FuR)) {
            return false;
        }
        C409240FuR c409240FuR = (C409240FuR) obj;
        return Intrinsics.areEqual(this.LIZ, c409240FuR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409240FuR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichMediaMeta(keyword=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C409240FuR() {
        this(null, null);
    }

    public C409240FuR(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
