package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537910KwU {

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
    public final InterfaceC536510KuE LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C537910KwU)) {
            return false;
        }
        C537910KwU c537910KwU = (C537910KwU) obj;
        return this.LIZ == c537910KwU.LIZ && Intrinsics.areEqual(this.LIZIZ, c537910KwU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c537910KwU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c537910KwU.LIZLLL) && Intrinsics.areEqual(this.LJ, c537910KwU.LJ) && Intrinsics.areEqual(this.LJFF, c537910KwU.LJFF);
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
        InterfaceC536510KuE interfaceC536510KuE = this.LJFF;
        return iHashCode4 + (interfaceC536510KuE != null ? interfaceC536510KuE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameWidgetData(widgetId=");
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

    public C537910KwU() {
        this(0, null, null, null, null, null);
    }

    public static C537910KwU LIZ(C537910KwU c537910KwU, int i) {
        String str = c537910KwU.LIZIZ;
        String str2 = c537910KwU.LIZJ;
        String str3 = c537910KwU.LIZLLL;
        String str4 = c537910KwU.LJ;
        InterfaceC536510KuE interfaceC536510KuE = c537910KwU.LJFF;
        c537910KwU.getClass();
        return new C537910KwU(i, str, str2, str3, str4, interfaceC536510KuE);
    }

    public C537910KwU(int i, String str, String str2, String str3, String str4, InterfaceC536510KuE interfaceC536510KuE) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = interfaceC536510KuE;
    }
}
