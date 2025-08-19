package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCheckAction {

    @SerializedName("action_type")
    public final int LIZ;

    @SerializedName("dialog")
    public final ECDialogData LIZIZ;

    @SerializedName("biz_action")
    public final ECBizActionData LIZJ;

    @SerializedName("jump_action")
    public final ECJumpAction LIZLLL;

    @SerializedName("sku_action")
    public final ECSkuAction LJ;

    @SerializedName("order_action")
    public final ECOrderAction LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCheckAction)) {
            return false;
        }
        ECCheckAction eCCheckAction = (ECCheckAction) obj;
        return this.LIZ == eCCheckAction.LIZ && Intrinsics.areEqual(this.LIZIZ, eCCheckAction.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCCheckAction.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCCheckAction.LIZLLL) && Intrinsics.areEqual(this.LJ, eCCheckAction.LJ) && Intrinsics.areEqual(this.LJFF, eCCheckAction.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ECDialogData eCDialogData = this.LIZIZ;
        int iHashCode = (i + (eCDialogData == null ? 0 : eCDialogData.hashCode())) * 31;
        ECBizActionData eCBizActionData = this.LIZJ;
        int iHashCode2 = (iHashCode + (eCBizActionData == null ? 0 : eCBizActionData.hashCode())) * 31;
        ECJumpAction eCJumpAction = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (eCJumpAction == null ? 0 : eCJumpAction.hashCode())) * 31;
        ECSkuAction eCSkuAction = this.LJ;
        int iHashCode4 = (iHashCode3 + (eCSkuAction == null ? 0 : eCSkuAction.hashCode())) * 31;
        ECOrderAction eCOrderAction = this.LJFF;
        return iHashCode4 + (eCOrderAction != null ? eCOrderAction.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCheckAction(actionType=");
        sb.append(this.LIZ);
        sb.append(", dialog=");
        sb.append(this.LIZIZ);
        sb.append(", bizAction=");
        sb.append(this.LIZJ);
        sb.append(", jumpAction=");
        sb.append(this.LIZLLL);
        sb.append(", skuAction=");
        sb.append(this.LJ);
        sb.append(", orderAction=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.LIZ;
    }

    public final ECBizActionData getBizAction() {
        return this.LIZJ;
    }

    public final ECDialogData getDialog() {
        return this.LIZIZ;
    }

    public final ECJumpAction getJumpAction() {
        return this.LIZLLL;
    }

    public final ECOrderAction getOrderAction() {
        return this.LJFF;
    }

    public final ECSkuAction getSkuAction() {
        return this.LJ;
    }

    public ECCheckAction() {
        this(0, null, null, null, null, null);
    }

    public ECCheckAction(int i, ECDialogData eCDialogData, ECBizActionData eCBizActionData, ECJumpAction eCJumpAction, ECSkuAction eCSkuAction, ECOrderAction eCOrderAction) {
        this.LIZ = i;
        this.LIZIZ = eCDialogData;
        this.LIZJ = eCBizActionData;
        this.LIZLLL = eCJumpAction;
        this.LJ = eCSkuAction;
        this.LJFF = eCOrderAction;
    }
}
