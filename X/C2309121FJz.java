package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309121FJz implements InterfaceC966000b8V {

    @SerializedName("left_margin")
    public final Float LIZ;

    @SerializedName("right_margin")
    public final Float LIZIZ;

    @SerializedName("left_padding")
    public final Float LIZJ;

    @SerializedName("right_padding")
    public final Float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309121FJz)) {
            return false;
        }
        C2309121FJz c2309121FJz = (C2309121FJz) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c2309121FJz.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2309121FJz.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c2309121FJz.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c2309121FJz.LIZLLL);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CtaItemSpacingConfig(leftMargin=");
        sb.append(this.LIZ);
        sb.append(", rightMargin=");
        sb.append(this.LIZIZ);
        sb.append(", leftPadding=");
        sb.append(this.LIZJ);
        sb.append(", rightPadding=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LIZIZ;
    }

    public final Float LIZLLL() {
        return this.LIZLLL;
    }

    public C2309121FJz() {
        this(null, null, null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZJ, this.LIZLLL, this.LIZIZ);
    }

    public C2309121FJz(Float f, Float f2, Float f3, Float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
