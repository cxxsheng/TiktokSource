package com.bytedance.android.livesdk.asset;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public class AssetIdMap {

    @SerializedName("pk_anim_asset_id")
    public long LIZ = 667;

    @SerializedName("pk_in_room_anim_asset_id")
    public long LIZIZ = 0;

    @SerializedName("pk_wait_icon_id")
    public long LIZJ = 607;

    @SerializedName("pk_match_icon_id")
    public long LIZLLL = 606;

    @SerializedName("pk_match_random_id")
    public long LJ = 605;

    @SerializedName("cny_bowl_asset_id")
    public long LJFF;

    @SerializedName("cny_tree_asset_id")
    public long LJI;

    @SerializedName("pk_animation_new_win")
    public long LJII;

    @SerializedName("pk_animation_new_lose")
    public long LJIIIIZZ;

    @SerializedName("pk_animation_new_draw")
    public long LJIIIZ;

    @SerializedName("live_broadcast_task_resource_id")
    public long anchorTaskFinishAnimAssetId;

    @SerializedName("live_broadcast_first_task_resource_id")
    public long anchorTaskFirstFinishAnimAssetId;

    @SerializedName("interact_ic_calling_id")
    public long interactIcCallingId;

    @SerializedName("interact_ic_waiting_id")
    public long interactIcWaitingId;

    public long getPkAnimationDraw() {
        this.LJIIIZ = 627L;
        return 627L;
    }

    public long getPkAnimationLose() {
        this.LJIIIIZZ = 628L;
        return 628L;
    }

    public long getPkAnimationWin() {
        this.LJII = 629L;
        return 629L;
    }

    public AssetIdMap() {
        long j;
        long j2;
        long j3;
        boolean z = LiveFlavorUtils.isDouyin;
        if (z) {
            j = 675;
        } else {
            j = 843;
        }
        this.interactIcCallingId = j;
        if (LiveFlavorUtils.isHuoshan) {
            j2 = 572;
        } else {
            j2 = 522;
        }
        this.anchorTaskFinishAnimAssetId = j2;
        this.anchorTaskFirstFinishAnimAssetId = 902L;
        this.LJFF = 592L;
        this.LJI = 593L;
        this.LJII = 629L;
        this.LJIIIIZZ = 628L;
        this.LJIIIZ = 627L;
        if (z) {
            j3 = 676;
        } else {
            j3 = 851;
        }
        this.interactIcWaitingId = j3;
    }
}
