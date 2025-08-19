package com.bytedance.android.live.profit.privilege.model.paygrade;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PayGrade {
    public final IGradeBuffInfo buff_info;
    public final int describe_type;
    public final Map<String, String> extra;
    public final String grade_describe;
    public final boolean grade_describe_shining;
    public final long level;
    public final IImageModel new_im_icon_with_level;
    public final IImageModel new_live_icon;
    public final long score;
    public final long this_grade_max_diamond;
    public final long this_grade_min_diamond;

    public final PayGrade copy(long j, long j2, long j3, long j4, String str, IImageModel iImageModel, IImageModel iImageModel2, IGradeBuffInfo iGradeBuffInfo, boolean z, int i, Map<String, String> map) {
        return new PayGrade(j, j2, j3, j4, str, iImageModel, iImageModel2, iGradeBuffInfo, z, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayGrade)) {
            return false;
        }
        PayGrade payGrade = (PayGrade) obj;
        return this.score == payGrade.score && this.level == payGrade.level && this.this_grade_min_diamond == payGrade.this_grade_min_diamond && this.this_grade_max_diamond == payGrade.this_grade_max_diamond && Intrinsics.areEqual(this.grade_describe, payGrade.grade_describe) && Intrinsics.areEqual(this.new_im_icon_with_level, payGrade.new_im_icon_with_level) && Intrinsics.areEqual(this.new_live_icon, payGrade.new_live_icon) && Intrinsics.areEqual(this.buff_info, payGrade.buff_info) && this.grade_describe_shining == payGrade.grade_describe_shining && this.describe_type == payGrade.describe_type && Intrinsics.areEqual(this.extra, payGrade.extra);
    }

    public int hashCode() {
        long j = this.score;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.level;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.this_grade_min_diamond;
        long j4 = this.this_grade_max_diamond;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        String str = this.grade_describe;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel = this.new_im_icon_with_level;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.new_live_icon;
        int iHashCode3 = (iHashCode2 + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        IGradeBuffInfo iGradeBuffInfo = this.buff_info;
        int iHashCode4 = (((((iHashCode3 + (iGradeBuffInfo == null ? 0 : iGradeBuffInfo.hashCode())) * 31) + (this.grade_describe_shining ? 1231 : 1237)) * 31) + this.describe_type) * 31;
        Map<String, String> map = this.extra;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "PayGrade(score=" + this.score + ", level=" + this.level + ", this_grade_min_diamond=" + this.this_grade_min_diamond + ", this_grade_max_diamond=" + this.this_grade_max_diamond + ", grade_describe=" + this.grade_describe + ", new_im_icon_with_level=" + this.new_im_icon_with_level + ", new_live_icon=" + this.new_live_icon + ", buff_info=" + this.buff_info + ", grade_describe_shining=" + this.grade_describe_shining + ", describe_type=" + this.describe_type + ", extra=" + this.extra + ')';
    }

    public final IGradeBuffInfo getBuff_info() {
        return this.buff_info;
    }

    public final int getDescribe_type() {
        return this.describe_type;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getGrade_describe() {
        return this.grade_describe;
    }

    public final boolean getGrade_describe_shining() {
        return this.grade_describe_shining;
    }

    public final long getLevel() {
        return this.level;
    }

    public final IImageModel getNew_im_icon_with_level() {
        return this.new_im_icon_with_level;
    }

    public final IImageModel getNew_live_icon() {
        return this.new_live_icon;
    }

    public final long getScore() {
        return this.score;
    }

    public final long getThis_grade_max_diamond() {
        return this.this_grade_max_diamond;
    }

    public final long getThis_grade_min_diamond() {
        return this.this_grade_min_diamond;
    }

    public PayGrade() {
        this(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null);
    }

    public PayGrade(long j, long j2, long j3, long j4, String str, IImageModel iImageModel, IImageModel iImageModel2, IGradeBuffInfo iGradeBuffInfo, boolean z, int i, Map<String, String> map) {
        this.score = j;
        this.level = j2;
        this.this_grade_min_diamond = j3;
        this.this_grade_max_diamond = j4;
        this.grade_describe = str;
        this.new_im_icon_with_level = iImageModel;
        this.new_live_icon = iImageModel2;
        this.buff_info = iGradeBuffInfo;
        this.grade_describe_shining = z;
        this.describe_type = i;
        this.extra = map;
    }
}
