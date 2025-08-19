package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes52.dex */
public final class PrepareApplyUser {

    @SerializedName("user")
    public IBaseUser LIZ;

    @SerializedName("apply_time")
    public long LIZIZ;

    @SerializedName("offset")
    public int LIZJ;

    @SerializedName("tags")
    public List<? extends IListTag> LIZLLL;

    @SerializedName("event_info")
    public IListUserEventInfo LJ;
    public boolean LJFF;
    public long LJI;
    public transient boolean LJII;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final IBaseUser getBaseUser() {
        return this.LIZ;
    }

    public final IListUserEventInfo getEventInfo() {
        return this.LJ;
    }

    public final boolean getMHasExposed() {
        return this.LJII;
    }

    public final List<IListTag> getTags() {
        return this.LIZLLL;
    }

    public final IBaseUser getUser() {
        return this.LIZ;
    }

    public final void LIZJ(int i) {
        this.LIZJ = i;
    }

    public final void setMHasExposed(boolean z) {
        this.LJII = z;
    }
}
