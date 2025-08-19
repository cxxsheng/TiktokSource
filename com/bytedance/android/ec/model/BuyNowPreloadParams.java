package com.bytedance.android.ec.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.BuyNowServiceTag;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class BuyNowPreloadParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<BuyNowPreloadParams> CREATOR = new Parcelable.Creator<BuyNowPreloadParams>() { // from class: X.0NyT
        @Override // android.os.Parcelable.Creator
        public final BuyNowPreloadParams[] newArray(int i) {
            return new BuyNowPreloadParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BuyNowPreloadParams createFromParcel(Parcel parcel) {
            boolean z;
            Long lValueOf;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            BuyNowServiceTag buyNowServiceTagCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                buyNowServiceTagCreateFromParcel = BuyNowServiceTag.CREATOR.createFromParcel(parcel);
            }
            return new BuyNowPreloadParams(z, string, string2, string3, string4, string5, lValueOf, numValueOf, buyNowServiceTagCreateFromParcel);
        }
    };
    public Integer count;
    public String goodCover;
    public final String goodTitle;
    public final String goodTitleTags;
    public final boolean isNativeBuyNowSchema;
    public Long price;
    public final BuyNowServiceTag serviceTag;
    public final String shopCover;
    public final String shopName;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isNativeBuyNowSchema ? 1 : 0);
        dest.writeString(this.shopCover);
        dest.writeString(this.shopName);
        dest.writeString(this.goodCover);
        dest.writeString(this.goodTitleTags);
        dest.writeString(this.goodTitle);
        Long l = this.price;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.count;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        BuyNowServiceTag buyNowServiceTag = this.serviceTag;
        if (buyNowServiceTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            buyNowServiceTag.writeToParcel(dest, i);
        }
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getGoodCover() {
        return this.goodCover;
    }

    public final String getGoodTitle() {
        return this.goodTitle;
    }

    public final String getGoodTitleTags() {
        return this.goodTitleTags;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final BuyNowServiceTag getServiceTag() {
        return this.serviceTag;
    }

    public final String getShopCover() {
        return this.shopCover;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final boolean isNativeBuyNowSchema() {
        return this.isNativeBuyNowSchema;
    }

    public BuyNowPreloadParams() {
        this(false, null, null, null, null, null, null, null, null);
    }

    public final JSONObject asJSONDescription() {
        JSONObject jSONObjectAsJSONDescription;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_native_buy_now_schema", this.isNativeBuyNowSchema);
        jSONObject.put("shop_cover", this.shopCover);
        jSONObject.put("shop_name", this.shopName);
        jSONObject.put("good_cover", this.goodCover);
        jSONObject.put("good_title_tags", this.goodTitleTags);
        jSONObject.put("good_title", this.goodTitle);
        jSONObject.put("price", this.price);
        jSONObject.put("count", this.count);
        BuyNowServiceTag buyNowServiceTag = this.serviceTag;
        if (buyNowServiceTag != null) {
            jSONObjectAsJSONDescription = buyNowServiceTag.asJSONDescription();
        } else {
            jSONObjectAsJSONDescription = null;
        }
        jSONObject.put("service_tag", jSONObjectAsJSONDescription);
        return jSONObject;
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setGoodCover(String str) {
        this.goodCover = str;
    }

    public final void setPrice(Long l) {
        this.price = l;
    }

    public BuyNowPreloadParams(boolean z, String str, String str2, String str3, String str4, String str5, Long l, Integer num, BuyNowServiceTag buyNowServiceTag) {
        this.isNativeBuyNowSchema = z;
        this.shopCover = str;
        this.shopName = str2;
        this.goodCover = str3;
        this.goodTitleTags = str4;
        this.goodTitle = str5;
        this.price = l;
        this.count = num;
        this.serviceTag = buyNowServiceTag;
    }
}
