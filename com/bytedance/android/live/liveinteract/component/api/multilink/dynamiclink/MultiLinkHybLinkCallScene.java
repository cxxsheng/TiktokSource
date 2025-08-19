package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PCB;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybLinkCallScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybLinkCallScene[] $VALUES;
    public static final C0PCB Companion;
    public static final MultiLinkHybLinkCallScene GuestLinkControl;
    public static final MultiLinkHybLinkCallScene LinkControl;
    public static final MultiLinkHybLinkCallScene MediaControl;
    public static final MultiLinkHybLinkCallScene NotDefine;
    public final String callSceneType;

    public static EnumEntries<MultiLinkHybLinkCallScene> getEntries() {
        return $ENTRIES;
    }

    public final String getCallSceneType() {
        return this.callSceneType;
    }

    public static MultiLinkHybLinkCallScene[] values() {
        return (MultiLinkHybLinkCallScene[]) $VALUES.clone();
    }

    static {
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene = new MultiLinkHybLinkCallScene("NotDefine", 0, "not_define");
        NotDefine = multiLinkHybLinkCallScene;
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene2 = new MultiLinkHybLinkCallScene("LinkControl", 1, "main_link_call");
        LinkControl = multiLinkHybLinkCallScene2;
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene3 = new MultiLinkHybLinkCallScene("MediaControl", 2, "media_call");
        MediaControl = multiLinkHybLinkCallScene3;
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene4 = new MultiLinkHybLinkCallScene("GuestLinkControl", 3, "guest_link_call");
        GuestLinkControl = multiLinkHybLinkCallScene4;
        MultiLinkHybLinkCallScene[] multiLinkHybLinkCallSceneArr = {multiLinkHybLinkCallScene, multiLinkHybLinkCallScene2, multiLinkHybLinkCallScene3, multiLinkHybLinkCallScene4};
        $VALUES = multiLinkHybLinkCallSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybLinkCallSceneArr);
        Companion = new C0PCB();
    }

    public static MultiLinkHybLinkCallScene valueOf(String str) {
        return (MultiLinkHybLinkCallScene) Enum.valueOf(MultiLinkHybLinkCallScene.class, str);
    }

    public MultiLinkHybLinkCallScene(String str, int i, String str2) {
        this.callSceneType = str2;
    }
}
