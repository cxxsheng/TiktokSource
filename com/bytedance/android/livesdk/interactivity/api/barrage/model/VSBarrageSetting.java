package com.bytedance.android.livesdk.interactivity.api.barrage.model;

import X.C1603350riU;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes27.dex */
public class VSBarrageSetting implements Serializable {

    @SerializedName("barrage_area")
    public float barrageArea = 0.45f;

    @SerializedName("font_size")
    public int fontSize = BarrageSettingFont.MID.getFont();

    @SerializedName("alpha")
    public float alpha = 100.0f;

    @SerializedName("speed")
    public float speed = 1.0f;

    @SerializedName("is_gift_open")
    public boolean isGiftOpen = true;

    @SerializedName("is_need_roll_back")
    public boolean isNeedRollback = false;

    @SerializedName("is_mask_enable")
    public boolean isMaskEnable = true;

    @SerializedName("is_ai_danmaku_enable")
    public boolean isAIDanmakuEnable = true;

    @SerializedName("is_color_danmaku_enable")
    public boolean isColorDanmakuEnable = true;

    @SerializedName("is_character_danmaku_enable")
    public boolean isCharacterDanmakuEnable = true;

    @SerializedName("is_gif_danmaku_enable")
    public boolean isGifDanmakuEnable = true;

    public float getAlpha() {
        return this.alpha;
    }

    public float getBarrageArea() {
        return this.barrageArea;
    }

    public boolean isAIDanmakuEnable() {
        return this.isAIDanmakuEnable;
    }

    public boolean isCharacterDanmakuEnable() {
        return this.isCharacterDanmakuEnable;
    }

    public boolean isColorDanmakuEnable() {
        return this.isColorDanmakuEnable;
    }

    public boolean isGifDanmakuEnable() {
        return this.isGifDanmakuEnable;
    }

    public boolean isGiftOpen() {
        return this.isGiftOpen;
    }

    public boolean isMaskEnable() {
        return this.isMaskEnable;
    }

    public boolean isNeedRollback() {
        return this.isNeedRollback;
    }

    public BarrageSettingFont getFontSize() {
        C1603350riU c1603350riU = BarrageSettingFont.Companion;
        int i = this.fontSize;
        c1603350riU.getClass();
        return C1603350riU.LIZ(i);
    }

    public static VSBarrageSetting getDefaultPortraitStyleSetting() {
        VSBarrageSetting vSBarrageSetting = new VSBarrageSetting();
        vSBarrageSetting.setFontSize(BarrageSettingFont.VS_PORTRAIT_MID);
        vSBarrageSetting.setBarrageArea(0.45f);
        vSBarrageSetting.setAlpha(75.0f);
        vSBarrageSetting.setGiftOpen(true);
        vSBarrageSetting.setAIDanmakuEnable(true);
        vSBarrageSetting.setColorDanmakuEnable(true);
        vSBarrageSetting.setCharacterDanmakuEnable(true);
        vSBarrageSetting.setGifDanmakuEnable(true);
        return vSBarrageSetting;
    }

    public static VSBarrageSetting getDefaultStyleSetting() {
        VSBarrageSetting vSBarrageSetting = new VSBarrageSetting();
        vSBarrageSetting.setFontSize(BarrageSettingFont.MID);
        vSBarrageSetting.setBarrageArea(0.45f);
        vSBarrageSetting.setAlpha(75.0f);
        vSBarrageSetting.setGiftOpen(true);
        vSBarrageSetting.setAIDanmakuEnable(true);
        vSBarrageSetting.setColorDanmakuEnable(true);
        vSBarrageSetting.setCharacterDanmakuEnable(true);
        vSBarrageSetting.setGifDanmakuEnable(true);
        return vSBarrageSetting;
    }

    public void setAIDanmakuEnable(boolean z) {
        this.isAIDanmakuEnable = z;
    }

    public void setAlpha(float f) {
        this.alpha = f;
    }

    public void setBarrageArea(float f) {
        this.barrageArea = f;
    }

    public void setCharacterDanmakuEnable(boolean z) {
        this.isCharacterDanmakuEnable = z;
    }

    public void setColorDanmakuEnable(boolean z) {
        this.isColorDanmakuEnable = z;
    }

    public void setGifDanmakuEnable(boolean z) {
        this.isGifDanmakuEnable = z;
    }

    public void setGiftOpen(boolean z) {
        this.isGiftOpen = z;
    }

    public void setMaskEnable(boolean z) {
        this.isMaskEnable = z;
    }

    public void setNeedRollback(boolean z) {
        this.isNeedRollback = z;
    }

    public void setFontSize(BarrageSettingFont barrageSettingFont) {
        this.fontSize = barrageSettingFont.getFont();
    }
}
