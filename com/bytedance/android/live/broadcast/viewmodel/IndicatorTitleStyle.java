package com.bytedance.android.live.broadcast.viewmodel;

import X.C1621630sBy;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class IndicatorTitleStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndicatorTitleStyle[] $VALUES;
    public static final IndicatorTitleStyle NORMAL;
    public static final IndicatorTitleStyle SELECTED;
    public final Drawable bg;
    public final int textColor;
    public final int typeFace;

    public static EnumEntries<IndicatorTitleStyle> getEntries() {
        return $ENTRIES;
    }

    public final Drawable getBg() {
        return this.bg;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final int getTypeFace() {
        return this.typeFace;
    }

    public static IndicatorTitleStyle[] values() {
        return (IndicatorTitleStyle[]) $VALUES.clone();
    }

    static {
        IndicatorTitleStyle indicatorTitleStyle = new IndicatorTitleStyle("NORMAL", 0, C1621630sBy.LJ(R.color.__res_0x7f062012), 0, null);
        NORMAL = indicatorTitleStyle;
        IndicatorTitleStyle indicatorTitleStyle2 = new IndicatorTitleStyle("SELECTED", 1, C1621630sBy.LJ(R.color.__res_0x7f0623a8), 1, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08734a));
        SELECTED = indicatorTitleStyle2;
        IndicatorTitleStyle[] indicatorTitleStyleArr = {indicatorTitleStyle, indicatorTitleStyle2};
        $VALUES = indicatorTitleStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorTitleStyleArr);
    }

    public static IndicatorTitleStyle valueOf(String str) {
        return (IndicatorTitleStyle) Enum.valueOf(IndicatorTitleStyle.class, str);
    }

    public IndicatorTitleStyle(String str, int i, int i2, int i3, Drawable drawable) {
        this.textColor = i2;
        this.typeFace = i3;
        this.bg = drawable;
    }
}
