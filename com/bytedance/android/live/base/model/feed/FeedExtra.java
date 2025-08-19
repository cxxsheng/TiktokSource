package com.bytedance.android.live.base.model.feed;

import X.C0AH2;
import X.C263770AFg;
import X.C264270AHe;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoField;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.feed.FeedExtra")
/* loaded from: classes49.dex */
public class FeedExtra extends Extra {

    @SerializedName("cost")
    public long a;

    @SerializedName("rank_round_banner")
    public C0AH2 b;

    @SerializedName("unread_extra")
    public String c;

    @SerializedName("search_offset")
    public int d;

    @SerializedName("log_pb")
    @IgnoreProtoDecode
    public JsonObject e;

    @ProtoField("log_pb")
    public transient C263770AFg f;

    @SerializedName("max_time")
    public long g;

    @SerializedName("min_time")
    public long h;

    @SerializedName("req_id")
    @IgnoreProtoDecode
    public String i;

    @SerializedName("banner")
    public C264270AHe j;

    @SerializedName("total")
    public int k;

    @SerializedName("style")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("offset")
    public long f5560m;

    @SerializedName("offset_type")
    public int n;

    @IgnoreProtoFieldCheck
    @SerializedName("forbid_interpose")
    @IgnoreProtoDecode
    public boolean o;

    @SerializedName("aggregate_column_name")
    public String p;

    @SerializedName("direct_sort")
    public boolean q;

    @SerializedName("sati_param_for_pitaya")
    public String r;

    @SerializedName("watch_layer")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("is_backup")
    public int f5561t;

    @SerializedName("follow_session_id")
    public long u;

    @SerializedName("user_extra_info")
    public String userExtraInfo;

    @SerializedName("need_impression_gids")
    public String v;

    @IgnoreProtoFieldCheck
    @SerializedName("personal_strategy")
    public String w;

    public final JsonObject LIZ() {
        if (this.f != null) {
            JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonHelper.get(), this.f).getAsJsonObject();
            this.e = asJsonObject;
            this.f = null;
            return asJsonObject;
        }
        return this.e;
    }
}
