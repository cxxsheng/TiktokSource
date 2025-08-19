package com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode;

import X.C0Q6W;
import X.C303710Boc;
import X.C303720Bod;
import X.C306470Bt4;
import X.C306480Bt5;
import X.InterfaceC303700Bob;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenuebase.PaidWidgetType;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public abstract class PlayModeConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayModeConfig[] $VALUES;
    public static final PlayModeConfig PAID_LINK;
    public static final PlayModeConfig SELF_DISCIPLINE;
    public static final PlayModeConfig THEMED_COMPETITION;

    public PlayModeConfig() {
        throw null;
    }

    public static EnumEntries<PlayModeConfig> getEntries() {
        return $ENTRIES;
    }

    public abstract /* synthetic */ Widget createPlayModeWidget(SceneType sceneType);

    public abstract /* synthetic */ boolean isEnable(SceneType sceneType);

    public static PlayModeConfig[] values() {
        return (PlayModeConfig[]) $VALUES.clone();
    }

    static {
        PlayModeConfig playModeConfig = new PlayModeConfig("PAID_LINK", 0) { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig.PAID_LINK
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public boolean isEnable(SceneType sceneType) {
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                if (!((Boolean) C0Q6W.LJIIZILJ.getValue(null, C0Q6W.LIZ[15])).booleanValue()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public Widget createPlayModeWidget(SceneType sceneType) {
                PaidWidgetType paidWidgetType;
                InterfaceC303700Bob interfaceC303700BobLIZLLL;
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                int i = C303720Bod.LIZ[sceneType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            paidWidgetType = PaidWidgetType.INTERACT;
                        } else {
                            paidWidgetType = PaidWidgetType.INTERACT;
                        }
                    } else {
                        paidWidgetType = PaidWidgetType.AUDIO;
                    }
                } else {
                    paidWidgetType = PaidWidgetType.VIDEO;
                }
                if (C306480Bt5.h != null && (interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL()) != null) {
                    return interfaceC303700BobLIZLLL.LIZ(paidWidgetType);
                }
                return null;
            }
        };
        PAID_LINK = playModeConfig;
        PlayModeConfig playModeConfig2 = new PlayModeConfig("SELF_DISCIPLINE", 1) { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig.SELF_DISCIPLINE
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public Widget createPlayModeWidget(SceneType sceneType) {
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                return new SelfDisciplineWidget();
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public boolean isEnable(SceneType sceneType) {
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                if (!((Boolean) C0Q6W.LJIILLIIL.getValue(null, C0Q6W.LIZ[14])).booleanValue() || SceneType.SCENE_VIDEO_TALKROOM != sceneType) {
                    return false;
                }
                return true;
            }
        };
        SELF_DISCIPLINE = playModeConfig2;
        PlayModeConfig playModeConfig3 = new PlayModeConfig("THEMED_COMPETITION", 2) { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig.THEMED_COMPETITION
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public Widget createPlayModeWidget(SceneType sceneType) {
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                return new ThemedCompetitionWidget();
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.playmode.PlayModeConfig
            public boolean isEnable(SceneType sceneType) {
                Intrinsics.checkNotNullParameter(sceneType, "sceneType");
                if (!((Boolean) C0Q6W.LJIILL.getValue(null, C0Q6W.LIZ[13])).booleanValue()) {
                    return false;
                }
                int i = C303710Boc.LIZ[sceneType.ordinal()];
                if (i != 1 && i != 2) {
                    return false;
                }
                return true;
            }
        };
        THEMED_COMPETITION = playModeConfig3;
        PlayModeConfig[] playModeConfigArr = {playModeConfig, playModeConfig2, playModeConfig3};
        $VALUES = playModeConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playModeConfigArr);
    }

    public static PlayModeConfig valueOf(String str) {
        return (PlayModeConfig) Enum.valueOf(PlayModeConfig.class, str);
    }

    public PlayModeConfig(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
