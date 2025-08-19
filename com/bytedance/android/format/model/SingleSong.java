package com.bytedance.android.format.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SingleSong implements Serializable {

    @SerializedName("author")
    public final String author;

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("song_id")
    public final Long songId;

    @SerializedName("song_url")
    public final String songUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final SingleSong copy(Long l, String str, String str2, Integer num, String str3, String str4) {
        return new SingleSong(l, str, str2, num, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleSong)) {
            return false;
        }
        SingleSong singleSong = (SingleSong) obj;
        return Intrinsics.areEqual(this.songId, singleSong.songId) && Intrinsics.areEqual(this.title, singleSong.title) && Intrinsics.areEqual(this.author, singleSong.author) && Intrinsics.areEqual(this.duration, singleSong.duration) && Intrinsics.areEqual(this.coverUrl, singleSong.coverUrl) && Intrinsics.areEqual(this.songUrl, singleSong.songUrl);
    }

    public int hashCode() {
        Long l = this.songId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.author;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.duration;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.songUrl;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleSong(songId=");
        sb.append(this.songId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", songUrl=");
        sb.append(this.songUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Long getSongId() {
        return this.songId;
    }

    public final String getSongUrl() {
        return this.songUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public SingleSong() {
        this(null, null, null, null, null, null);
    }

    public SingleSong(Long l, String str, String str2, Integer num, String str3, String str4) {
        this.songId = l;
        this.title = str;
        this.author = str2;
        this.duration = num;
        this.coverUrl = str3;
        this.songUrl = str4;
    }
}
