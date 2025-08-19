package com.bytedance.android.ec.model.sku;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class SkuRestoreState implements Serializable {
    public SkuStateAddCartGuideInfo addCartGuide;
    public int backType;
    public Boolean canAddCart;
    public String checkNames;
    public String lastBehavior;
    public int lowerLimit = 1;
    public long productCount;
    public String selectAvatar;
    public String[] selectSkuKeys;
    public String selectedSkuId;
    public int specGroupCount;

    public final SkuStateAddCartGuideInfo getAddCartGuide() {
        return this.addCartGuide;
    }

    public final int getBackType() {
        return this.backType;
    }

    public final Boolean getCanAddCart() {
        return this.canAddCart;
    }

    public final String getCheckNames() {
        return this.checkNames;
    }

    public final String getLastBehavior() {
        return this.lastBehavior;
    }

    public final int getLowerLimit() {
        return this.lowerLimit;
    }

    public final long getProductCount() {
        return this.productCount;
    }

    public final String getSelectAvatar() {
        return this.selectAvatar;
    }

    public final String[] getSelectSkuKeys() {
        return this.selectSkuKeys;
    }

    public final String getSelectedSkuId() {
        return this.selectedSkuId;
    }

    public final boolean allSelected() {
        for (String str : this.selectSkuKeys) {
            if (!AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean hasSelectedSku() {
        for (String str : this.selectSkuKeys) {
            if (str != null && str.length() > 0) {
                return true;
            }
        }
        return false;
    }

    public final SkuRestoreState deepCopy() {
        SkuRestoreState skuRestoreState = new SkuRestoreState(this.selectSkuKeys.length);
        String[] strArr = this.selectSkuKeys;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        skuRestoreState.setSelectSkuKeys((String[]) objArrCopyOf);
        skuRestoreState.productCount = this.productCount;
        skuRestoreState.selectedSkuId = this.selectedSkuId;
        return skuRestoreState;
    }

    public final String joinedKey() {
        if (allSelected()) {
            String[] strArr = this.selectSkuKeys;
            if (strArr.length != 0) {
                if (strArr.length == 1) {
                    String str = strArr[0];
                    if (str != null) {
                        return str;
                    }
                } else {
                    return ArraysKt___ArraysKt.joinToString$default(strArr, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
            }
        }
        return "";
    }

    public final void setAddCartGuide(SkuStateAddCartGuideInfo skuStateAddCartGuideInfo) {
        this.addCartGuide = skuStateAddCartGuideInfo;
    }

    public final void setBackType(int i) {
        this.backType = i;
    }

    public final void setCanAddCart(Boolean bool) {
        this.canAddCart = bool;
    }

    public final void setCheckNames(String str) {
        this.checkNames = str;
    }

    public final void setLastBehavior(String str) {
        this.lastBehavior = str;
    }

    public final void setLowerLimit(int i) {
        this.lowerLimit = i;
    }

    public final void setProductCount(long j) {
        this.productCount = j;
    }

    public final void setSelectAvatar(String str) {
        this.selectAvatar = str;
    }

    public final void setSelectedSkuId(String str) {
        this.selectedSkuId = str;
    }

    public SkuRestoreState(int i) {
        this.specGroupCount = i;
        this.selectSkuKeys = new String[i];
    }

    public final void setElementToNull(int i) {
        String[] strArr = this.selectSkuKeys;
        if (strArr.length > i) {
            strArr[i] = null;
            this.selectedSkuId = null;
        }
    }

    public final void setSelectSkuKeys(String[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.selectSkuKeys = value;
        this.specGroupCount = value.length;
    }

    public final void saveAddCartGuideInfo(Integer num, String str) {
        if (num != null) {
            num.intValue();
            if (str == null) {
                return;
            }
            this.addCartGuide = new SkuStateAddCartGuideInfo(num.intValue(), str, null);
        }
    }

    public final void saveSelectedSpec(String[] strArr, Long l, String str, String str2, String str3, Boolean bool, int i) {
        if (strArr != null) {
            setSelectSkuKeys(strArr);
        }
        if (l != null) {
            this.productCount = l.longValue();
        }
        this.selectedSkuId = str;
        if (str3 != null) {
            this.selectAvatar = str3;
        }
        if (str2 != null && !StringsKt__StringsJVMKt.startsWith$default(str2, "请选择", false, 2, null)) {
            this.checkNames = str2;
        }
        this.canAddCart = bool;
        this.lowerLimit = i;
    }
}
