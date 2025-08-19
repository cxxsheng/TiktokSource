package com.bytedance.android.gamecp.business.orderdownload.multicdn;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GDownloadMultiCDNHostConfig {

    @SerializedName("main_host")
    public String mainHost;

    @SerializedName("cdn_list")
    public List<String> supCDNList;

    public final GDownloadMultiCDNHostConfig copy(String str, List<String> list) {
        return new GDownloadMultiCDNHostConfig(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GDownloadMultiCDNHostConfig)) {
            return false;
        }
        GDownloadMultiCDNHostConfig gDownloadMultiCDNHostConfig = (GDownloadMultiCDNHostConfig) obj;
        return Intrinsics.areEqual(this.mainHost, gDownloadMultiCDNHostConfig.mainHost) && Intrinsics.areEqual(this.supCDNList, gDownloadMultiCDNHostConfig.supCDNList);
    }

    public int hashCode() {
        String str = this.mainHost;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.supCDNList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GDownloadMultiCDNHostConfig(mainHost=");
        sb.append(this.mainHost);
        sb.append(", supCDNList=");
        sb.append(this.supCDNList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMainHost() {
        return this.mainHost;
    }

    public final List<String> getSupCDNList() {
        return this.supCDNList;
    }

    public GDownloadMultiCDNHostConfig() {
        this("", new ArrayList());
    }

    public final void setMainHost(String str) {
        this.mainHost = str;
    }

    public final void setSupCDNList(List<String> list) {
        this.supCDNList = list;
    }

    public GDownloadMultiCDNHostConfig(String str, List<String> list) {
        this.mainHost = str;
        this.supCDNList = list;
    }
}
