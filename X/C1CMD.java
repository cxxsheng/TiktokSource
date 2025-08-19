package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMD, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMD {

    @SerializedName("font_size")
    public final Float LIZ;

    @SerializedName("icon_size")
    public final Integer LIZIZ;

    @SerializedName("height")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CMD)) {
            return false;
        }
        C1CMD c1cmd = (C1CMD) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1cmd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1cmd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1cmd.LIZJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonConfig(fontSize=");
        sb.append(this.LIZ);
        sb.append(", iconSize=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public C1CMD() {
        this(null, null, null);
    }

    public final C1CMD LIZ(C1CMD c1cmd) {
        if (c1cmd == null) {
            return this;
        }
        Float f = c1cmd.LIZ;
        if (f == null) {
            f = this.LIZ;
        }
        Integer num = c1cmd.LIZIZ;
        if (num == null) {
            num = this.LIZIZ;
        }
        Integer num2 = c1cmd.LIZJ;
        if (num2 == null) {
            num2 = this.LIZJ;
        }
        return new C1CMD(f, num, num2);
    }

    public C1CMD(Float f, Integer num, Integer num2) {
        this.LIZ = f;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
