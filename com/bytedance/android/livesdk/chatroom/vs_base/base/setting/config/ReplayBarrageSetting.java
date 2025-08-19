package com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config;

import X.C076Y;
import X.C076Z;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes34.dex */
public class ReplayBarrageSetting implements Serializable {

    @SerializedName("barrage_area")
    public float barrageArea = 0.45f;

    @SerializedName("font_size")
    public int fontSize = ReplayBarrageSettingFont.MID.getFont();

    @SerializedName("alpha")
    public float alpha = 100.0f;

    @SerializedName("speed")
    public float speed = 1.0f;

    @SerializedName("is_need_roll_back")
    public boolean isNeedRollback = false;

    public float getAlpha() {
        return this.alpha;
    }

    public float getBarrageArea() {
        return this.barrageArea;
    }

    public boolean isNeedRollback() {
        return this.isNeedRollback;
    }

    public static ReplayBarrageSetting getDefaultPortraitStyleSetting() {
        ReplayBarrageSetting replayBarrageSetting = new ReplayBarrageSetting();
        replayBarrageSetting.setFontSize(ReplayBarrageSettingFont.VS_PORTRAIT_MID);
        replayBarrageSetting.setBarrageArea(0.45f);
        replayBarrageSetting.setAlpha(75.0f);
        return replayBarrageSetting;
    }

    public static ReplayBarrageSetting getDefaultStyleSetting() {
        ReplayBarrageSetting replayBarrageSetting = new ReplayBarrageSetting();
        replayBarrageSetting.setFontSize(ReplayBarrageSettingFont.MID);
        replayBarrageSetting.setBarrageArea(0.45f);
        replayBarrageSetting.setAlpha(75.0f);
        return replayBarrageSetting;
    }

    public ReplayBarrageSettingSpeed getSpeed() {
        C076Y c076y = ReplayBarrageSettingSpeed.Companion;
        float f = this.speed;
        c076y.getClass();
        for (ReplayBarrageSettingSpeed replayBarrageSettingSpeed : ReplayBarrageSettingSpeed.values()) {
            if (replayBarrageSettingSpeed.getFactor() == f) {
                return replayBarrageSettingSpeed;
            }
        }
        return ReplayBarrageSettingSpeed.NORMAL;
    }

    public ReplayBarrageSettingFont getFontSize() {
        C076Z c076z = ReplayBarrageSettingFont.Companion;
        int i = this.fontSize;
        c076z.getClass();
        switch (i) {
            case -1:
                return ReplayBarrageSettingFont.LARGE;
            case 0:
                return ReplayBarrageSettingFont.BIG;
            case 1:
                return ReplayBarrageSettingFont.MID;
            case 2:
                return ReplayBarrageSettingFont.SMALL;
            case 3:
                return ReplayBarrageSettingFont.VS_PORTRAIT;
            case 4:
                return ReplayBarrageSettingFont.VS_PORTRAIT_SMALL;
            case 5:
                return ReplayBarrageSettingFont.VS_PORTRAIT_MID;
            case 6:
                return ReplayBarrageSettingFont.VS_PORTRAIT_BIG;
            case 7:
                return ReplayBarrageSettingFont.VS_PORTRAIT_LARGE;
            case 8:
                return ReplayBarrageSettingFont.PORTRAIT;
            default:
                return ReplayBarrageSettingFont.MID;
        }
    }

    public void setAlpha(float f) {
        this.alpha = f;
    }

    public void setBarrageArea(float f) {
        this.barrageArea = f;
    }

    public void setNeedRollback(boolean z) {
        this.isNeedRollback = z;
    }

    public void setFontSize(ReplayBarrageSettingFont replayBarrageSettingFont) {
        this.fontSize = replayBarrageSettingFont.getFont();
    }

    public void setSpeed(ReplayBarrageSettingSpeed replayBarrageSettingSpeed) {
        this.speed = replayBarrageSettingSpeed.getFactor();
    }
}
