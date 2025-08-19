package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CategoryInfo implements Serializable {

    @SerializedName("category")
    public final String category;

    @SerializedName("first_cid")
    public final Integer firstCid;

    @SerializedName("first_name")
    public final String firstName;

    @SerializedName("second_cid")
    public final Integer secondCid;

    @SerializedName("third_cid")
    public final Integer thirdCid;

    public final CategoryInfo copy(Integer num, String str, String str2, Integer num2, Integer num3) {
        return new CategoryInfo(num, str, str2, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryInfo)) {
            return false;
        }
        CategoryInfo categoryInfo = (CategoryInfo) obj;
        return Intrinsics.areEqual(this.firstCid, categoryInfo.firstCid) && Intrinsics.areEqual(this.category, categoryInfo.category) && Intrinsics.areEqual(this.firstName, categoryInfo.firstName) && Intrinsics.areEqual(this.secondCid, categoryInfo.secondCid) && Intrinsics.areEqual(this.thirdCid, categoryInfo.thirdCid);
    }

    public int hashCode() {
        Integer num = this.firstCid;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.category;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.secondCid;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.thirdCid;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryInfo(firstCid=");
        sb.append(this.firstCid);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(", firstName=");
        sb.append(this.firstName);
        sb.append(", secondCid=");
        sb.append(this.secondCid);
        sb.append(", thirdCid=");
        sb.append(this.thirdCid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategory() {
        return this.category;
    }

    public final Integer getFirstCid() {
        return this.firstCid;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final Integer getSecondCid() {
        return this.secondCid;
    }

    public final Integer getThirdCid() {
        return this.thirdCid;
    }

    public CategoryInfo() {
        this(null, null, null, null, null);
    }

    public CategoryInfo(Integer num, String str, String str2, Integer num2, Integer num3) {
        this.firstCid = num;
        this.category = str;
        this.firstName = str2;
        this.secondCid = num2;
        this.thirdCid = num3;
    }
}
