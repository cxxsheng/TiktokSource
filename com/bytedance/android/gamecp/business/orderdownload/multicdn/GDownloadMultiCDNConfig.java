package com.bytedance.android.gamecp.business.orderdownload.multicdn;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GDownloadMultiCDNConfig {

    @SerializedName("cdn_array")
    public List<GDownloadMultiCDNHostConfig> cdnHostList;

    @SerializedName("strategy")
    public final int strategy;

    public final GDownloadMultiCDNConfig copy(int i, List<GDownloadMultiCDNHostConfig> list) {
        return new GDownloadMultiCDNConfig(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GDownloadMultiCDNConfig)) {
            return false;
        }
        GDownloadMultiCDNConfig gDownloadMultiCDNConfig = (GDownloadMultiCDNConfig) obj;
        return this.strategy == gDownloadMultiCDNConfig.strategy && Intrinsics.areEqual(this.cdnHostList, gDownloadMultiCDNConfig.cdnHostList);
    }

    public int hashCode() {
        int i = this.strategy * 31;
        List<GDownloadMultiCDNHostConfig> list = this.cdnHostList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GDownloadMultiCDNConfig(strategy=");
        sb.append(this.strategy);
        sb.append(", cdnHostList=");
        sb.append(this.cdnHostList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GDownloadMultiCDNHostConfig> getCdnHostList() {
        return this.cdnHostList;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public GDownloadMultiCDNConfig() {
        this(0, new ArrayList());
    }

    public final void setCdnHostList(List<GDownloadMultiCDNHostConfig> list) {
        this.cdnHostList = list;
    }

    public GDownloadMultiCDNConfig(int i, List<GDownloadMultiCDNHostConfig> list) {
        this.strategy = i;
        this.cdnHostList = list;
    }
}
