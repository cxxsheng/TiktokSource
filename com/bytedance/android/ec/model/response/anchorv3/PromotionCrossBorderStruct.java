package com.bytedance.android.ec.model.response.anchorv3;

import X.C0D9X;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionCrossBorderStruct implements Serializable {
    public static final C0D9X Companion = new Object() { // from class: X.0D9X
    };

    @SerializedName("brand_country")
    public final CountryItemStruct brandCountry;

    @SerializedName("customs_clear_type")
    public final Integer customsClearType;

    @SerializedName("origin_place_text")
    public final String originPlaceText;

    @SerializedName("price_has_tax")
    public final Integer priceHasTax;

    @SerializedName("source_country")
    public final CountryItemStruct sourceCountry;

    @SerializedName("tax_describe")
    public final TaxDescribeStruct taxDescribe;

    @SerializedName("tax_text")
    public final String taxText;

    @SerializedName("warehouse_name")
    public final String wareHouseName;

    /* loaded from: classes.dex */
    public static final class TaxDescItemStruct implements Serializable {

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public final String content;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        @SerializedName("type")
        public final Integer type;

        @SerializedName("url")
        public final String url;

        @SerializedName("url_content")
        public final String urlContent;

        public final TaxDescItemStruct copy(Integer num, String str, String str2, String str3, String str4) {
            return new TaxDescItemStruct(num, str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaxDescItemStruct)) {
                return false;
            }
            TaxDescItemStruct taxDescItemStruct = (TaxDescItemStruct) obj;
            return Intrinsics.areEqual(this.type, taxDescItemStruct.type) && Intrinsics.areEqual(this.content, taxDescItemStruct.content) && Intrinsics.areEqual(this.url, taxDescItemStruct.url) && Intrinsics.areEqual(this.urlContent, taxDescItemStruct.urlContent) && Intrinsics.areEqual(this.title, taxDescItemStruct.title);
        }

        public int hashCode() {
            Integer num = this.type;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.content;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.url;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.urlContent;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.title;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TaxDescItemStruct(type=");
            sb.append(this.type);
            sb.append(", content=");
            sb.append(this.content);
            sb.append(", url=");
            sb.append(this.url);
            sb.append(", urlContent=");
            sb.append(this.urlContent);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getUrlContent() {
            return this.urlContent;
        }

        public TaxDescItemStruct() {
            this(null, null, null, null, null);
        }

        public TaxDescItemStruct(Integer num, String str, String str2, String str3, String str4) {
            this.type = num;
            this.content = str;
            this.url = str2;
            this.urlContent = str3;
            this.title = str4;
        }
    }

    public static final class TaxDescribeStruct implements Serializable {

        @SerializedName("describe")
        public final String describe;

        @SerializedName("has_tax_text")
        public final String has_tax_text;

        @SerializedName("tax_desc_item")
        public final List<TaxDescItemStruct> taxDescItems;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        public final String getDescribe() {
            return this.describe;
        }

        public final String getHas_tax_text() {
            return this.has_tax_text;
        }

        public final List<TaxDescItemStruct> getTaxDescItems() {
            return this.taxDescItems;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final CountryItemStruct getBrandCountry() {
        return this.brandCountry;
    }

    public final Integer getCustomsClearType() {
        return this.customsClearType;
    }

    public final String getOriginPlaceText() {
        return this.originPlaceText;
    }

    public final Integer getPriceHasTax() {
        return this.priceHasTax;
    }

    public final CountryItemStruct getSourceCountry() {
        return this.sourceCountry;
    }

    public final TaxDescribeStruct getTaxDescribe() {
        return this.taxDescribe;
    }

    public final String getTaxText() {
        return this.taxText;
    }

    public final String getWareHouseName() {
        return this.wareHouseName;
    }
}
