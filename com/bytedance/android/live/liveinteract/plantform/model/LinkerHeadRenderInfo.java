package com.bytedance.android.live.liveinteract.plantform.model;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkerHeadRenderInfo {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Bitmap LJ;
    public final View LJFF;
    public final float LJI;
    public final View LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkerHeadRenderInfo)) {
            return false;
        }
        LinkerHeadRenderInfo linkerHeadRenderInfo = (LinkerHeadRenderInfo) obj;
        return Float.compare(this.LIZ, linkerHeadRenderInfo.LIZ) == 0 && Float.compare(this.LIZIZ, linkerHeadRenderInfo.LIZIZ) == 0 && this.LIZJ == linkerHeadRenderInfo.LIZJ && this.LIZLLL == linkerHeadRenderInfo.LIZLLL && Intrinsics.areEqual(this.LJ, linkerHeadRenderInfo.LJ) && Intrinsics.areEqual(this.LJFF, linkerHeadRenderInfo.LJFF) && Float.compare(this.LJI, linkerHeadRenderInfo.LJI) == 0 && Intrinsics.areEqual(this.LJII, linkerHeadRenderInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, linkerHeadRenderInfo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, linkerHeadRenderInfo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, linkerHeadRenderInfo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, linkerHeadRenderInfo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, linkerHeadRenderInfo.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, linkerHeadRenderInfo.LJIILIIL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Bitmap bitmap = this.LJ;
        int iHashCode = (iFloatToIntBits + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        View view = this.LJFF;
        int iHashCode2 = (((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + Float.floatToIntBits(this.LJI)) * 31;
        View view2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJIIL;
        return ((iHashCode6 + (num != null ? num.hashCode() : 0)) * 31) + this.LJIILIIL.hashCode();
    }

    public final Boolean getNoAvatar() {
        return this.LJIIJ;
    }

    public final Integer getRadius() {
        return this.LJIIL;
    }

    public final String getShape() {
        return this.LJIIJJI;
    }

    public final String getUid() {
        return this.LJIIIIZZ;
    }

    public final String getUrl() {
        return this.LJIIIZ;
    }

    public final String toString() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{LinkerHeadRenderInfo--uid:");
        sb.append(this.LJIIIIZZ);
        sb.append(", x:");
        sb.append(this.LIZ);
        sb.append(", y:");
        sb.append(this.LIZIZ);
        sb.append(", width:");
        sb.append(this.LIZJ);
        sb.append(", height:");
        sb.append(this.LIZLLL);
        sb.append(", bimap:");
        Bitmap bitmap = this.LJ;
        if (bitmap != null) {
            iHashCode = bitmap.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LinkerHeadRenderInfo(float f, float f2, int i, int i2, float f3, String str, Boolean bool, int i3) {
        String str2;
        String str3;
        Integer num;
        Boolean bool2 = bool;
        if ((i3 & 512) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        bool2 = (i3 & 1024) != 0 ? null : bool2;
        if ((i3 & 2048) != 0) {
            str3 = "circle";
        } else {
            str3 = null;
        }
        if ((i3 & 4096) != 0) {
            num = 0;
        } else {
            num = null;
        }
        this(f, f2, i, i2, null, null, f3, null, str, str2, bool2, str3, num, (i3 & 8192) == 0 ? null : "");
    }

    public LinkerHeadRenderInfo(float f, float f2, int i, int i2, Bitmap bitmap, View view, float f3, View view2, String str, String url, Boolean bool, String str2, Integer num, String linkType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = bitmap;
        this.LJFF = view;
        this.LJI = f3;
        this.LJII = view2;
        this.LJIIIIZZ = str;
        this.LJIIIZ = url;
        this.LJIIJ = bool;
        this.LJIIJJI = str2;
        this.LJIIL = num;
        this.LJIILIIL = linkType;
    }
}
