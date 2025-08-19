package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSRoomIndicatorNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRoomIndicatorNode[] $VALUES;
    public static final PSRoomIndicatorNode LandscapeCommentPanelShowDelay;
    public static final PSRoomIndicatorNode PortraitAdminDanmakuShowDelay;
    public static final PSRoomIndicatorNode PortraitCommentPanelShowDelay;
    public static final PSRoomIndicatorNode PortraitLongClickCommentPanelShowDelay;
    public static final PSRoomIndicatorNode PortraitPrivilegeDanmakuShowDelay;
    public final String indicatorName;

    public static EnumEntries<PSRoomIndicatorNode> getEntries() {
        return $ENTRIES;
    }

    public final String getIndicatorName() {
        return this.indicatorName;
    }

    public static PSRoomIndicatorNode[] values() {
        return (PSRoomIndicatorNode[]) $VALUES.clone();
    }

    static {
        PSRoomIndicatorNode pSRoomIndicatorNode = new PSRoomIndicatorNode("PortraitCommentPanelShowDelay", 0, "portrait_comment_panel_show_delay");
        PortraitCommentPanelShowDelay = pSRoomIndicatorNode;
        PSRoomIndicatorNode pSRoomIndicatorNode2 = new PSRoomIndicatorNode("PortraitLongClickCommentPanelShowDelay", 1, "portrait_long_click_panel_show_delay");
        PortraitLongClickCommentPanelShowDelay = pSRoomIndicatorNode2;
        PSRoomIndicatorNode pSRoomIndicatorNode3 = new PSRoomIndicatorNode("LandscapeCommentPanelShowDelay", 2, "landscape_comment_panel_show_delay");
        LandscapeCommentPanelShowDelay = pSRoomIndicatorNode3;
        PSRoomIndicatorNode pSRoomIndicatorNode4 = new PSRoomIndicatorNode("PortraitAdminDanmakuShowDelay", 3, "portrait_admin_danmaku_show_delay");
        PortraitAdminDanmakuShowDelay = pSRoomIndicatorNode4;
        PSRoomIndicatorNode pSRoomIndicatorNode5 = new PSRoomIndicatorNode("PortraitPrivilegeDanmakuShowDelay", 4, "portrait_privilege_danmaku_show_delay");
        PortraitPrivilegeDanmakuShowDelay = pSRoomIndicatorNode5;
        PSRoomIndicatorNode[] pSRoomIndicatorNodeArr = {pSRoomIndicatorNode, pSRoomIndicatorNode2, pSRoomIndicatorNode3, pSRoomIndicatorNode4, pSRoomIndicatorNode5};
        $VALUES = pSRoomIndicatorNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRoomIndicatorNodeArr);
    }

    public static PSRoomIndicatorNode valueOf(String str) {
        return (PSRoomIndicatorNode) Enum.valueOf(PSRoomIndicatorNode.class, str);
    }

    public PSRoomIndicatorNode(String str, int i, String str2) {
        this.indicatorName = str2;
    }
}
