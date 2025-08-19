package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveListSkinConfig {
    public Integer LIZ;
    public List<Integer> LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public String LJ;
    public Integer LJFF;

    public LiveListSkinConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveListSkinConfig)) {
            return false;
        }
        LiveListSkinConfig liveListSkinConfig = (LiveListSkinConfig) obj;
        return Intrinsics.areEqual(this.LIZ, liveListSkinConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, liveListSkinConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, liveListSkinConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, liveListSkinConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, liveListSkinConfig.LJ) && Intrinsics.areEqual(this.LJFF, liveListSkinConfig.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.LJFF;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveListSkinConfig(textColor=");
        sb.append(this.LIZ);
        sb.append(", gradientColors=");
        sb.append(this.LIZIZ);
        sb.append(", borderColor=");
        sb.append(this.LIZJ);
        sb.append(", bkgColor=");
        sb.append(this.LIZLLL);
        sb.append(", filePath=");
        sb.append(this.LJ);
        sb.append(", fontSize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBkgColor() {
        return this.LIZLLL;
    }

    public final Integer getBorderColor() {
        return this.LIZJ;
    }

    public final String getFilePath() {
        return this.LJ;
    }

    public final Integer getFontSize() {
        return this.LJFF;
    }

    public final Integer getTextColor() {
        return this.LIZ;
    }

    public final boolean shouldChangeListSkin() {
        if (this.LIZ == null && this.LIZIZ == null && this.LIZJ == null && this.LIZLLL == null && this.LJ == null && this.LJFF == null) {
            return false;
        }
        return true;
    }

    public final void setBkgColor(Integer num) {
        this.LIZLLL = num;
    }

    public final void setBorderColor(Integer num) {
        this.LIZJ = num;
    }

    public final void setFilePath(String str) {
        this.LJ = str;
    }

    public final void setFontSize(Integer num) {
        this.LJFF = num;
    }

    public final void setGradientColors(List<Integer> list) {
        this.LIZIZ = list;
    }

    public final void setTextColor(Integer num) {
        this.LIZ = num;
    }

    public LiveListSkinConfig(Integer num, List list, Integer num2, Integer num3, String str, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        num = (i & 1) != 0 ? null : num;
        list = (i & 2) != 0 ? null : list;
        num2 = (i & 4) != 0 ? null : num2;
        num3 = (i & 8) != 0 ? null : num3;
        str = (i & 16) != 0 ? null : str;
        num4 = (i & 32) != 0 ? null : num4;
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str;
        this.LJFF = num4;
    }
}
