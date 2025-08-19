package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958580awX {

    @SerializedName("avatar")
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958580awX)) {
            return false;
        }
        C958580awX c958580awX = (C958580awX) obj;
        return Intrinsics.areEqual(this.LIZ, c958580awX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c958580awX.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleMarqueeVO(avatar=");
        sb.append(this.LIZ);
        sb.append(", desc=");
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

    public C958580awX() {
        this(null, null);
    }

    public C958580awX(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
