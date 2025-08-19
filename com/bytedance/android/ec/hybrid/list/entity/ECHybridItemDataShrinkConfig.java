package com.bytedance.android.ec.hybrid.list.entity;

import X.C589500MxV;
import X.C589510MxW;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridItemDataShrinkConfig implements Serializable {
    public static final C589510MxW Companion = new Object() { // from class: X.0MxW
    };

    @SerializedName("lookup_map")
    public Map<String, String> lookupMap;

    @SerializedName("strategy_map")
    public Map<String, C589500MxV> strategyMap;

    @SerializedName("delete_on_boot_finish")
    public boolean deleteOnBootFinish = true;

    @SerializedName("delete_on_destroy")
    public boolean deleteOnDestroy = true;

    @SerializedName("only_string")
    public boolean onlyString = true;

    @SerializedName("filed_names")
    public String[] filedNames = {"rawItemData", "itemData"};

    @SerializedName("repo_path")
    public String repoPath = "#FILE_SEPARATOR#keva#FILE_SEPARATOR#repo";

    public final boolean getDeleteOnBootFinish() {
        return this.deleteOnBootFinish;
    }

    public final boolean getDeleteOnDestroy() {
        return this.deleteOnDestroy;
    }

    public final String[] getFiledNames() {
        return this.filedNames;
    }

    public final Map<String, String> getLookupMap() {
        return this.lookupMap;
    }

    public final boolean getOnlyString() {
        return this.onlyString;
    }

    public final String getRepoPath() {
        return this.repoPath;
    }

    public final Map<String, C589500MxV> getStrategyMap() {
        return this.strategyMap;
    }

    public final void setDeleteOnBootFinish(boolean z) {
        this.deleteOnBootFinish = z;
    }

    public final void setDeleteOnDestroy(boolean z) {
        this.deleteOnDestroy = z;
    }

    public final void setLookupMap(Map<String, String> map) {
        this.lookupMap = map;
    }

    public final void setOnlyString(boolean z) {
        this.onlyString = z;
    }

    public final void setStrategyMap(Map<String, C589500MxV> map) {
        this.strategyMap = map;
    }

    public final void setFiledNames(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.filedNames = strArr;
    }

    public final void setRepoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repoPath = str;
    }

    public final C589500MxV strategyOf(String pageName) {
        String str;
        Map<String, C589500MxV> map;
        C589500MxV c589500MxV;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, String> map2 = this.lookupMap;
        if (map2 == null || (str = map2.get(pageName)) == null || str.length() == 0 || (map = this.strategyMap) == null || (c589500MxV = map.get(str)) == null || c589500MxV.LJ() < 0) {
            return null;
        }
        return c589500MxV;
    }
}
