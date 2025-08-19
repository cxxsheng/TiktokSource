package com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config;

import X.C076Z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayBarrageSettingFont {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayBarrageSettingFont[] $VALUES;
    public static final ReplayBarrageSettingFont BIG;
    public static final C076Z Companion;
    public static final ReplayBarrageSettingFont LARGE;
    public static final ReplayBarrageSettingFont MID;
    public static final ReplayBarrageSettingFont PORTRAIT;
    public static final ReplayBarrageSettingFont SMALL;
    public static final ReplayBarrageSettingFont VS_PORTRAIT;
    public static final ReplayBarrageSettingFont VS_PORTRAIT_BIG;
    public static final ReplayBarrageSettingFont VS_PORTRAIT_LARGE;
    public static final ReplayBarrageSettingFont VS_PORTRAIT_MID;
    public static final ReplayBarrageSettingFont VS_PORTRAIT_SMALL;
    public final String des;
    public final int font;
    public final int level;

    public static EnumEntries<ReplayBarrageSettingFont> getEntries() {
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

    public static ReplayBarrageSettingFont[] values() {
        return (ReplayBarrageSettingFont[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.076Z] */
    static {
        ReplayBarrageSettingFont replayBarrageSettingFont = new ReplayBarrageSettingFont("LARGE", 0, -1, 3, "超大");
        LARGE = replayBarrageSettingFont;
        ReplayBarrageSettingFont replayBarrageSettingFont2 = new ReplayBarrageSettingFont("BIG", 1, 0, 2, "大");
        BIG = replayBarrageSettingFont2;
        ReplayBarrageSettingFont replayBarrageSettingFont3 = new ReplayBarrageSettingFont("MID", 2, 1, 1, "适中");
        MID = replayBarrageSettingFont3;
        ReplayBarrageSettingFont replayBarrageSettingFont4 = new ReplayBarrageSettingFont("SMALL", 3, 2, 0, "小");
        SMALL = replayBarrageSettingFont4;
        ReplayBarrageSettingFont replayBarrageSettingFont5 = new ReplayBarrageSettingFont("VS_PORTRAIT", 4, 3, 0, "竖屏横流默认");
        VS_PORTRAIT = replayBarrageSettingFont5;
        ReplayBarrageSettingFont replayBarrageSettingFont6 = new ReplayBarrageSettingFont("VS_PORTRAIT_SMALL", 5, 4, 0, "小");
        VS_PORTRAIT_SMALL = replayBarrageSettingFont6;
        ReplayBarrageSettingFont replayBarrageSettingFont7 = new ReplayBarrageSettingFont("VS_PORTRAIT_MID", 6, 5, 1, "适中");
        VS_PORTRAIT_MID = replayBarrageSettingFont7;
        ReplayBarrageSettingFont replayBarrageSettingFont8 = new ReplayBarrageSettingFont("VS_PORTRAIT_BIG", 7, 6, 2, "大");
        VS_PORTRAIT_BIG = replayBarrageSettingFont8;
        ReplayBarrageSettingFont replayBarrageSettingFont9 = new ReplayBarrageSettingFont("VS_PORTRAIT_LARGE", 8, 7, 3, "超大");
        VS_PORTRAIT_LARGE = replayBarrageSettingFont9;
        ReplayBarrageSettingFont replayBarrageSettingFont10 = new ReplayBarrageSettingFont("PORTRAIT", 9, 8, 0, "");
        PORTRAIT = replayBarrageSettingFont10;
        ReplayBarrageSettingFont[] replayBarrageSettingFontArr = {replayBarrageSettingFont, replayBarrageSettingFont2, replayBarrageSettingFont3, replayBarrageSettingFont4, replayBarrageSettingFont5, replayBarrageSettingFont6, replayBarrageSettingFont7, replayBarrageSettingFont8, replayBarrageSettingFont9, replayBarrageSettingFont10};
        $VALUES = replayBarrageSettingFontArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayBarrageSettingFontArr);
        Companion = new Object() { // from class: X.076Z
        };
    }

    public static ReplayBarrageSettingFont valueOf(String str) {
        return (ReplayBarrageSettingFont) Enum.valueOf(ReplayBarrageSettingFont.class, str);
    }

    public ReplayBarrageSettingFont(String str, int i, int i2, int i3, String str2) {
        this.font = i2;
        this.level = i3;
        this.des = str2;
    }
}
