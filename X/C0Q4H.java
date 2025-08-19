package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType;
import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q4H, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q4H {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[DynamicUpdateType.values().length];
        try {
            iArr[DynamicUpdateType.LOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UNLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.LAYER_ELEMENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.ANIM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SET_DATA.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.COMMON_SET_DATA.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.EFFECT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.PLAYMODE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.LOG.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.CHECK_PERMISSION.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UPDATE_TRACKER.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SEAT_ANIMATE.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.REQUEST_ANIMATE_QUEUE.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SEAT.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SNAPSHOT.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.ICON_MOVE.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UPDATE_LAYOUT_CONFIG.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UPDATE_SEATLIST_OFFSET.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.RELOAD_LAYOUT.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SET_DYNAMIC_UI_FEATURES.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SEAT_CLICK.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.ITEM_LOAD_DURATION.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.ROOM_BATTLE.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.TEAM_FIGHT.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.BARRAGE_GAME.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.AUDIOCHAT_STAGE.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SUBTITLE.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.PERF_STRATEGY.ordinal()] = 28;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.AVATAR.ordinal()] = 29;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.GUEST_LINK.ordinal()] = 30;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.APPLY.ordinal()] = 31;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.APPLY_FAST_MATCH.ordinal()] = 32;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.APPLY_PAID_PRIORITY.ordinal()] = 33;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.FAST_MATCH_JUMP.ordinal()] = 34;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UPDATE_WAITING_LIST_DATA.ordinal()] = 35;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.AUDIENCE_APPLY_PANEL_LIFE_CYCLE.ordinal()] = 36;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.LINK_SERVICE.ordinal()] = 37;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.GET_CLIENT_SETTINGS.ordinal()] = 38;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SWITCH_LAYOUT.ordinal()] = 39;
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.LINKMIC_SETTING_UPDATE.ordinal()] = 40;
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.SETTING_PANEL_CLICK.ordinal()] = 41;
        } catch (NoSuchFieldError e41) {
            CatcherTrace.reportThrowable(e41, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.EDIT_MIC_POSITION.ordinal()] = 42;
        } catch (NoSuchFieldError e42) {
            CatcherTrace.reportThrowable(e42, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.FAST_MATCH.ordinal()] = 43;
        } catch (NoSuchFieldError e43) {
            CatcherTrace.reportThrowable(e43, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.OPEN_BEAUTY_PANEL.ordinal()] = 44;
        } catch (NoSuchFieldError e44) {
            CatcherTrace.reportThrowable(e44, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.UPDATE_ENLARGE_STATUS.ordinal()] = 45;
        } catch (NoSuchFieldError e45) {
            CatcherTrace.reportThrowable(e45, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.OPEN_CONTRIBUTION_LIST_PANEL.ordinal()] = 46;
        } catch (NoSuchFieldError e46) {
            CatcherTrace.reportThrowable(e46, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.INTERACT_PANEL_CLICK.ordinal()] = 47;
        } catch (NoSuchFieldError e47) {
            CatcherTrace.reportThrowable(e47, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.OPEN_SETTING_DIALOG.ordinal()] = 48;
        } catch (NoSuchFieldError e48) {
            CatcherTrace.reportThrowable(e48, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.MULTI_LINK_PANEL_LIFE_CYCLE.ordinal()] = 49;
        } catch (NoSuchFieldError e49) {
            CatcherTrace.reportThrowable(e49, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.CHORUS.ordinal()] = 50;
        } catch (NoSuchFieldError e50) {
            CatcherTrace.reportThrowable(e50, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.OPEN_EMOJI_PANEL.ordinal()] = 51;
        } catch (NoSuchFieldError e51) {
            CatcherTrace.reportThrowable(e51, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicUpdateType.KARAOKE.ordinal()] = 52;
        } catch (NoSuchFieldError e52) {
            CatcherTrace.reportThrowable(e52, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[DynamicGetType.values().length];
        try {
            iArr2[DynamicGetType.LINKMIC.ordinal()] = 1;
        } catch (NoSuchFieldError e53) {
            CatcherTrace.reportThrowable(e53, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.SEAT.ordinal()] = 2;
        } catch (NoSuchFieldError e54) {
            CatcherTrace.reportThrowable(e54, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.FRAME_INFO.ordinal()] = 3;
        } catch (NoSuchFieldError e55) {
            CatcherTrace.reportThrowable(e55, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.PLAYMODE.ordinal()] = 4;
        } catch (NoSuchFieldError e56) {
            CatcherTrace.reportThrowable(e56, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.GET_DATA.ordinal()] = 5;
        } catch (NoSuchFieldError e57) {
            CatcherTrace.reportThrowable(e57, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.COMMON_GET_DATA.ordinal()] = 6;
        } catch (NoSuchFieldError e58) {
            CatcherTrace.reportThrowable(e58, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.DRESS.ordinal()] = 7;
        } catch (NoSuchFieldError e59) {
            CatcherTrace.reportThrowable(e59, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.ENTER_INFO.ordinal()] = 8;
        } catch (NoSuchFieldError e60) {
            CatcherTrace.reportThrowable(e60, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.ROOM.ordinal()] = 9;
        } catch (NoSuchFieldError e61) {
            CatcherTrace.reportThrowable(e61, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.LIVE_STREAM_DELAY_TIME.ordinal()] = 10;
        } catch (NoSuchFieldError e62) {
            CatcherTrace.reportThrowable(e62, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.CHANNEL_INFO.ordinal()] = 11;
        } catch (NoSuchFieldError e63) {
            CatcherTrace.reportThrowable(e63, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.TEAM_FIGHT.ordinal()] = 12;
        } catch (NoSuchFieldError e64) {
            CatcherTrace.reportThrowable(e64, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.CREATE_CHECK.ordinal()] = 13;
        } catch (NoSuchFieldError e65) {
            CatcherTrace.reportThrowable(e65, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.LINK_SERVICE.ordinal()] = 14;
        } catch (NoSuchFieldError e66) {
            CatcherTrace.reportThrowable(e66, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.SETTING_PANEL_CONFIG.ordinal()] = 15;
        } catch (NoSuchFieldError e67) {
            CatcherTrace.reportThrowable(e67, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.INTERACT_PANEL_CONFIG.ordinal()] = 16;
        } catch (NoSuchFieldError e68) {
            CatcherTrace.reportThrowable(e68, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.KTV_ORDER_INFO.ordinal()] = 17;
        } catch (NoSuchFieldError e69) {
            CatcherTrace.reportThrowable(e69, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.SUBTITLE.ordinal()] = 18;
        } catch (NoSuchFieldError e70) {
            CatcherTrace.reportThrowable(e70, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.AVATAR.ordinal()] = 19;
        } catch (NoSuchFieldError e71) {
            CatcherTrace.reportThrowable(e71, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.CHORUS.ordinal()] = 20;
        } catch (NoSuchFieldError e72) {
            CatcherTrace.reportThrowable(e72, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[DynamicGetType.KARAOKE.ordinal()] = 21;
        } catch (NoSuchFieldError e73) {
            CatcherTrace.reportThrowable(e73, "c.b.a.l.liv1.pla4.dyn.MultiLinkDynamicWidgetNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
