package com.bytedance.android.ec.window.base.status;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class StructType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StructType[] $VALUES;
    public static final StructType PRODUCT_DOUBLE_LOADING;
    public static final StructType PRODUCT_LOADING;
    public static final StructType PRODUCT_SIGNLE_LOADING;
    public static final StructType SORT_BAR_LOADING;
    public static final StructType STORE_INFO_LOADING;
    public static final StructType TOP_BAR_LOADING;
    public final int drawableRes;

    public static EnumEntries<StructType> getEntries() {
        return $ENTRIES;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public static StructType[] values() {
        return (StructType[]) $VALUES.clone();
    }

    static {
        StructType structType = new StructType("TOP_BAR_LOADING", 0, R.drawable.__res_0x7f081b79);
        TOP_BAR_LOADING = structType;
        StructType structType2 = new StructType("STORE_INFO_LOADING", 1, R.drawable.__res_0x7f081b5c);
        STORE_INFO_LOADING = structType2;
        StructType structType3 = new StructType("SORT_BAR_LOADING", 2, R.drawable.__res_0x7f081b76);
        SORT_BAR_LOADING = structType3;
        StructType structType4 = new StructType("PRODUCT_LOADING", 3, R.drawable.__res_0x7f081b6a);
        PRODUCT_LOADING = structType4;
        StructType structType5 = new StructType("PRODUCT_DOUBLE_LOADING", 4, R.drawable.__res_0x7f081b6b);
        PRODUCT_DOUBLE_LOADING = structType5;
        StructType structType6 = new StructType("PRODUCT_SIGNLE_LOADING", 5, R.drawable.__res_0x7f081b6c);
        PRODUCT_SIGNLE_LOADING = structType6;
        StructType[] structTypeArr = {structType, structType2, structType3, structType4, structType5, structType6};
        $VALUES = structTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(structTypeArr);
    }

    public static StructType valueOf(String str) {
        return (StructType) Enum.valueOf(StructType.class, str);
    }

    public StructType(String str, int i, int i2) {
        this.drawableRes = i2;
    }
}
