package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309111FJy implements InterfaceC966000b8V {

    @SerializedName("start")
    public final Float LIZ;

    @SerializedName("max")
    public final Float LIZIZ;

    @SerializedName("min")
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309111FJy)) {
            return false;
        }
        C2309111FJy c2309111FJy = (C2309111FJy) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c2309111FJy.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2309111FJy.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c2309111FJy.LIZJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        return iHashCode2 + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgePositionConfigItem(start=");
        sb.append(this.LIZ);
        sb.append(", max=");
        sb.append(this.LIZIZ);
        sb.append(", min=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final Float LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LIZ;
    }

    public C2309111FJy() {
        this(null, null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public C2309111FJy(Float f, Float f2, Float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
