package com.bytedance.android.ec.window.base.common.datachannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECWindowProductForm {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECWindowProductForm[] $VALUES;
    public static final ECWindowProductForm DOUBLE_PRODUCT;
    public static final ECWindowProductForm FLOW;
    public static final ECWindowProductForm SINGLE_PRODUCT;
    public final String des;

    public static EnumEntries<ECWindowProductForm> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static ECWindowProductForm[] values() {
        return (ECWindowProductForm[]) $VALUES.clone();
    }

    static {
        ECWindowProductForm eCWindowProductForm = new ECWindowProductForm("SINGLE_PRODUCT", 0, "single_product");
        SINGLE_PRODUCT = eCWindowProductForm;
        ECWindowProductForm eCWindowProductForm2 = new ECWindowProductForm("DOUBLE_PRODUCT", 1, "double_product");
        DOUBLE_PRODUCT = eCWindowProductForm2;
        ECWindowProductForm eCWindowProductForm3 = new ECWindowProductForm("FLOW", 2, "flow");
        FLOW = eCWindowProductForm3;
        ECWindowProductForm[] eCWindowProductFormArr = {eCWindowProductForm, eCWindowProductForm2, eCWindowProductForm3};
        $VALUES = eCWindowProductFormArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCWindowProductFormArr);
    }

    public static ECWindowProductForm valueOf(String str) {
        return (ECWindowProductForm) Enum.valueOf(ECWindowProductForm.class, str);
    }

    public ECWindowProductForm(String str, int i, String str2) {
        this.des = str2;
    }
}
