package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534650KrE {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("temp")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534650KrE)) {
            return false;
        }
        C534650KrE c534650KrE = (C534650KrE) obj;
        return Intrinsics.areEqual(this.LIZ, c534650KrE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534650KrE.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Now(text=");
        sb.append(this.LIZ);
        sb.append(", temp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C534650KrE() {
        this(null, null);
    }

    public C534650KrE(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
