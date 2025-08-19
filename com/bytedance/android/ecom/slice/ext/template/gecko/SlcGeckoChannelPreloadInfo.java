package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class SlcGeckoChannelPreloadInfo {

    @SerializedName("preload")
    public final List<SlcTemplatePreloadInfo> LIZ;

    @SerializedName("pre_render_fields_info_list")
    public final Map<String, List<Object>> LIZIZ;

    @SerializedName("enable_pre_render")
    public final boolean LIZJ;

    private Object[] getObjects() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcGeckoChannelPreloadInfo) {
            return CheckNpe.checkEqual(((SlcGeckoChannelPreloadInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcGeckoChannelPreloadInfo:%s,%s,%s", getObjects());
    }

    public final boolean getEnablePreRender() {
        return this.LIZJ;
    }

    public final Map<String, List<Object>> getPreRenderFieldsMap() {
        return this.LIZIZ;
    }

    public final List<SlcTemplatePreloadInfo> getPreloadList() {
        return this.LIZ;
    }

    public SlcGeckoChannelPreloadInfo() {
        this(null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlcGeckoChannelPreloadInfo(List<SlcTemplatePreloadInfo> list, Map<String, ? extends List<? extends Object>> map, boolean z) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = z;
    }
}
