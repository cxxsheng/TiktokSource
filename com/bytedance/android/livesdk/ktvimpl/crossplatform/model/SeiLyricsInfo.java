package com.bytedance.android.livesdk.ktvimpl.crossplatform.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SeiLyricsInfo {

    @SerializedName("lyrics")
    public final String lyrics;

    @SerializedName("row")
    public final Integer row;

    public final SeiLyricsInfo copy(Integer num, String str) {
        return new SeiLyricsInfo(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeiLyricsInfo)) {
            return false;
        }
        SeiLyricsInfo seiLyricsInfo = (SeiLyricsInfo) obj;
        return Intrinsics.areEqual(this.row, seiLyricsInfo.row) && Intrinsics.areEqual(this.lyrics, seiLyricsInfo.lyrics);
    }

    public int hashCode() {
        Integer num = this.row;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.lyrics;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiLyricsInfo(row=");
        sb.append(this.row);
        sb.append(", lyrics=");
        sb.append(this.lyrics);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLyrics() {
        return this.lyrics;
    }

    public final Integer getRow() {
        return this.row;
    }

    public SeiLyricsInfo(Integer num, String str) {
        this.row = num;
        this.lyrics = str;
    }
}
