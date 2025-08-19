package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723800uql {

    @SerializedName("goods_entrance_show")
    public final boolean LIZ;

    @SerializedName("order_entrance_show")
    public final boolean LIZIZ;

    @SerializedName("goods_entrance_schema")
    public final String LIZJ;

    @SerializedName("order_entrance_schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1723800uql)) {
            return false;
        }
        C1723800uql c1723800uql = (C1723800uql) obj;
        return this.LIZ == c1723800uql.LIZ && this.LIZIZ == c1723800uql.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1723800uql.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1723800uql.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPigeonKolInfo(goodsEntranceShow=");
        sb.append(this.LIZ);
        sb.append(", orderEntranceShow=");
        sb.append(this.LIZIZ);
        sb.append(", goodsEntranceSchema=");
        sb.append(this.LIZJ);
        sb.append(", orderEntranceSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1723800uql() {
        this(false, false, "aweme://lynxview?channel=fe_lynx_daren_select_good&bundle=template.js&hide_nav_bar=1&trans_status_bar=0&status_bar_color=fff&status_font_dark=1&dynamic=1&use_rifle=1", "aweme://lynxview?channel=fe_lynx_daren_select_order&bundle=template.js&hide_nav_bar=1&trans_status_bar=0&status_bar_color=fff&status_font_dark=1&dynamic=1&use_rifle=1");
    }

    public C1723800uql(boolean z, boolean z2, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
