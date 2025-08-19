package com.bytedance.android.ec.hybrid.list;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECHybridListItemType implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECHybridListItemType[] $VALUES;
    public static final Companion Companion;
    public static final ECHybridListItemType HYBRID_LIST_LOAD_MORE_VIEW_HOLDER;
    public static final ECHybridListItemType HYBRID_LIST_TITLE;

    @SerializedName("1007")
    public static final ECHybridListItemType HYBRID_TYPE_FAV_LOADING_CARD;
    public static final ECHybridListItemType INVALID;
    public static final ECHybridListItemType LOGIN_GUIDE_CARD;

    @SerializedName("51013")
    public static final ECHybridListItemType LYNX_CHIP_AREA_CARD;
    public static final ECHybridListItemType LYNX_VIEW_HOLDER_MAX;

    @SerializedName("51044")
    public static final ECHybridListItemType MALL_LYNX_VIDEO_CARD;

    @SerializedName("1011")
    public static final ECHybridListItemType NATIVE_FLEXIBLE_PRODUCT_CARD;

    @SerializedName("1010")
    public static final ECHybridListItemType NATIVE_HEADER_CHIP_AREA_CARD;

    @SerializedName("1008")
    public static final ECHybridListItemType NATIVE_LIVE_BIG_CARD;

    @SerializedName("1009")
    public static final ECHybridListItemType NATIVE_VIDEO_BIG_CARD;
    public static final ECHybridListItemType NATIVE_VIEW_HOLDER_MAX;

    @SerializedName("50000")
    public static final ECHybridListItemType SHOP_LYNX_CARD_DIVIDER;

    @SerializedName("52001")
    public static final ECHybridListItemType SHOP_LYNX_CARD_HEADER_CARD_V2;

    @SerializedName("51012")
    public static final ECHybridListItemType SHOP_LYNX_CARD_LIST_NEWCOMER_BANNER_ITEM;

    @SerializedName("18")
    public static final ECHybridListItemType SHOP_MEMBER_CARD;

    @SerializedName("19")
    public static final ECHybridListItemType SHOP_MEMBER_CARD_SINGLE;

    @SerializedName("50003")
    public static final ECHybridListItemType SHOP_MOMENTS_PRODUCT_GOOD_TOP_CARD;

    @SerializedName("50002")
    public static final ECHybridListItemType SHOP_MOMENTS_PRODUCT_SELL_TOP_CARD;

    @SerializedName("50001")
    public static final ECHybridListItemType SHOP_MOMENTS_PRODUCT_UPDATE_CARD;

    @SerializedName(ProfileManager.VERSION)
    public static final ECHybridListItemType SHOP_MOMENTS_SHORT_VIDEO_CARD;

    @SerializedName("2")
    public static final ECHybridListItemType SHOP_MOMENTS_SHORT_VIDEO_CARD_V2;

    @SerializedName("50004")
    public static final ECHybridListItemType SHOP_MOMENTS_WEBCAST_APPOINTMENT_CAR;

    @SerializedName("50006")
    public static final ECHybridListItemType SHOP_MOMENTS_WEBCAST_GOOD_TOP_CARD;

    @SerializedName("50005")
    public static final ECHybridListItemType SHOP_MOMENTS_WEBCAST_SELL_TOP_CARD;

    @SerializedName("50210")
    public static final ECHybridListItemType SHOP_PRODUCTS_TREND;

    @SerializedName("11")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_EMPTY;

    @SerializedName("16")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_EMPTY_NEW;

    @SerializedName("12")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_END;

    @SerializedName("6")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_MALL_CARD;

    @SerializedName("8")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCTS_FOOTER;

    @SerializedName("3")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD;

    @SerializedName("14")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE;

    @SerializedName("20")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE;

    @SerializedName("15")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE;

    @SerializedName("21")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE;

    @SerializedName("13")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE;

    @SerializedName("17")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND;

    @SerializedName("7")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER;

    @SerializedName("10")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_RECOMMEND_MULTI_SHOP_CARD;

    @SerializedName(GeckoXAdapter.DEFAULT_BUCKET_ID)
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_RECOMMEND_SHOP_CARD;

    @SerializedName("4")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_SORT_FILTER;

    @SerializedName("5")
    public static final ECHybridListItemType SHOP_PRODUCT_LIST_WINDOW_ENTRANCE;

    @SerializedName("103")
    public static final ECHybridListItemType SHOP_SLICE_CLOTHES_PREVIEW;

    @SerializedName("99")
    public static final ECHybridListItemType SHOP_SLICE_PRODUCT_CARD;

    @SerializedName("102")
    public static final ECHybridListItemType SHOP_SLICE_PRODUCT_CARD_NEW;

    @SerializedName("98")
    public static final ECHybridListItemType SHOP_SLICE_PRODUCT_CARD_SINGLE;

    @SerializedName("101")
    public static final ECHybridListItemType SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW;

    @SerializedName("1002")
    public static final ECHybridListItemType SHOP_VIEW_HOLDER_NATIVE_LIVE_CARD;

    @SerializedName("1001")
    public static final ECHybridListItemType SHOP_VIEW_HOLDER_NATIVE_VIDEO_CARD;

    @SerializedName("51001")
    public static final ECHybridListItemType UNKNOWN_1_CARD;

    @SerializedName("51008")
    public static final ECHybridListItemType UNKNOWN_2_CARD;

    @SerializedName("51009")
    public static final ECHybridListItemType UNKNOWN_3_CARD;

    @SerializedName("51199")
    public static final ECHybridListItemType UNKNOWN_4_CARD;
    public final int type;

    public static EnumEntries<ECHybridListItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ECHybridListItemType[] values() {
        return (ECHybridListItemType[]) $VALUES.clone();
    }

    static {
        ECHybridListItemType eCHybridListItemType = new ECHybridListItemType("INVALID", 0, -1);
        INVALID = eCHybridListItemType;
        ECHybridListItemType eCHybridListItemType2 = new ECHybridListItemType("SHOP_MOMENTS_SHORT_VIDEO_CARD", 1, 1);
        SHOP_MOMENTS_SHORT_VIDEO_CARD = eCHybridListItemType2;
        ECHybridListItemType eCHybridListItemType3 = new ECHybridListItemType("SHOP_MOMENTS_SHORT_VIDEO_CARD_V2", 2, 2);
        SHOP_MOMENTS_SHORT_VIDEO_CARD_V2 = eCHybridListItemType3;
        ECHybridListItemType eCHybridListItemType4 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD", 3, 3);
        SHOP_PRODUCT_LIST_PRODUCT_CARD = eCHybridListItemType4;
        ECHybridListItemType eCHybridListItemType5 = new ECHybridListItemType("SHOP_PRODUCT_LIST_SORT_FILTER", 4, 4);
        SHOP_PRODUCT_LIST_SORT_FILTER = eCHybridListItemType5;
        ECHybridListItemType eCHybridListItemType6 = new ECHybridListItemType("SHOP_PRODUCT_LIST_WINDOW_ENTRANCE", 5, 5);
        SHOP_PRODUCT_LIST_WINDOW_ENTRANCE = eCHybridListItemType6;
        ECHybridListItemType eCHybridListItemType7 = new ECHybridListItemType("SHOP_PRODUCT_LIST_MALL_CARD", 6, 6);
        SHOP_PRODUCT_LIST_MALL_CARD = eCHybridListItemType7;
        ECHybridListItemType eCHybridListItemType8 = new ECHybridListItemType("SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER", 7, 7);
        SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER = eCHybridListItemType8;
        ECHybridListItemType eCHybridListItemType9 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCTS_FOOTER", 8, 8);
        SHOP_PRODUCT_LIST_PRODUCTS_FOOTER = eCHybridListItemType9;
        ECHybridListItemType eCHybridListItemType10 = new ECHybridListItemType("SHOP_PRODUCT_LIST_RECOMMEND_SHOP_CARD", 9, 9);
        SHOP_PRODUCT_LIST_RECOMMEND_SHOP_CARD = eCHybridListItemType10;
        ECHybridListItemType eCHybridListItemType11 = new ECHybridListItemType("SHOP_PRODUCT_LIST_RECOMMEND_MULTI_SHOP_CARD", 10, 10);
        SHOP_PRODUCT_LIST_RECOMMEND_MULTI_SHOP_CARD = eCHybridListItemType11;
        ECHybridListItemType eCHybridListItemType12 = new ECHybridListItemType("SHOP_PRODUCT_LIST_EMPTY", 11, 11);
        SHOP_PRODUCT_LIST_EMPTY = eCHybridListItemType12;
        ECHybridListItemType eCHybridListItemType13 = new ECHybridListItemType("SHOP_PRODUCT_LIST_END", 12, 12);
        SHOP_PRODUCT_LIST_END = eCHybridListItemType13;
        ECHybridListItemType eCHybridListItemType14 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE", 13, 13);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE = eCHybridListItemType14;
        ECHybridListItemType eCHybridListItemType15 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE", 14, 14);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE = eCHybridListItemType15;
        ECHybridListItemType eCHybridListItemType16 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE", 15, 15);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE = eCHybridListItemType16;
        ECHybridListItemType eCHybridListItemType17 = new ECHybridListItemType("SHOP_PRODUCT_LIST_EMPTY_NEW", 16, 16);
        SHOP_PRODUCT_LIST_EMPTY_NEW = eCHybridListItemType17;
        ECHybridListItemType eCHybridListItemType18 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND", 17, 17);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_TREND = eCHybridListItemType18;
        ECHybridListItemType eCHybridListItemType19 = new ECHybridListItemType("SHOP_MEMBER_CARD", 18, 18);
        SHOP_MEMBER_CARD = eCHybridListItemType19;
        ECHybridListItemType eCHybridListItemType20 = new ECHybridListItemType("SHOP_MEMBER_CARD_SINGLE", 19, 19);
        SHOP_MEMBER_CARD_SINGLE = eCHybridListItemType20;
        ECHybridListItemType eCHybridListItemType21 = new ECHybridListItemType("SHOP_SLICE_PRODUCT_CARD_SINGLE", 20, 98);
        SHOP_SLICE_PRODUCT_CARD_SINGLE = eCHybridListItemType21;
        ECHybridListItemType eCHybridListItemType22 = new ECHybridListItemType("SHOP_SLICE_PRODUCT_CARD", 21, 99);
        SHOP_SLICE_PRODUCT_CARD = eCHybridListItemType22;
        ECHybridListItemType eCHybridListItemType23 = new ECHybridListItemType("SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW", 22, 101);
        SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW = eCHybridListItemType23;
        ECHybridListItemType eCHybridListItemType24 = new ECHybridListItemType("SHOP_SLICE_PRODUCT_CARD_NEW", 23, 102);
        SHOP_SLICE_PRODUCT_CARD_NEW = eCHybridListItemType24;
        ECHybridListItemType eCHybridListItemType25 = new ECHybridListItemType("SHOP_SLICE_CLOTHES_PREVIEW", 24, 103);
        SHOP_SLICE_CLOTHES_PREVIEW = eCHybridListItemType25;
        ECHybridListItemType eCHybridListItemType26 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE", 25, 20);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE = eCHybridListItemType26;
        ECHybridListItemType eCHybridListItemType27 = new ECHybridListItemType("SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE", 26, 21);
        SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE = eCHybridListItemType27;
        ECHybridListItemType eCHybridListItemType28 = new ECHybridListItemType("SHOP_LYNX_CARD_DIVIDER", 27, 50000);
        SHOP_LYNX_CARD_DIVIDER = eCHybridListItemType28;
        ECHybridListItemType eCHybridListItemType29 = new ECHybridListItemType("SHOP_MOMENTS_PRODUCT_UPDATE_CARD", 28, 50001);
        SHOP_MOMENTS_PRODUCT_UPDATE_CARD = eCHybridListItemType29;
        ECHybridListItemType eCHybridListItemType30 = new ECHybridListItemType("SHOP_MOMENTS_PRODUCT_SELL_TOP_CARD", 29, 50002);
        SHOP_MOMENTS_PRODUCT_SELL_TOP_CARD = eCHybridListItemType30;
        ECHybridListItemType eCHybridListItemType31 = new ECHybridListItemType("SHOP_MOMENTS_PRODUCT_GOOD_TOP_CARD", 30, 50003);
        SHOP_MOMENTS_PRODUCT_GOOD_TOP_CARD = eCHybridListItemType31;
        ECHybridListItemType eCHybridListItemType32 = new ECHybridListItemType("SHOP_MOMENTS_WEBCAST_APPOINTMENT_CAR", 31, 50004);
        SHOP_MOMENTS_WEBCAST_APPOINTMENT_CAR = eCHybridListItemType32;
        ECHybridListItemType eCHybridListItemType33 = new ECHybridListItemType("SHOP_MOMENTS_WEBCAST_SELL_TOP_CARD", 32, 50005);
        SHOP_MOMENTS_WEBCAST_SELL_TOP_CARD = eCHybridListItemType33;
        ECHybridListItemType eCHybridListItemType34 = new ECHybridListItemType("SHOP_MOMENTS_WEBCAST_GOOD_TOP_CARD", 33, 50006);
        SHOP_MOMENTS_WEBCAST_GOOD_TOP_CARD = eCHybridListItemType34;
        ECHybridListItemType eCHybridListItemType35 = new ECHybridListItemType("SHOP_PRODUCTS_TREND", 34, 50210);
        SHOP_PRODUCTS_TREND = eCHybridListItemType35;
        ECHybridListItemType eCHybridListItemType36 = new ECHybridListItemType("SHOP_LYNX_CARD_LIST_NEWCOMER_BANNER_ITEM", 35, 51012);
        SHOP_LYNX_CARD_LIST_NEWCOMER_BANNER_ITEM = eCHybridListItemType36;
        ECHybridListItemType eCHybridListItemType37 = new ECHybridListItemType("SHOP_LYNX_CARD_HEADER_CARD_V2", 36, 51012);
        SHOP_LYNX_CARD_HEADER_CARD_V2 = eCHybridListItemType37;
        ECHybridListItemType eCHybridListItemType38 = new ECHybridListItemType("UNKNOWN_1_CARD", 37, 51001);
        UNKNOWN_1_CARD = eCHybridListItemType38;
        ECHybridListItemType eCHybridListItemType39 = new ECHybridListItemType("UNKNOWN_2_CARD", 38, 51008);
        UNKNOWN_2_CARD = eCHybridListItemType39;
        ECHybridListItemType eCHybridListItemType40 = new ECHybridListItemType("UNKNOWN_3_CARD", 39, 51009);
        UNKNOWN_3_CARD = eCHybridListItemType40;
        ECHybridListItemType eCHybridListItemType41 = new ECHybridListItemType("UNKNOWN_4_CARD", 40, 51199);
        UNKNOWN_4_CARD = eCHybridListItemType41;
        ECHybridListItemType eCHybridListItemType42 = new ECHybridListItemType("SHOP_VIEW_HOLDER_NATIVE_VIDEO_CARD", 41, 1001);
        SHOP_VIEW_HOLDER_NATIVE_VIDEO_CARD = eCHybridListItemType42;
        ECHybridListItemType eCHybridListItemType43 = new ECHybridListItemType("SHOP_VIEW_HOLDER_NATIVE_LIVE_CARD", 42, 1002);
        SHOP_VIEW_HOLDER_NATIVE_LIVE_CARD = eCHybridListItemType43;
        ECHybridListItemType eCHybridListItemType44 = new ECHybridListItemType("MALL_LYNX_VIDEO_CARD", 43, 51044);
        MALL_LYNX_VIDEO_CARD = eCHybridListItemType44;
        ECHybridListItemType eCHybridListItemType45 = new ECHybridListItemType("HYBRID_TYPE_FAV_LOADING_CARD", 44, 1007);
        HYBRID_TYPE_FAV_LOADING_CARD = eCHybridListItemType45;
        ECHybridListItemType eCHybridListItemType46 = new ECHybridListItemType("NATIVE_VIEW_HOLDER_MAX", 45, 50000);
        NATIVE_VIEW_HOLDER_MAX = eCHybridListItemType46;
        ECHybridListItemType eCHybridListItemType47 = new ECHybridListItemType("NATIVE_FLEXIBLE_PRODUCT_CARD", 46, 1011);
        NATIVE_FLEXIBLE_PRODUCT_CARD = eCHybridListItemType47;
        ECHybridListItemType eCHybridListItemType48 = new ECHybridListItemType("LYNX_CHIP_AREA_CARD", 47, 51013);
        LYNX_CHIP_AREA_CARD = eCHybridListItemType48;
        ECHybridListItemType eCHybridListItemType49 = new ECHybridListItemType("LYNX_VIEW_HOLDER_MAX", 48, 100000);
        LYNX_VIEW_HOLDER_MAX = eCHybridListItemType49;
        ECHybridListItemType eCHybridListItemType50 = new ECHybridListItemType("NATIVE_LIVE_BIG_CARD", 49, 1008);
        NATIVE_LIVE_BIG_CARD = eCHybridListItemType50;
        ECHybridListItemType eCHybridListItemType51 = new ECHybridListItemType("NATIVE_VIDEO_BIG_CARD", 50, 1009);
        NATIVE_VIDEO_BIG_CARD = eCHybridListItemType51;
        ECHybridListItemType eCHybridListItemType52 = new ECHybridListItemType("NATIVE_HEADER_CHIP_AREA_CARD", 51, 1010);
        NATIVE_HEADER_CHIP_AREA_CARD = eCHybridListItemType52;
        ECHybridListItemType eCHybridListItemType53 = new ECHybridListItemType("LOGIN_GUIDE_CARD", 52, -2001);
        LOGIN_GUIDE_CARD = eCHybridListItemType53;
        ECHybridListItemType eCHybridListItemType54 = new ECHybridListItemType("HYBRID_LIST_TITLE", 53, -1001);
        HYBRID_LIST_TITLE = eCHybridListItemType54;
        ECHybridListItemType eCHybridListItemType55 = new ECHybridListItemType("HYBRID_LIST_LOAD_MORE_VIEW_HOLDER", 54, -1000);
        HYBRID_LIST_LOAD_MORE_VIEW_HOLDER = eCHybridListItemType55;
        ECHybridListItemType[] eCHybridListItemTypeArr = {eCHybridListItemType, eCHybridListItemType2, eCHybridListItemType3, eCHybridListItemType4, eCHybridListItemType5, eCHybridListItemType6, eCHybridListItemType7, eCHybridListItemType8, eCHybridListItemType9, eCHybridListItemType10, eCHybridListItemType11, eCHybridListItemType12, eCHybridListItemType13, eCHybridListItemType14, eCHybridListItemType15, eCHybridListItemType16, eCHybridListItemType17, eCHybridListItemType18, eCHybridListItemType19, eCHybridListItemType20, eCHybridListItemType21, eCHybridListItemType22, eCHybridListItemType23, eCHybridListItemType24, eCHybridListItemType25, eCHybridListItemType26, eCHybridListItemType27, eCHybridListItemType28, eCHybridListItemType29, eCHybridListItemType30, eCHybridListItemType31, eCHybridListItemType32, eCHybridListItemType33, eCHybridListItemType34, eCHybridListItemType35, eCHybridListItemType36, eCHybridListItemType37, eCHybridListItemType38, eCHybridListItemType39, eCHybridListItemType40, eCHybridListItemType41, eCHybridListItemType42, eCHybridListItemType43, eCHybridListItemType44, eCHybridListItemType45, eCHybridListItemType46, eCHybridListItemType47, eCHybridListItemType48, eCHybridListItemType49, eCHybridListItemType50, eCHybridListItemType51, eCHybridListItemType52, eCHybridListItemType53, eCHybridListItemType54, eCHybridListItemType55};
        $VALUES = eCHybridListItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCHybridListItemTypeArr);
        Companion = new Companion();
    }

    public static ECHybridListItemType valueOf(String str) {
        return (ECHybridListItemType) Enum.valueOf(ECHybridListItemType.class, str);
    }

    public static final class Companion {
        public final boolean isLynxCard(int i) {
            int type = ECHybridListItemType.NATIVE_VIEW_HOLDER_MAX.getType() + 1;
            if (i <= ECHybridListItemType.LYNX_VIEW_HOLDER_MAX.getType() && type <= i) {
                return true;
            }
            return false;
        }
    }

    public ECHybridListItemType(String str, int i) {
        this(str, i, -1);
    }

    public ECHybridListItemType(String str, int i, int i2) {
        this.type = i2;
    }
}
