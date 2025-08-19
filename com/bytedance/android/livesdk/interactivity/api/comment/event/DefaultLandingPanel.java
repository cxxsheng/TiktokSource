package com.bytedance.android.livesdk.interactivity.api.comment.event;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class DefaultLandingPanel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DefaultLandingPanel[] $VALUES;
    public static final DefaultLandingPanel Audio;
    public static final DefaultLandingPanel Collection;
    public static final DefaultLandingPanel Default;
    public static final DefaultLandingPanel Emoji;
    public static final DefaultLandingPanel FastComment;
    public static final DefaultLandingPanel Video;
    public final String panel;

    public static EnumEntries<DefaultLandingPanel> getEntries() {
        return $ENTRIES;
    }

    public final String getPanel() {
        return this.panel;
    }

    public static DefaultLandingPanel[] values() {
        return (DefaultLandingPanel[]) $VALUES.clone();
    }

    static {
        DefaultLandingPanel defaultLandingPanel = new DefaultLandingPanel("Default", 0, "default");
        Default = defaultLandingPanel;
        DefaultLandingPanel defaultLandingPanel2 = new DefaultLandingPanel("Emoji", 1, "emoji");
        Emoji = defaultLandingPanel2;
        DefaultLandingPanel defaultLandingPanel3 = new DefaultLandingPanel("Video", 2, UGCMonitor.TYPE_VIDEO);
        Video = defaultLandingPanel3;
        DefaultLandingPanel defaultLandingPanel4 = new DefaultLandingPanel("Audio", 3, "audio");
        Audio = defaultLandingPanel4;
        DefaultLandingPanel defaultLandingPanel5 = new DefaultLandingPanel("Collection", 4, "collection");
        Collection = defaultLandingPanel5;
        DefaultLandingPanel defaultLandingPanel6 = new DefaultLandingPanel("FastComment", 5, "common_comment");
        FastComment = defaultLandingPanel6;
        DefaultLandingPanel[] defaultLandingPanelArr = {defaultLandingPanel, defaultLandingPanel2, defaultLandingPanel3, defaultLandingPanel4, defaultLandingPanel5, defaultLandingPanel6};
        $VALUES = defaultLandingPanelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(defaultLandingPanelArr);
    }

    public static DefaultLandingPanel valueOf(String str) {
        return (DefaultLandingPanel) Enum.valueOf(DefaultLandingPanel.class, str);
    }

    public DefaultLandingPanel(String str, int i, String str2) {
        this.panel = str2;
    }
}
