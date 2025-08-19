package com.bytedance.android.livesdk.gift.platform.business.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class AnchorGiftPanelSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorGiftPanelSource[] $VALUES;
    public static final AnchorGiftPanelSource MoreFunction;
    public static final AnchorGiftPanelSource Undefined;
    public static final AnchorGiftPanelSource UserGiftPanel;
    public static final AnchorGiftPanelSource UserGiftTabIcon;
    public final String value;

    public static EnumEntries<AnchorGiftPanelSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AnchorGiftPanelSource[] values() {
        return (AnchorGiftPanelSource[]) $VALUES.clone();
    }

    static {
        AnchorGiftPanelSource anchorGiftPanelSource = new AnchorGiftPanelSource("MoreFunction", 0, "more_function");
        MoreFunction = anchorGiftPanelSource;
        AnchorGiftPanelSource anchorGiftPanelSource2 = new AnchorGiftPanelSource("UserGiftTabIcon", 1, "gift_icon");
        UserGiftTabIcon = anchorGiftPanelSource2;
        AnchorGiftPanelSource anchorGiftPanelSource3 = new AnchorGiftPanelSource("UserGiftPanel", 2, "user_gift_tab");
        UserGiftPanel = anchorGiftPanelSource3;
        AnchorGiftPanelSource anchorGiftPanelSource4 = new AnchorGiftPanelSource("Undefined", 3, "undefined");
        Undefined = anchorGiftPanelSource4;
        AnchorGiftPanelSource[] anchorGiftPanelSourceArr = {anchorGiftPanelSource, anchorGiftPanelSource2, anchorGiftPanelSource3, anchorGiftPanelSource4};
        $VALUES = anchorGiftPanelSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorGiftPanelSourceArr);
    }

    public static AnchorGiftPanelSource valueOf(String str) {
        return (AnchorGiftPanelSource) Enum.valueOf(AnchorGiftPanelSource.class, str);
    }

    public AnchorGiftPanelSource(String str, int i, String str2) {
        this.value = str2;
    }
}
