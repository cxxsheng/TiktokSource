package com.bytedance.android.live.broadcast.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CreateBlockDetail {

    @SerializedName("block_type")
    public int blockType;

    @SerializedName("dialog_info")
    public String dialogInfo = "";

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("schema_info")
    public SchemaInfo schemaInfo;

    public final int getBlockType() {
        return this.blockType;
    }

    public final String getDialogInfo() {
        return this.dialogInfo;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final SchemaInfo getSchemaInfo() {
        return this.schemaInfo;
    }

    public final void setBlockType(int i) {
        this.blockType = i;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setSchemaInfo(SchemaInfo schemaInfo) {
        this.schemaInfo = schemaInfo;
    }

    public final void setDialogInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dialogInfo = str;
    }
}
