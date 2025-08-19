package com.bytedance.android.ec.core.buynow;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowSettingConfig implements Serializable {

    @SerializedName("buynow_yata_check")
    public final boolean buynow_yata_check;

    @SerializedName("extend_fields")
    public final List<String> extendFields;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.buynow_yata_check), this.extendFields};
    }

    public final BuyNowSettingConfig copy(boolean z, List<String> extendFields) {
        Intrinsics.checkNotNullParameter(extendFields, "extendFields");
        return new BuyNowSettingConfig(z, extendFields);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BuyNowSettingConfig) {
            return CheckNpe.checkEqual(((BuyNowSettingConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BuyNowSettingConfig:%s,%s", LIZ());
    }

    public final boolean getBuynow_yata_check() {
        return this.buynow_yata_check;
    }

    public final List<String> getExtendFields() {
        return this.extendFields;
    }

    public BuyNowSettingConfig() {
        this(false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"all_products", "product_click_index", "product_click_event", "type", "is_scroll", "add_on_desc", MiPushMessage.KEY_TITLE, "products"}));
    }

    public BuyNowSettingConfig(boolean z, List<String> extendFields) {
        Intrinsics.checkNotNullParameter(extendFields, "extendFields");
        this.buynow_yata_check = z;
        this.extendFields = extendFields;
    }
}
