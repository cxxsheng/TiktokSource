package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537940KwX {

    @SerializedName("widget_id")
    public final int LIZ;

    @SerializedName("mp_id")
    public final String LIZIZ;

    @SerializedName("mp_name")
    public final String LIZJ;

    @SerializedName("mp_icon")
    public final String LIZLLL;

    @SerializedName("mp_schema")
    public final String LJ;
    public final InterfaceC537950KwY LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C537940KwX)) {
            return false;
        }
        C537940KwX c537940KwX = (C537940KwX) obj;
        return this.LIZ == c537940KwX.LIZ && Intrinsics.areEqual(this.LIZIZ, c537940KwX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c537940KwX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c537940KwX.LIZLLL) && Intrinsics.areEqual(this.LJ, c537940KwX.LJ) && Intrinsics.areEqual(this.LJFF, c537940KwX.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InterfaceC537950KwY interfaceC537950KwY = this.LJFF;
        return iHashCode4 + (interfaceC537950KwY != null ? interfaceC537950KwY.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppWidgetData(widgetId=");
        sb.append(this.LIZ);
        sb.append(", mpId=");
        sb.append(this.LIZIZ);
        sb.append(", mpName=");
        sb.append(this.LIZJ);
        sb.append(", mpIcon=");
        sb.append(this.LIZLLL);
        sb.append(", mpSchema=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C537940KwX() {
        this(0, null, null, null, null, null);
    }

    public static C537940KwX LIZ(C537940KwX c537940KwX, int i) {
        String str = c537940KwX.LIZIZ;
        String str2 = c537940KwX.LIZJ;
        String str3 = c537940KwX.LIZLLL;
        String str4 = c537940KwX.LJ;
        InterfaceC537950KwY interfaceC537950KwY = c537940KwX.LJFF;
        c537940KwX.getClass();
        return new C537940KwX(i, str, str2, str3, str4, interfaceC537950KwY);
    }

    public C537940KwX(int i, String str, String str2, String str3, String str4, InterfaceC537950KwY interfaceC537950KwY) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = interfaceC537950KwY;
    }
}
