package com.bytedance.android.livehostapi.business.depend.share;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes25.dex */
public final class LiveAnnouncementShareConfig {

    @SerializedName("anchor_id")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ;

    @SerializedName("scheduled_time_text")
    public String LJ;

    @SerializedName("avatar_url")
    public String LJFF;

    @SerializedName("nick_name")
    public String LJI;

    @SerializedName("is_fans")
    public boolean LJII;

    @SerializedName("announcement_type")
    public String LJIIIIZZ;

    @SerializedName("is_anchor")
    public boolean LJIIIZ;

    @SerializedName("source")
    public String LJIIJ;

    @SerializedName("announcement_id")
    public long LIZ = -1;

    @SerializedName("schedule_time")
    public long LIZLLL = -1;

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String getAvatarUrl() {
        return this.LJFF;
    }

    public final String LIZ() {
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String str = this.LIZIZ;
        return companion.userId(str, String.valueOf(str));
    }
}
