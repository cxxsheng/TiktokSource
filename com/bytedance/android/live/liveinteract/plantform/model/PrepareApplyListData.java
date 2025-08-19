package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public final class PrepareApplyListData {

    @SerializedName("users")
    public List<PrepareApplyUser> LIZ;

    @SerializedName("has_more")
    public boolean LIZIZ;

    @SerializedName("total_count")
    public int LIZJ;

    @SerializedName("next_cursor")
    public String LIZLLL = "";

    @SerializedName("current")
    public PrepareApplyUser LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public IText LJFF;

    @SerializedName("now")
    public long LJI;

    public final List<PrepareApplyUser> LIZ() {
        return this.LIZ;
    }

    public final PrepareApplyUser LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final IText getTitle() {
        return this.LJFF;
    }
}
