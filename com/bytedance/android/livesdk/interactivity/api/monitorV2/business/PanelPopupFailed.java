package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PanelPopupFailed {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelPopupFailed[] $VALUES;
    public static final PanelPopupFailed CommentClose;
    public static final PanelPopupFailed LandscapeBlock;
    public static final PanelPopupFailed NotLogin;
    public static final PanelPopupFailed NotPaid;
    public static final PanelPopupFailed SpecialStyle;
    public static final PanelPopupFailed UserBan;
    public static final PanelPopupFailed UserCenterIntercept;
    public static final PanelPopupFailed VS;
    public final String reason;

    public static EnumEntries<PanelPopupFailed> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static PanelPopupFailed[] values() {
        return (PanelPopupFailed[]) $VALUES.clone();
    }

    static {
        PanelPopupFailed panelPopupFailed = new PanelPopupFailed("UserBan", 0, "user_ban");
        UserBan = panelPopupFailed;
        PanelPopupFailed panelPopupFailed2 = new PanelPopupFailed("CommentClose", 1, "comment_close");
        CommentClose = panelPopupFailed2;
        PanelPopupFailed panelPopupFailed3 = new PanelPopupFailed("NotLogin", 2, "not_login");
        NotLogin = panelPopupFailed3;
        PanelPopupFailed panelPopupFailed4 = new PanelPopupFailed("SpecialStyle", 3, "special_style");
        SpecialStyle = panelPopupFailed4;
        PanelPopupFailed panelPopupFailed5 = new PanelPopupFailed("LandscapeBlock", 4, "landscape_block");
        LandscapeBlock = panelPopupFailed5;
        PanelPopupFailed panelPopupFailed6 = new PanelPopupFailed("NotPaid", 5, "not_paid");
        NotPaid = panelPopupFailed6;
        PanelPopupFailed panelPopupFailed7 = new PanelPopupFailed("UserCenterIntercept", 6, "user_center_intercept");
        UserCenterIntercept = panelPopupFailed7;
        PanelPopupFailed panelPopupFailed8 = new PanelPopupFailed("VS", 7, "vs");
        VS = panelPopupFailed8;
        PanelPopupFailed[] panelPopupFailedArr = {panelPopupFailed, panelPopupFailed2, panelPopupFailed3, panelPopupFailed4, panelPopupFailed5, panelPopupFailed6, panelPopupFailed7, panelPopupFailed8};
        $VALUES = panelPopupFailedArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelPopupFailedArr);
    }

    public static PanelPopupFailed valueOf(String str) {
        return (PanelPopupFailed) Enum.valueOf(PanelPopupFailed.class, str);
    }

    public PanelPopupFailed(String str, int i, String str2) {
        this.reason = str2;
    }
}
