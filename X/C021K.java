package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021K implements InterfaceC1199770hDY {

    @SerializedName("icon")
    public String LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("type")
    public int LIZJ;

    @SerializedName("schema")
    public String LIZLLL;

    @SerializedName("id")
    public Integer LJ;

    @SerializedName("button_type")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C021K)) {
            return false;
        }
        C021K c021k = (C021K) obj;
        return Intrinsics.areEqual(this.LIZ, c021k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c021k.LIZIZ) && this.LIZJ == c021k.LIZJ && Intrinsics.areEqual(this.LIZLLL, c021k.LIZLLL) && Intrinsics.areEqual(this.LJ, c021k.LJ) && Intrinsics.areEqual(this.LJFF, c021k.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelItem(icon=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", id=");
        sb.append(this.LJ);
        sb.append(", buttonType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1199770hDY
    public final int LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1199770hDY
    public final String name() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1199770hDY
    public final String schema() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1199770hDY
    public final String LIZ() {
        String str = this.LJFF;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C021K() {
        this(null, null, -1, null, null, null);
    }

    @Override // X.InterfaceC1199770hDY
    public final int id() {
        Integer num = this.LJ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public C021K(String str, String str2, int i, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = str4;
    }
}
