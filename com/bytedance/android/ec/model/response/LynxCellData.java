package com.bytedance.android.ec.model.response;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxCellData implements Serializable {

    @SerializedName("config")
    public final LynxCellDataConfig config;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("extra_data")
    public Map<String, String> extraData;

    @SerializedName("type")
    public final int type;

    public final LynxCellData copy(int i, LynxCellDataConfig lynxCellDataConfig, String str, Map<String, String> map) {
        return new LynxCellData(i, lynxCellDataConfig, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxCellData)) {
            return false;
        }
        LynxCellData lynxCellData = (LynxCellData) obj;
        return this.type == lynxCellData.type && Intrinsics.areEqual(this.config, lynxCellData.config) && Intrinsics.areEqual(this.content, lynxCellData.content) && Intrinsics.areEqual(this.extraData, lynxCellData.extraData);
    }

    public int hashCode() {
        int i = this.type * 31;
        LynxCellDataConfig lynxCellDataConfig = this.config;
        int iHashCode = (i + (lynxCellDataConfig == null ? 0 : lynxCellDataConfig.hashCode())) * 31;
        String str = this.content;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.extraData;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCellData(type=");
        sb.append(this.type);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", extraData=");
        sb.append(this.extraData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LynxCellDataConfig getConfig() {
        return this.config;
    }

    public final String getContent() {
        return this.content;
    }

    public final Map<String, String> getExtraData() {
        return this.extraData;
    }

    public final int getType() {
        return this.type;
    }

    public LynxCellData() {
        this(LynxCellDataType.TYPE_INVALID.getType(), null, null, null);
    }

    public final boolean isAiSummary() {
        if (this.type == LynxCellDataType.TYPE_AI.getType()) {
            return true;
        }
        return false;
    }

    public final boolean isNewNps() {
        if (this.type == LynxCellDataType.TYPE_NPS.getType()) {
            return true;
        }
        return false;
    }

    public final boolean dataValid() {
        LynxCellDataConfig lynxCellDataConfig;
        String str;
        if (this.type == LynxCellDataType.TYPE_INVALID.getType() || (lynxCellDataConfig = this.config) == null || !lynxCellDataConfig.dataValid() || (str = this.content) == null || !AnchorV3ParamKt.isNotNullOrEmpty(str)) {
            return false;
        }
        return true;
    }

    public final void setExtraData(Map<String, String> map) {
        this.extraData = map;
    }

    public LynxCellData(int i, LynxCellDataConfig lynxCellDataConfig, String str, Map<String, String> map) {
        this.type = i;
        this.config = lynxCellDataConfig;
        this.content = str;
        this.extraData = map;
    }
}
