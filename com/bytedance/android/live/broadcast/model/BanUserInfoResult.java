package com.bytedance.android.live.broadcast.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class BanUserInfoResult {

    @SerializedName("latest_ban_record")
    public LatestBanRecord LIZ;

    public static class LatestBanRecord {

        @SerializedName("ban_time")
        public long LIZ;

        @SerializedName("ban_duration")
        public int LIZIZ;

        @SerializedName("ban_count")
        public int LIZJ;

        @SerializedName("is_banned_forever")
        public boolean LIZLLL;

        @SerializedName("log_id")
        public long LJ;

        @SerializedName("ban_reason")
        public String LJFF;

        public int getBanDuration() {
            return this.LIZIZ;
        }

        public long getBanTime() {
            return this.LIZ;
        }

        public long getLogId() {
            return this.LJ;
        }

        public boolean isBannedForever() {
            return this.LIZLLL;
        }
    }

    public LatestBanRecord getLatestBanRecord() {
        return this.LIZ;
    }
}
