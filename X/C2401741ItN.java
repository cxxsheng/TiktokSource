package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;

/* renamed from: X.1ItN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2401741ItN {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LegacyWindowPreviewApi.PackFrom.values().length];
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.DEBUG_TEXT_COMPILE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.INIT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.WINDOW_SETTLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PAGE_SELECTED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PAGE_SELECTED_MANUAL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PLAYER_START.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PLAYER_END.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PLAY_MUSIC.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UPDATE_MUSIC.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.MUSIC_BEATS_AUTO.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.MUSIC_BEATS_SWITCH.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.THUMB_CLICK.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_START.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_END.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.THUMB_SWAP_DELETE.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.THUMB_ALBUM_START.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PROGRESS_BAR_CLICK.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.SAVE_LOCAL.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.BACK_FROM_PUBLISH.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UPDATE_PACKS.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.TRIM_CLICK.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_ADD.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_SWAP.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_DELETE.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_SWITCH.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_CANCEL.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.CLIP_REPLACE.ordinal()] = 28;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP.ordinal()] = 29;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD.ordinal()] = 30;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK.ordinal()] = 31;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE.ordinal()] = 32;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_SWAP.ordinal()] = 33;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP_MOVE.ordinal()] = 34;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.ADVANCE_EDITOR.ordinal()] = 35;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.INFINI_TEMPLATE_CHANGE_PACK.ordinal()] = 36;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AI_IMAGE_EXPAND.ordinal()] = 37;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.COVER_CHANGE.ordinal()] = 38;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.PIXEL_MULTI_TEMPLATE_PACK_ADD.ordinal()] = 39;
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK.ordinal()] = 40;
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE.ordinal()] = 41;
        } catch (NoSuchFieldError e41) {
            CatcherTrace.reportThrowable(e41, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.TEXT_TO_IMAGE.ordinal()] = 42;
        } catch (NoSuchFieldError e42) {
            CatcherTrace.reportThrowable(e42, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AIGC_SYNC_UPDATE.ordinal()] = 43;
        } catch (NoSuchFieldError e43) {
            CatcherTrace.reportThrowable(e43, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AI_ERASE.ordinal()] = 44;
        } catch (NoSuchFieldError e44) {
            CatcherTrace.reportThrowable(e44, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AI_ENHANCE.ordinal()] = 45;
        } catch (NoSuchFieldError e45) {
            CatcherTrace.reportThrowable(e45, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AIGC_UNIFY_ASYNC_UPDATE.ordinal()] = 46;
        } catch (NoSuchFieldError e46) {
            CatcherTrace.reportThrowable(e46, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.TAKE_PHOTO_HD.ordinal()] = 47;
        } catch (NoSuchFieldError e47) {
            CatcherTrace.reportThrowable(e47, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.EFFECT_SLIDES_AUTO.ordinal()] = 48;
        } catch (NoSuchFieldError e48) {
            CatcherTrace.reportThrowable(e48, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP.ordinal()] = 49;
        } catch (NoSuchFieldError e49) {
            CatcherTrace.reportThrowable(e49, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.MEMORIES_PLAYER.ordinal()] = 50;
        } catch (NoSuchFieldError e50) {
            CatcherTrace.reportThrowable(e50, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.NATIVE_TEXT_TEMPLATE_CHANGE.ordinal()] = 51;
        } catch (NoSuchFieldError e51) {
            CatcherTrace.reportThrowable(e51, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LegacyWindowPreviewApi.PackFrom.AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP.ordinal()] = 52;
        } catch (NoSuchFieldError e52) {
            CatcherTrace.reportThrowable(e52, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[InfiniWindowsPreviewApi.PackFrom.values().length];
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError e53) {
            CatcherTrace.reportThrowable(e53, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.DEBUG_TEXT_COMPILE.ordinal()] = 2;
        } catch (NoSuchFieldError e54) {
            CatcherTrace.reportThrowable(e54, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.INIT.ordinal()] = 3;
        } catch (NoSuchFieldError e55) {
            CatcherTrace.reportThrowable(e55, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.WINDOW_SETTLE.ordinal()] = 4;
        } catch (NoSuchFieldError e56) {
            CatcherTrace.reportThrowable(e56, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED.ordinal()] = 5;
        } catch (NoSuchFieldError e57) {
            CatcherTrace.reportThrowable(e57, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PAGE_SELECTED_MANUAL.ordinal()] = 6;
        } catch (NoSuchFieldError e58) {
            CatcherTrace.reportThrowable(e58, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PLAYER_START.ordinal()] = 7;
        } catch (NoSuchFieldError e59) {
            CatcherTrace.reportThrowable(e59, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PLAYER_END.ordinal()] = 8;
        } catch (NoSuchFieldError e60) {
            CatcherTrace.reportThrowable(e60, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PLAY_MUSIC.ordinal()] = 9;
        } catch (NoSuchFieldError e61) {
            CatcherTrace.reportThrowable(e61, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UPDATE_MUSIC.ordinal()] = 10;
        } catch (NoSuchFieldError e62) {
            CatcherTrace.reportThrowable(e62, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_AUTO.ordinal()] = 11;
        } catch (NoSuchFieldError e63) {
            CatcherTrace.reportThrowable(e63, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.MUSIC_BEATS_SWITCH.ordinal()] = 12;
        } catch (NoSuchFieldError e64) {
            CatcherTrace.reportThrowable(e64, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.THUMB_CLICK.ordinal()] = 13;
        } catch (NoSuchFieldError e65) {
            CatcherTrace.reportThrowable(e65, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_START.ordinal()] = 14;
        } catch (NoSuchFieldError e66) {
            CatcherTrace.reportThrowable(e66, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END.ordinal()] = 15;
        } catch (NoSuchFieldError e67) {
            CatcherTrace.reportThrowable(e67, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_DELETE.ordinal()] = 16;
        } catch (NoSuchFieldError e68) {
            CatcherTrace.reportThrowable(e68, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START.ordinal()] = 17;
        } catch (NoSuchFieldError e69) {
            CatcherTrace.reportThrowable(e69, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PROGRESS_BAR_CLICK.ordinal()] = 18;
        } catch (NoSuchFieldError e70) {
            CatcherTrace.reportThrowable(e70, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.SAVE_LOCAL.ordinal()] = 19;
        } catch (NoSuchFieldError e71) {
            CatcherTrace.reportThrowable(e71, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.BACK_FROM_PUBLISH.ordinal()] = 20;
        } catch (NoSuchFieldError e72) {
            CatcherTrace.reportThrowable(e72, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UPDATE_PACKS.ordinal()] = 21;
        } catch (NoSuchFieldError e73) {
            CatcherTrace.reportThrowable(e73, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.TRIM_CLICK.ordinal()] = 22;
        } catch (NoSuchFieldError e74) {
            CatcherTrace.reportThrowable(e74, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_ADD.ordinal()] = 23;
        } catch (NoSuchFieldError e75) {
            CatcherTrace.reportThrowable(e75, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWAP.ordinal()] = 24;
        } catch (NoSuchFieldError e76) {
            CatcherTrace.reportThrowable(e76, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_DELETE.ordinal()] = 25;
        } catch (NoSuchFieldError e77) {
            CatcherTrace.reportThrowable(e77, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_SWITCH.ordinal()] = 26;
        } catch (NoSuchFieldError e78) {
            CatcherTrace.reportThrowable(e78, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_CANCEL.ordinal()] = 27;
        } catch (NoSuchFieldError e79) {
            CatcherTrace.reportThrowable(e79, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.CLIP_REPLACE.ordinal()] = 28;
        } catch (NoSuchFieldError e80) {
            CatcherTrace.reportThrowable(e80, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP.ordinal()] = 29;
        } catch (NoSuchFieldError e81) {
            CatcherTrace.reportThrowable(e81, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD.ordinal()] = 30;
        } catch (NoSuchFieldError e82) {
            CatcherTrace.reportThrowable(e82, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK.ordinal()] = 31;
        } catch (NoSuchFieldError e83) {
            CatcherTrace.reportThrowable(e83, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE.ordinal()] = 32;
        } catch (NoSuchFieldError e84) {
            CatcherTrace.reportThrowable(e84, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_SWAP.ordinal()] = 33;
        } catch (NoSuchFieldError e85) {
            CatcherTrace.reportThrowable(e85, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.UNIFY_EDITOR_MODIFY_CLIP_MOVE.ordinal()] = 34;
        } catch (NoSuchFieldError e86) {
            CatcherTrace.reportThrowable(e86, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.ADVANCE_EDITOR.ordinal()] = 35;
        } catch (NoSuchFieldError e87) {
            CatcherTrace.reportThrowable(e87, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.INFINI_TEMPLATE_CHANGE_PACK.ordinal()] = 36;
        } catch (NoSuchFieldError e88) {
            CatcherTrace.reportThrowable(e88, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AI_IMAGE_EXPAND.ordinal()] = 37;
        } catch (NoSuchFieldError e89) {
            CatcherTrace.reportThrowable(e89, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.COVER_CHANGE.ordinal()] = 38;
        } catch (NoSuchFieldError e90) {
            CatcherTrace.reportThrowable(e90, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.PIXEL_MULTI_TEMPLATE_PACK_ADD.ordinal()] = 39;
        } catch (NoSuchFieldError e91) {
            CatcherTrace.reportThrowable(e91, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK.ordinal()] = 40;
        } catch (NoSuchFieldError e92) {
            CatcherTrace.reportThrowable(e92, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE.ordinal()] = 41;
        } catch (NoSuchFieldError e93) {
            CatcherTrace.reportThrowable(e93, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.TEXT_TO_IMAGE.ordinal()] = 42;
        } catch (NoSuchFieldError e94) {
            CatcherTrace.reportThrowable(e94, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE.ordinal()] = 43;
        } catch (NoSuchFieldError e95) {
            CatcherTrace.reportThrowable(e95, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AI_ERASE.ordinal()] = 44;
        } catch (NoSuchFieldError e96) {
            CatcherTrace.reportThrowable(e96, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AI_ENHANCE.ordinal()] = 45;
        } catch (NoSuchFieldError e97) {
            CatcherTrace.reportThrowable(e97, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AIGC_UNIFY_ASYNC_UPDATE.ordinal()] = 46;
        } catch (NoSuchFieldError e98) {
            CatcherTrace.reportThrowable(e98, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.TAKE_PHOTO_HD.ordinal()] = 47;
        } catch (NoSuchFieldError e99) {
            CatcherTrace.reportThrowable(e99, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.EFFECT_SLIDES_AUTO.ordinal()] = 48;
        } catch (NoSuchFieldError e100) {
            CatcherTrace.reportThrowable(e100, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.NATIVE_TEXT_TEMPLATE_CHANGE.ordinal()] = 49;
        } catch (NoSuchFieldError e101) {
            CatcherTrace.reportThrowable(e101, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP.ordinal()] = 50;
        } catch (NoSuchFieldError e102) {
            CatcherTrace.reportThrowable(e102, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP.ordinal()] = 51;
        } catch (NoSuchFieldError e103) {
            CatcherTrace.reportThrowable(e103, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[InfiniWindowsPreviewApi.PackFrom.MEMORIES_PLAYER.ordinal()] = 52;
        } catch (NoSuchFieldError e104) {
            CatcherTrace.reportThrowable(e104, "c.s.a.u.aw.t.inf.co.wi.LegacyInfiniWindowsPreviewComponentHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
