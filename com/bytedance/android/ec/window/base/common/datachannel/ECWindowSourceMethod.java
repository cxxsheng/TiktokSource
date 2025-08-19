package com.bytedance.android.ec.window.base.common.datachannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECWindowSourceMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECWindowSourceMethod[] $VALUES;
    public static final ECWindowSourceMethod COMMENT_CART_TAG;
    public static final ECWindowSourceMethod LIVE_TOP;
    public static final ECWindowSourceMethod MOMENTS;
    public static final ECWindowSourceMethod PRODUCT_CARD;
    public static final ECWindowSourceMethod STORE_SHOP_HEAD_INFO;
    public static final ECWindowSourceMethod STORE_VIDEO_CARD;
    public final String des;

    public static EnumEntries<ECWindowSourceMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static ECWindowSourceMethod[] values() {
        return (ECWindowSourceMethod[]) $VALUES.clone();
    }

    static {
        ECWindowSourceMethod eCWindowSourceMethod = new ECWindowSourceMethod("PRODUCT_CARD", 0, "product_card");
        PRODUCT_CARD = eCWindowSourceMethod;
        ECWindowSourceMethod eCWindowSourceMethod2 = new ECWindowSourceMethod("COMMENT_CART_TAG", 1, "comment_cart_tag");
        COMMENT_CART_TAG = eCWindowSourceMethod2;
        ECWindowSourceMethod eCWindowSourceMethod3 = new ECWindowSourceMethod("STORE_VIDEO_CARD", 2, "store_video_card");
        STORE_VIDEO_CARD = eCWindowSourceMethod3;
        ECWindowSourceMethod eCWindowSourceMethod4 = new ECWindowSourceMethod("LIVE_TOP", 3, "live_top");
        LIVE_TOP = eCWindowSourceMethod4;
        ECWindowSourceMethod eCWindowSourceMethod5 = new ECWindowSourceMethod("MOMENTS", 4, "moments");
        MOMENTS = eCWindowSourceMethod5;
        ECWindowSourceMethod eCWindowSourceMethod6 = new ECWindowSourceMethod("STORE_SHOP_HEAD_INFO", 5, "store_shop_head_info");
        STORE_SHOP_HEAD_INFO = eCWindowSourceMethod6;
        ECWindowSourceMethod[] eCWindowSourceMethodArr = {eCWindowSourceMethod, eCWindowSourceMethod2, eCWindowSourceMethod3, eCWindowSourceMethod4, eCWindowSourceMethod5, eCWindowSourceMethod6};
        $VALUES = eCWindowSourceMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCWindowSourceMethodArr);
    }

    public static ECWindowSourceMethod valueOf(String str) {
        return (ECWindowSourceMethod) Enum.valueOf(ECWindowSourceMethod.class, str);
    }

    public ECWindowSourceMethod(String str, int i, String str2) {
        this.des = str2;
    }
}
