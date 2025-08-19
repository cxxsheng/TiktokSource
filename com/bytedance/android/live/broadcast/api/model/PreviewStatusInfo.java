package com.bytedance.android.live.broadcast.api.model;

import X.C1440450nTk;
import X.C1621630sBy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewStatusInfo implements Serializable {
    public static final C1440450nTk Companion = new Object() { // from class: X.0nTk
    };

    @SerializedName("commodityCount")
    public int commodityCount;

    @SerializedName("group_purchase_count")
    public int groupPurchaseCount;

    @SerializedName("group_purchase_permission")
    public boolean groupPurchasePermission;

    @SerializedName("permission")
    public boolean hasMiniAppPermission;

    @SerializedName("paid_live_ticket")
    public boolean hasPaidLiveTicket;

    @SerializedName("has_welfare_permission")
    public boolean hasWelfarePermission;

    @SerializedName("mini_app_count")
    public int miniAppCount;

    @SerializedName("mix_mini_app_count")
    public long mixMiniAppCount;

    @SerializedName("transformCardCount")
    public int transformCardCount;

    @SerializedName("welfare_project_id")
    public long welfareProjectId;

    public final int getCommodityCount() {
        return this.commodityCount;
    }

    public final int getGroupPurchaseCount() {
        return this.groupPurchaseCount;
    }

    public final boolean getGroupPurchasePermission() {
        return this.groupPurchasePermission;
    }

    public final boolean getHasMiniAppPermission() {
        return this.hasMiniAppPermission;
    }

    public final boolean getHasPaidLiveTicket() {
        return this.hasPaidLiveTicket;
    }

    public final boolean getHasWelfarePermission() {
        return this.hasWelfarePermission;
    }

    public final int getMiniAppCount() {
        return this.miniAppCount;
    }

    public final long getMixMiniAppCount() {
        return this.mixMiniAppCount;
    }

    public final int getTransformCardCount() {
        return this.transformCardCount;
    }

    public final long getWelfareProjectId() {
        return this.welfareProjectId;
    }

    public final String currentStatusKeyName() {
        int iStatus = status();
        if (iStatus != 1) {
            if (iStatus != 2) {
                if (iStatus != 4) {
                    if (iStatus != 5) {
                        if (iStatus != 6) {
                            return "";
                        }
                        return "PAID_LIVE";
                    }
                    return "GROUP_PURCHASE";
                }
                return "WELFARE_V2";
            }
            return "TIMOR";
        }
        return "COMMODITY";
    }

    public final int status() {
        if (this.transformCardCount > 0) {
            return 3;
        }
        if (this.miniAppCount <= 0) {
            if (this.commodityCount > 0) {
                return 1;
            }
            if (this.welfareProjectId > 0) {
                return 4;
            }
            if (this.mixMiniAppCount <= 0) {
                if (this.groupPurchaseCount > 0) {
                    return 5;
                }
                if (this.hasPaidLiveTicket) {
                    return 6;
                }
                return 0;
            }
            return 2;
        }
        return 2;
    }

    public final String currentStatusName() {
        switch (status()) {
            case 1:
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a4c9);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return strLJJIII;
            case 2:
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a677);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                return strLJJIII2;
            case 3:
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b197);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                return strLJJIII3;
            case 4:
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11b367);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                return strLJJIII4;
            case 5:
                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f1199a4);
                Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                return strLJJIII5;
            case 6:
                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11a999);
                Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                return strLJJIII6;
            default:
                return "";
        }
    }

    public final void setCommodityCount(int i) {
        this.commodityCount = i;
    }

    public final void setGroupPurchaseCount(int i) {
        this.groupPurchaseCount = i;
    }

    public final void setGroupPurchasePermission(boolean z) {
        this.groupPurchasePermission = z;
    }

    public final void setHasMiniAppPermission(boolean z) {
        this.hasMiniAppPermission = z;
    }

    public final void setHasPaidLiveTicket(boolean z) {
        this.hasPaidLiveTicket = z;
    }

    public final void setHasWelfarePermission(boolean z) {
        this.hasWelfarePermission = z;
    }

    public final void setMiniAppCount(int i) {
        this.miniAppCount = i;
    }

    public final void setMixMiniAppCount(long j) {
        this.mixMiniAppCount = j;
    }

    public final void setTransformCardCount(int i) {
        this.transformCardCount = i;
    }

    public final void setWelfareProjectId(long j) {
        this.welfareProjectId = j;
    }
}
