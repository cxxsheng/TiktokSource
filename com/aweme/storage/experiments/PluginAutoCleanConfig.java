package com.aweme.storage.experiments;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PluginAutoCleanConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_force_clean")
    public boolean enableForceClean;

    @SerializedName("clean_strategy")
    public int strategy;

    @SerializedName("expire_time")
    public int expireTime = 7;

    @SerializedName("clean_white_list")
    public ArrayList<String> cleanWhiteList = new ArrayList<>();

    @SerializedName("dep_plugin_protect")
    public boolean enableDepPluginProtect = true;

    @SerializedName("trigger_time_repo_name")
    public String triggerTimeRepoName = "plugin_trigger_time_repo";

    @SerializedName("expire_status_repo_name")
    public String expireStatusRepoName = "plugin_expire_status_repo";

    public final ArrayList<String> getCleanWhiteList() {
        return this.cleanWhiteList;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableDepPluginProtect() {
        return this.enableDepPluginProtect;
    }

    public final boolean getEnableForceClean() {
        return this.enableForceClean;
    }

    public final String getExpireStatusRepoName() {
        return this.expireStatusRepoName;
    }

    public final int getExpireTime() {
        return this.expireTime;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public final String getTriggerTimeRepoName() {
        return this.triggerTimeRepoName;
    }

    public final void setCleanWhiteList(ArrayList<String> arrayList) {
        this.cleanWhiteList = arrayList;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableDepPluginProtect(boolean z) {
        this.enableDepPluginProtect = z;
    }

    public final void setEnableForceClean(boolean z) {
        this.enableForceClean = z;
    }

    public final void setExpireTime(int i) {
        this.expireTime = i;
    }

    public final void setStrategy(int i) {
        this.strategy = i;
    }

    public final void setExpireStatusRepoName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expireStatusRepoName = str;
    }

    public final void setTriggerTimeRepoName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.triggerTimeRepoName = str;
    }
}
