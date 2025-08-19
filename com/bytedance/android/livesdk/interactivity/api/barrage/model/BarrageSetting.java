package com.bytedance.android.livesdk.interactivity.api.barrage.model;

import X.C1602870rhi;
import X.C1603350riU;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes27.dex */
public class BarrageSetting implements Serializable {

    @SerializedName("alpha")
    public float alpha;

    @SerializedName("barrage_area")
    public int barrageArea;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("is_carnival_barrage_open")
    public boolean isCarnivalBarrageOpen;

    @SerializedName("is_chat_channel_open")
    public boolean isChatChannelOpen;

    @SerializedName("is_gift_open")
    public boolean isGiftOpen;

    @SerializedName("is_lottery_open")
    public boolean isLotteryOpen;

    @SerializedName("is_need_roll_back")
    public boolean isNeedRollback;

    public float getAlpha() {
        return this.alpha;
    }

    public boolean isCarnivalBarrageOpen() {
        return this.isCarnivalBarrageOpen;
    }

    public boolean isChatChannelOpen() {
        return this.isChatChannelOpen;
    }

    public boolean isGiftOpen() {
        return this.isGiftOpen;
    }

    public boolean isLotteryOpen() {
        return this.isLotteryOpen;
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

    public static BarrageSetting getDefaultPortraitStyleSetting() {
        BarrageSetting barrageSetting = new BarrageSetting();
        barrageSetting.setFontSize(BarrageSettingFont.VS_PORTRAIT_MID);
        barrageSetting.setBarrageArea(BarrageSettingArea.TOP);
        barrageSetting.setAlpha(75.0f);
        barrageSetting.setGiftOpen(true);
        barrageSetting.setChatChannelOpen(true);
        return barrageSetting;
    }

    public static BarrageSetting getDefaultVSLiveSetting() {
        BarrageSetting barrageSetting = new BarrageSetting();
        barrageSetting.setFontSize(BarrageSettingFont.MID);
        barrageSetting.setBarrageArea(BarrageSettingArea.TOP);
        barrageSetting.setAlpha(75.0f);
        barrageSetting.setGiftOpen(true);
        barrageSetting.setChatChannelOpen(true);
        return barrageSetting;
    }

    public BarrageSetting() {
        this.barrageArea = BarrageSettingArea.HALF.getArea();
        this.fontSize = BarrageSettingFont.MID.getFont();
        this.alpha = 75.0f;
        this.isGiftOpen = true;
        this.isLotteryOpen = true;
        this.isChatChannelOpen = true;
        this.isNeedRollback = false;
        this.isCarnivalBarrageOpen = true;
    }

    public BarrageSettingArea getBarrageArea() {
        C1602870rhi c1602870rhi = BarrageSettingArea.Companion;
        int i = this.barrageArea;
        c1602870rhi.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return BarrageSettingArea.HALF;
                    }
                    return BarrageSettingArea.FULL;
                }
                return BarrageSettingArea.HALF;
            }
            return BarrageSettingArea.TOP;
        }
        return BarrageSettingArea.CLOSE;
    }

    public void setAlpha(float f) {
        this.alpha = f;
    }

    public void setCarnivalBarrageOpen(boolean z) {
        this.isCarnivalBarrageOpen = z;
    }

    public void setChatChannelOpen(boolean z) {
        this.isChatChannelOpen = z;
    }

    public void setGiftOpen(boolean z) {
        this.isGiftOpen = z;
    }

    public void setLotteryOpen(boolean z) {
        this.isLotteryOpen = z;
    }

    public void setNeedRollback(boolean z) {
        this.isNeedRollback = z;
    }

    public void setBarrageArea(BarrageSettingArea barrageSettingArea) {
        this.barrageArea = barrageSettingArea.getArea();
    }

    public void setFontSize(BarrageSettingFont barrageSettingFont) {
        this.fontSize = barrageSettingFont.getFont();
    }

    public BarrageSetting(boolean z) {
        this.barrageArea = BarrageSettingArea.HALF.getArea();
        this.fontSize = BarrageSettingFont.MID.getFont();
        this.alpha = 75.0f;
        this.isGiftOpen = true;
        this.isLotteryOpen = true;
        this.isChatChannelOpen = true;
        this.isNeedRollback = false;
        this.isCarnivalBarrageOpen = true;
        if (z) {
            this.barrageArea = BarrageSettingArea.TOP.getArea();
        }
    }
}
