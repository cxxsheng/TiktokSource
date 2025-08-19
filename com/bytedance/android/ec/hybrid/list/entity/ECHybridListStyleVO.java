package com.bytedance.android.ec.hybrid.list.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridListStyleVO implements Cloneable {
    public Double a;
    public Double b;
    public Double c;
    public Double d;
    public Double e;
    public Double f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public String k;

    public final Double getMarginBottom() {
        return this.d;
    }

    public final Double getMarginTop() {
        return this.c;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECHybridListStyleVO clone() {
        ECHybridListStyleVO eCHybridListStyleVO = new ECHybridListStyleVO();
        eCHybridListStyleVO.a = this.a;
        eCHybridListStyleVO.b = this.b;
        eCHybridListStyleVO.c = this.c;
        eCHybridListStyleVO.d = this.d;
        eCHybridListStyleVO.e = this.e;
        eCHybridListStyleVO.f = this.f;
        eCHybridListStyleVO.g = this.g;
        eCHybridListStyleVO.h = this.h;
        eCHybridListStyleVO.i = this.i;
        eCHybridListStyleVO.j = this.j;
        eCHybridListStyleVO.k = this.k;
        return eCHybridListStyleVO;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        Double d = this.a;
        int iHashCode10 = 0;
        if (d != null) {
            iHashCode = d.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Double d2 = this.b;
        if (d2 != null) {
            iHashCode2 = d2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Double d3 = this.c;
        if (d3 != null) {
            iHashCode3 = d3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Double d4 = this.d;
        if (d4 != null) {
            iHashCode4 = d4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Double d5 = this.e;
        if (d5 != null) {
            iHashCode5 = d5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        Double d6 = this.f;
        if (d6 != null) {
            iHashCode6 = d6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str = this.h;
        if (str != null) {
            iHashCode7 = str.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        String str2 = this.i;
        if (str2 != null) {
            iHashCode8 = str2.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        String str3 = this.j;
        if (str3 != null) {
            iHashCode9 = str3.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        String str4 = this.k;
        if (str4 != null) {
            iHashCode10 = str4.hashCode();
        }
        return i9 + iHashCode10;
    }

    public final void setBackgroundColor(String str) {
        this.i = str;
    }

    public final void setBackgroundImageUri(String str) {
        this.h = str;
    }

    public final void setItemGapH(Double d) {
        this.e = d;
    }

    public final void setItemGapV(Double d) {
        this.f = d;
    }

    public final void setMarginBottom(Double d) {
        this.d = d;
    }

    public final void setMarginLeft(Double d) {
        this.a = d;
    }

    public final void setMarginRight(Double d) {
        this.b = d;
    }

    public final void setMarginTop(Double d) {
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ECHybridListStyleVO)) {
            return false;
        }
        ECHybridListStyleVO eCHybridListStyleVO = (ECHybridListStyleVO) obj;
        if (!Intrinsics.areEqual(this.a, eCHybridListStyleVO.a) || !Intrinsics.areEqual(this.b, eCHybridListStyleVO.b) || !Intrinsics.areEqual(this.c, eCHybridListStyleVO.c) || !Intrinsics.areEqual(this.d, eCHybridListStyleVO.d) || !Intrinsics.areEqual(this.i, eCHybridListStyleVO.i) || !Intrinsics.areEqual(this.h, eCHybridListStyleVO.h) || !Intrinsics.areEqual(this.k, eCHybridListStyleVO.k) || !Intrinsics.areEqual(this.j, eCHybridListStyleVO.j) || !Intrinsics.areEqual(this.e, eCHybridListStyleVO.e) || !Intrinsics.areEqual(this.f, eCHybridListStyleVO.f)) {
            return false;
        }
        return true;
    }
}
