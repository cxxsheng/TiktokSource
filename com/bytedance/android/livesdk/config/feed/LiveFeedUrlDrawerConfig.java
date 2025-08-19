package com.bytedance.android.livesdk.config.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveFeedUrlDrawerConfig {

    @SerializedName("drawer_hot")
    public String drawerHot;

    @SerializedName("drawer_hot_task")
    public String drawerHotTask;

    public final LiveFeedUrlDrawerConfig copy(String str, String str2) {
        return new LiveFeedUrlDrawerConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedUrlDrawerConfig)) {
            return false;
        }
        LiveFeedUrlDrawerConfig liveFeedUrlDrawerConfig = (LiveFeedUrlDrawerConfig) obj;
        return Intrinsics.areEqual(this.drawerHot, liveFeedUrlDrawerConfig.drawerHot) && Intrinsics.areEqual(this.drawerHotTask, liveFeedUrlDrawerConfig.drawerHotTask);
    }

    public int hashCode() {
        String str = this.drawerHot;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.drawerHotTask;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedUrlDrawerConfig(drawerHot=");
        sb.append(this.drawerHot);
        sb.append(", drawerHotTask=");
        sb.append(this.drawerHotTask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDrawerHot() {
        return this.drawerHot;
    }

    public final String getDrawerHotTask() {
        return this.drawerHotTask;
    }

    public LiveFeedUrlDrawerConfig() {
        this(null, null);
    }

    public final void setDrawerHot(String str) {
        this.drawerHot = str;
    }

    public final void setDrawerHotTask(String str) {
        this.drawerHotTask = str;
    }

    public LiveFeedUrlDrawerConfig(String str, String str2) {
        this.drawerHot = str;
        this.drawerHotTask = str2;
    }
}
