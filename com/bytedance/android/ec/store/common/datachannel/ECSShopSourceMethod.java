package com.bytedance.android.ec.store.common.datachannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECSShopSourceMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECSShopSourceMethod[] $VALUES;
    public static final ECSShopSourceMethod COMMENT_CART_TAG;
    public static final ECSShopSourceMethod LIVE_TOP;
    public static final ECSShopSourceMethod MOMENTS;
    public static final ECSShopSourceMethod PRODUCT_CARD;
    public static final ECSShopSourceMethod STORE_SHOP_HEAD_INFO;
    public static final ECSShopSourceMethod STORE_VIDEO_CARD;
    public final String des;

    public static EnumEntries<ECSShopSourceMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static ECSShopSourceMethod[] values() {
        return (ECSShopSourceMethod[]) $VALUES.clone();
    }

    static {
        ECSShopSourceMethod eCSShopSourceMethod = new ECSShopSourceMethod("PRODUCT_CARD", 0, "product_card");
        PRODUCT_CARD = eCSShopSourceMethod;
        ECSShopSourceMethod eCSShopSourceMethod2 = new ECSShopSourceMethod("COMMENT_CART_TAG", 1, "comment_cart_tag");
        COMMENT_CART_TAG = eCSShopSourceMethod2;
        ECSShopSourceMethod eCSShopSourceMethod3 = new ECSShopSourceMethod("STORE_VIDEO_CARD", 2, "store_video_card");
        STORE_VIDEO_CARD = eCSShopSourceMethod3;
        ECSShopSourceMethod eCSShopSourceMethod4 = new ECSShopSourceMethod("LIVE_TOP", 3, "live_top");
        LIVE_TOP = eCSShopSourceMethod4;
        ECSShopSourceMethod eCSShopSourceMethod5 = new ECSShopSourceMethod("MOMENTS", 4, "moments");
        MOMENTS = eCSShopSourceMethod5;
        ECSShopSourceMethod eCSShopSourceMethod6 = new ECSShopSourceMethod("STORE_SHOP_HEAD_INFO", 5, "store_shop_head_info");
        STORE_SHOP_HEAD_INFO = eCSShopSourceMethod6;
        ECSShopSourceMethod[] eCSShopSourceMethodArr = {eCSShopSourceMethod, eCSShopSourceMethod2, eCSShopSourceMethod3, eCSShopSourceMethod4, eCSShopSourceMethod5, eCSShopSourceMethod6};
        $VALUES = eCSShopSourceMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCSShopSourceMethodArr);
    }

    public static ECSShopSourceMethod valueOf(String str) {
        return (ECSShopSourceMethod) Enum.valueOf(ECSShopSourceMethod.class, str);
    }

    public ECSShopSourceMethod(String str, int i, String str2) {
        this.des = str2;
    }
}
