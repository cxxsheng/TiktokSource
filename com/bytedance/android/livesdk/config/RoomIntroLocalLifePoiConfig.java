package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class RoomIntroLocalLifePoiConfig {

    @SerializedName("anchor_preview_add_poi_dialog_white")
    public boolean LIZ = true;

    @SerializedName("anchor_poi_success_toast_enable")
    public boolean LIZIZ = true;

    @SerializedName("anchor_more_item_popup_enable")
    public boolean LIZJ = true;

    @SerializedName("anchor_room_intro_local_life_poi_enable")
    public boolean LIZLLL = true;

    @SerializedName("anchor_more_panel_location_enable")
    public boolean LJ = true;

    @SerializedName("public_screen_room_intro_local_life_poi_enable")
    public boolean LJFF = true;

    public final boolean getAnchorMoreItemPopupEnable() {
        return this.LIZJ;
    }

    public final boolean getAnchorMorePanelLocationEnable() {
        return this.LJ;
    }

    public final boolean getAnchorPoiSuccessToastEnable() {
        return this.LIZIZ;
    }

    public final boolean getAnchorPreviewAddPoiDialogWhite() {
        return this.LIZ;
    }

    public final boolean getAnchorRoomIntroLocalLifePoiEnable() {
        return this.LIZLLL;
    }

    public final boolean getPublicScreenRoomIntroLocalLifePoiEnable() {
        return this.LJFF;
    }
}
