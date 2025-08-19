package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECDialogAction {

    @SerializedName("action_type")
    public final int LIZ;

    @SerializedName("biz_action")
    public final ECBizActionData LIZIZ;

    @SerializedName("jump_action")
    public final ECJumpAction LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDialogAction)) {
            return false;
        }
        ECDialogAction eCDialogAction = (ECDialogAction) obj;
        return this.LIZ == eCDialogAction.LIZ && Intrinsics.areEqual(this.LIZIZ, eCDialogAction.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCDialogAction.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ECBizActionData eCBizActionData = this.LIZIZ;
        int iHashCode = (i + (eCBizActionData == null ? 0 : eCBizActionData.hashCode())) * 31;
        ECJumpAction eCJumpAction = this.LIZJ;
        return iHashCode + (eCJumpAction != null ? eCJumpAction.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECDialogAction(actionType=");
        sb.append(this.LIZ);
        sb.append(", bizAction=");
        sb.append(this.LIZIZ);
        sb.append(", jumpAction=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.LIZ;
    }

    public final ECBizActionData getBizAction() {
        return this.LIZIZ;
    }

    public final ECJumpAction getJumpAction() {
        return this.LIZJ;
    }

    public ECDialogAction() {
        this(0, null, null);
    }

    public ECDialogAction(int i, ECBizActionData eCBizActionData, ECJumpAction eCJumpAction) {
        this.LIZ = i;
        this.LIZIZ = eCBizActionData;
        this.LIZJ = eCJumpAction;
    }
}
