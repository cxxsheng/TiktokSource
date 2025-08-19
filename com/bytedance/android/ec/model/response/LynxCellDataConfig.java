package com.bytedance.android.ec.model.response;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxCellDataConfig implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("url")
    public final String url;

    public final LynxCellDataConfig copy(int i, String str) {
        return new LynxCellDataConfig(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxCellDataConfig)) {
            return false;
        }
        LynxCellDataConfig lynxCellDataConfig = (LynxCellDataConfig) obj;
        return this.height == lynxCellDataConfig.height && Intrinsics.areEqual(this.url, lynxCellDataConfig.url);
    }

    public int hashCode() {
        int i = this.height * 31;
        String str = this.url;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCellDataConfig(height=");
        sb.append(this.height);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public LynxCellDataConfig() {
        this(0, null);
    }

    public final boolean dataValid() {
        return AnchorV3ParamKt.isNotNullOrEmpty(this.url);
    }

    public LynxCellDataConfig(int i, String str) {
        this.height = i;
        this.url = str;
    }
}
