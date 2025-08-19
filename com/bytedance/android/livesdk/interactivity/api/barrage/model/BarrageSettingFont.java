package com.bytedance.android.livesdk.interactivity.api.barrage.model;

import X.C1603350riU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class BarrageSettingFont {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BarrageSettingFont[] $VALUES;
    public static final BarrageSettingFont BIG;
    public static final C1603350riU Companion;
    public static final BarrageSettingFont LARGE;
    public static final BarrageSettingFont MID;
    public static final BarrageSettingFont PORTRAIT;
    public static final BarrageSettingFont SMALL;
    public static final BarrageSettingFont VS_PORTRAIT;
    public static final BarrageSettingFont VS_PORTRAIT_BIG;
    public static final BarrageSettingFont VS_PORTRAIT_LARGE;
    public static final BarrageSettingFont VS_PORTRAIT_MID;
    public static final BarrageSettingFont VS_PORTRAIT_SMALL;
    public final String des;
    public final int font;
    public final int level;

    public static EnumEntries<BarrageSettingFont> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public final int getFont() {
        return this.font;
    }

    public final int getLevel() {
        return this.level;
    }

    public static BarrageSettingFont[] values() {
        return (BarrageSettingFont[]) $VALUES.clone();
    }

    static {
        BarrageSettingFont barrageSettingFont = new BarrageSettingFont("LARGE", 0, -1, 3, "超大");
        LARGE = barrageSettingFont;
        BarrageSettingFont barrageSettingFont2 = new BarrageSettingFont("BIG", 1, 0, 2, "大");
        BIG = barrageSettingFont2;
        BarrageSettingFont barrageSettingFont3 = new BarrageSettingFont("MID", 2, 1, 1, "适中");
        MID = barrageSettingFont3;
        BarrageSettingFont barrageSettingFont4 = new BarrageSettingFont("SMALL", 3, 2, 0, "小");
        SMALL = barrageSettingFont4;
        BarrageSettingFont barrageSettingFont5 = new BarrageSettingFont("VS_PORTRAIT", 4, 3, 0, "竖屏横流默认");
        VS_PORTRAIT = barrageSettingFont5;
        BarrageSettingFont barrageSettingFont6 = new BarrageSettingFont("VS_PORTRAIT_SMALL", 5, 4, 0, "小");
        VS_PORTRAIT_SMALL = barrageSettingFont6;
        BarrageSettingFont barrageSettingFont7 = new BarrageSettingFont("VS_PORTRAIT_MID", 6, 5, 1, "适中");
        VS_PORTRAIT_MID = barrageSettingFont7;
        BarrageSettingFont barrageSettingFont8 = new BarrageSettingFont("VS_PORTRAIT_BIG", 7, 6, 2, "大");
        VS_PORTRAIT_BIG = barrageSettingFont8;
        BarrageSettingFont barrageSettingFont9 = new BarrageSettingFont("VS_PORTRAIT_LARGE", 8, 7, 3, "超大");
        VS_PORTRAIT_LARGE = barrageSettingFont9;
        BarrageSettingFont barrageSettingFont10 = new BarrageSettingFont("PORTRAIT", 9, 8, 0, "");
        PORTRAIT = barrageSettingFont10;
        BarrageSettingFont[] barrageSettingFontArr = {barrageSettingFont, barrageSettingFont2, barrageSettingFont3, barrageSettingFont4, barrageSettingFont5, barrageSettingFont6, barrageSettingFont7, barrageSettingFont8, barrageSettingFont9, barrageSettingFont10};
        $VALUES = barrageSettingFontArr;
        $ENTRIES = EnumEntriesKt.enumEntries(barrageSettingFontArr);
        Companion = new C1603350riU();
    }

    public static BarrageSettingFont valueOf(String str) {
        return (BarrageSettingFont) Enum.valueOf(BarrageSettingFont.class, str);
    }

    public BarrageSettingFont(String str, int i, int i2, int i3, String str2) {
        this.font = i2;
        this.level = i3;
        this.des = str2;
    }
}
