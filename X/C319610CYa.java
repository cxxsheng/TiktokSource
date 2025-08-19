package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319610CYa {

    @SerializedName("enable_preload")
    public Boolean LIZ;

    @SerializedName("feed")
    public C0CXO LIZIZ;

    @SerializedName("enter_mall")
    public final C0CXO LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319610CYa)) {
            return false;
        }
        C319610CYa c319610CYa = (C319610CYa) obj;
        return Intrinsics.areEqual(this.LIZ, c319610CYa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319610CYa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319610CYa.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        C0CXO c0cxo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0cxo == null ? 0 : c0cxo.hashCode())) * 31;
        C0CXO c0cxo2 = this.LIZJ;
        return iHashCode2 + (c0cxo2 != null ? c0cxo2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxCardPreCreateConfig(enablePreload=");
        sb.append(this.LIZ);
        sb.append(", feedConfig=");
        sb.append(this.LIZIZ);
        sb.append(", enterMallConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319610CYa() {
        this(Boolean.FALSE, null, null);
    }

    public C319610CYa(Boolean bool, C0CXO c0cxo, C0CXO c0cxo2) {
        this.LIZ = bool;
        this.LIZIZ = c0cxo;
        this.LIZJ = c0cxo2;
    }
}
