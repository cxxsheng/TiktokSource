package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AnnieSchemaItem {

    @SerializedName("btm")
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZJ;

    @SerializedName("add_btm_list")
    public final boolean LIZLLL;

    @SerializedName("btm_list_length")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnieSchemaItem)) {
            return false;
        }
        AnnieSchemaItem annieSchemaItem = (AnnieSchemaItem) obj;
        return Intrinsics.areEqual(this.LIZ, annieSchemaItem.LIZ) && Intrinsics.areEqual(this.LIZIZ, annieSchemaItem.LIZIZ) && Intrinsics.areEqual(this.LIZJ, annieSchemaItem.LIZJ) && this.LIZLLL == annieSchemaItem.LIZLLL && this.LJ == annieSchemaItem.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieSchemaItem(btm=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(", addBtmList=");
        sb.append(this.LIZLLL);
        sb.append(", btmListLength=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAddBtmList() {
        return this.LIZLLL;
    }

    public final int getBtmListLength() {
        return this.LJ;
    }

    public final String getPath() {
        return this.LIZJ;
    }

    public AnnieSchemaItem() {
        this(null, null, null, false, 0);
    }

    public AnnieSchemaItem(String str, String str2, String str3, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = i;
    }
}
