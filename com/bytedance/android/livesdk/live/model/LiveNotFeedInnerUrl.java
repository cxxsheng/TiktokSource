package com.bytedance.android.livesdk.live.model;

import X.C278080AoN;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveNotFeedInnerUrl {
    public static final C278080AoN Companion = new C278080AoN();

    @SerializedName("key")
    public final String key;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    public final LiveNotFeedInnerUrl copy(String str, String str2) {
        return new LiveNotFeedInnerUrl(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveNotFeedInnerUrl)) {
            return false;
        }
        LiveNotFeedInnerUrl liveNotFeedInnerUrl = (LiveNotFeedInnerUrl) obj;
        return Intrinsics.areEqual(this.key, liveNotFeedInnerUrl.key) && Intrinsics.areEqual(this.path, liveNotFeedInnerUrl.path);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.path;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveNotFeedInnerUrl(key=");
        sb.append(this.key);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean isValid() {
        return ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(this.path);
    }

    public LiveNotFeedInnerUrl(String str, String str2) {
        this.key = str;
        this.path = str2;
    }
}
