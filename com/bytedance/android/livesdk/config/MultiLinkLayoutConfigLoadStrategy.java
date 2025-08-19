package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class MultiLinkLayoutConfigLoadStrategy {

    @SerializedName("enable_local_cache_loader")
    public boolean LIZIZ;

    @SerializedName("gecko_offline_ui_layout_disable_list")
    public List<String> LIZLLL;

    @SerializedName("gecko_offline_ui_layout_disable_list_v2")
    public List<String> LJ;

    @SerializedName("enable_gecko_res_preload")
    public boolean LIZ = true;

    @SerializedName("enable_gecko_loader")
    public boolean LIZJ = true;

    @SerializedName("switch_layout_failed_ui_layout_convert_map")
    public Map<Integer, Integer> LJFF = new HashMap();

    @SerializedName("enable_local_assets_loader")
    public boolean LJI = true;

    @SerializedName("enable_local_code_loader")
    public boolean LJII = true;

    public final Map<Integer, Integer> LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZ() {
        if (this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean isEnableGeckoPreload() {
        if (this.LIZ) {
            return true;
        }
        return false;
    }

    public final boolean localAssetsEnable() {
        if (this.LJI) {
            return true;
        }
        return false;
    }

    public final boolean localCacheEnable() {
        if (this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean localCodeEnable() {
        if (this.LJII) {
            return true;
        }
        return false;
    }

    public final List<String> LIZIZ() {
        List<String> list = this.LJ;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final boolean geckoOfflineEnable(int i) {
        boolean zContains;
        List<String> list = this.LIZLLL;
        if (list != null) {
            zContains = list.contains(String.valueOf(i));
        } else {
            zContains = false;
        }
        if (!this.LIZJ || zContains) {
            return false;
        }
        return true;
    }
}
