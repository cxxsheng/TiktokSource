package com.bytedance.android.ec.model.response;

import X.C2346771Gmu;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class CancelAction implements Serializable {
    public static final C2346771Gmu Companion = new Object() { // from class: X.1Gmu
    };

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("cancel_scope")
    public TimeLimitScope cancelScope;

    @SerializedName("is_single_room")
    public boolean isSingleRoom;

    public final int getActionType() {
        return this.actionType;
    }

    public final TimeLimitScope getCancelScope() {
        return this.cancelScope;
    }

    public final boolean isSingleRoom() {
        return this.isSingleRoom;
    }

    public final void setActionType(int i) {
        this.actionType = i;
    }

    public final void setCancelScope(TimeLimitScope timeLimitScope) {
        this.cancelScope = timeLimitScope;
    }

    public final void setSingleRoom(boolean z) {
        this.isSingleRoom = z;
    }
}
