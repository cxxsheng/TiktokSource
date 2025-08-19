package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBannerStruct implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final int type;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.type), this.icon, this.title, this.desc, this.schema};
    }

    public final SkuBannerStruct copy(int i, ECUrlModel icon, String title, String desc, String schema) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new SkuBannerStruct(i, icon, title, desc, schema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuBannerStruct) {
            return CheckNpe.checkEqual(((SkuBannerStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SkuBannerStruct:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public SkuBannerStruct(int i, ECUrlModel icon, String title, String desc, String schema) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.type = i;
        this.icon = icon;
        this.title = title;
        this.desc = desc;
        this.schema = schema;
    }
}
