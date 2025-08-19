package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Product3DEntryStruct implements Serializable {

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("nav_link")
    public final String navLink;

    @SerializedName("text")
    public final String text;

    public final Product3DEntryStruct copy(String str, String str2, ECUrlModel eCUrlModel) {
        return new Product3DEntryStruct(str, str2, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Product3DEntryStruct)) {
            return false;
        }
        Product3DEntryStruct product3DEntryStruct = (Product3DEntryStruct) obj;
        return Intrinsics.areEqual(this.navLink, product3DEntryStruct.navLink) && Intrinsics.areEqual(this.text, product3DEntryStruct.text) && Intrinsics.areEqual(this.icon, product3DEntryStruct.icon);
    }

    public int hashCode() {
        String str = this.navLink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.icon;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Product3DEntryStruct(navLink=");
        sb.append(this.navLink);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getNavLink() {
        return this.navLink;
    }

    public final String getText() {
        return this.text;
    }

    public Product3DEntryStruct() {
        this(null, null, null);
    }

    public Product3DEntryStruct(String str, String str2, ECUrlModel eCUrlModel) {
        this.navLink = str;
        this.text = str2;
        this.icon = eCUrlModel;
    }
}
