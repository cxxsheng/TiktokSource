package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NVideoPlayer {

    @SerializedName("backup_url")
    public final String backupUrl;

    @SerializedName("key")
    public final String key;

    @SerializedName("main_url")
    public final String mainUrl;

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public NVideoPlayer(String mainUrl, String backupUrl, String key) {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(backupUrl, "backupUrl");
        Intrinsics.checkNotNullParameter(key, "key");
        this.mainUrl = mainUrl;
        this.backupUrl = backupUrl;
        this.key = key;
    }
}
