package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534660KrF {

    @SerializedName("location")
    public final C534710KrK LIZ;

    @SerializedName("now")
    public final C534650KrE LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534660KrF)) {
            return false;
        }
        C534660KrF c534660KrF = (C534660KrF) obj;
        return Intrinsics.areEqual(this.LIZ, c534660KrF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534660KrF.LIZIZ);
    }

    public final int hashCode() {
        C534710KrK c534710KrK = this.LIZ;
        int iHashCode = (c534710KrK == null ? 0 : c534710KrK.hashCode()) * 31;
        C534650KrE c534650KrE = this.LIZIZ;
        return iHashCode + (c534650KrE != null ? c534650KrE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(location=");
        sb.append(this.LIZ);
        sb.append(", now=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C534650KrE LIZ() {
        return this.LIZIZ;
    }

    public C534660KrF() {
        this(null, null);
    }

    public C534660KrF(C534710KrK c534710KrK, C534650KrE c534650KrE) {
        this.LIZ = c534710KrK;
        this.LIZIZ = c534650KrE;
    }
}
