package com.bytedance.android.livesdk.config.interact;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class BarrageGameCleanScreenConfig {

    @SerializedName("open_clean_screen")
    public BarrageGameCleanScreenEntrance LIZ;

    @SerializedName("close_clean_screen")
    public BarrageGameCleanScreenEntrance LIZIZ;

    @SerializedName("is_anchor_default_open_clean_screen")
    public boolean LIZJ;

    @SerializedName("is_guest_default_open_clean_screen")
    public boolean LIZLLL;

    public final BarrageGameCleanScreenEntrance getCloseCleanScreen() {
        return this.LIZIZ;
    }

    public final BarrageGameCleanScreenEntrance getOpenCleanScreen() {
        return this.LIZ;
    }

    public final boolean isAnchorDefaultOpenCleanScreen() {
        return this.LIZJ;
    }

    public final boolean isGuestDefaultOpenCleanScreen() {
        return this.LIZLLL;
    }

    public BarrageGameCleanScreenConfig() {
        BarrageGameCleanScreenEntrance barrageGameCleanScreenEntrance = new BarrageGameCleanScreenEntrance();
        barrageGameCleanScreenEntrance.LIZ("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_enter_clean_screen.png");
        barrageGameCleanScreenEntrance.LIZJ("游戏操作");
        this.LIZ = barrageGameCleanScreenEntrance;
        BarrageGameCleanScreenEntrance barrageGameCleanScreenEntrance2 = new BarrageGameCleanScreenEntrance();
        barrageGameCleanScreenEntrance2.LIZ("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_exit_clean_screen.png");
        barrageGameCleanScreenEntrance2.LIZIZ();
        barrageGameCleanScreenEntrance2.LIZJ("退出操作");
        this.LIZIZ = barrageGameCleanScreenEntrance2;
    }
}
