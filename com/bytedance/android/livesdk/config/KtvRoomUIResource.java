package com.bytedance.android.livesdk.config;

import X.C1812906we;
import android.text.TextUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public class KtvRoomUIResource {
    public static final String LJII = C1812906we.LIZ("obj/live-android/ttlive_ktv_theme_bg_default.webp");
    public static final String LJIIIIZZ = C1812906we.LIZ("obj/live-android/ttlive_ktv_theme_bg_default.webp");
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;

    @SerializedName("ktv_sing_effect_url")
    public String LIZ;

    @SerializedName("ktv_start_talk_effect")
    public String LIZIZ;

    @SerializedName("ktv_talk_effect")
    public String LIZJ;

    @SerializedName("ktv_stage_static_background")
    public String LIZLLL;

    @SerializedName("ktv_stage_animated_background")
    public String LJ;

    @SerializedName("ktv_bg_degrade_anchor_limit")
    public double LJFF = 7.09d;

    @SerializedName("ktv_bg_degrade_audience_limit")
    public double LJI = 6.11d;

    public String getKtvStageAnimatedBgUrl() {
        if (TextUtils.isEmpty(this.LJ)) {
            this.LJ = LJIIIIZZ;
        }
        return this.LJ;
    }

    public String getKtvStageStaticBgUrl() {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            this.LIZLLL = LJII;
        }
        return this.LIZLLL;
    }

    public String getKtvTalkEffectUrl() {
        if (TextUtils.isEmpty(this.LIZJ)) {
            this.LIZJ = LJIIJJI;
        }
        return this.LIZJ;
    }

    public String getStageSingEffectUrl() {
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LIZ = LJIIIZ;
        }
        return this.LIZ;
    }

    public String getStageSingEffectUrlNew() {
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LIZ = LJIIJ;
        }
        return this.LIZ;
    }

    public static KtvRoomUIResource LIZ() {
        KtvRoomUIResource ktvRoomUIResource = new KtvRoomUIResource();
        ktvRoomUIResource.LIZLLL = LJII;
        ktvRoomUIResource.LJ = LJIIIIZZ;
        ktvRoomUIResource.LIZJ = LJIIJJI;
        ktvRoomUIResource.LIZIZ = LJIIL;
        return ktvRoomUIResource;
    }

    static {
        boolean z = LiveFlavorUtils.isDouyin;
        if (!z) {
            boolean z2 = LiveFlavorUtils.isDylite;
        }
        LJIIIZ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ktv_stage_sing_effect1.webp";
        LJIIJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/red_circle_singing.webp";
        if (!z) {
            boolean z3 = LiveFlavorUtils.isDylite;
        }
        LJIIJJI = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ktv_seat_talk_effect.webp";
        if (!z) {
            boolean z4 = LiveFlavorUtils.isDylite;
        }
        LJIIL = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ktv_seat_talk_start_effect.webp";
    }

    public boolean degrade(boolean z) {
        if (z) {
            if (DeviceScoreHelper.getScore(true) <= this.LJFF) {
                return true;
            }
            return false;
        }
        if (DeviceScoreHelper.getScore(false) <= this.LJI) {
            return true;
        }
        return false;
    }
}
