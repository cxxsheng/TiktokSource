package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;

/* renamed from: X.1HTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2362551HTm {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ToolsSeekBarState.State.values().length];
        try {
            iArr[ToolsSeekBarState.State.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ToolsSeekBarState.State.ACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ToolsSeekBarState.State.DRAGGING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ToolsSeekBarState.State.EXPAND.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ToolsSeekBarState.Action.values().length];
        try {
            iArr2[ToolsSeekBarState.Action.VIDEO_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.DRAG.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.RELEASE.ordinal()] = 5;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.TIMEOUT.ordinal()] = 6;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.RENDER_FIRST.ordinal()] = 7;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.SEARCH_SEEK.ordinal()] = 8;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.LONG_PRESS.ordinal()] = 9;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ToolsSeekBarState.Action.RELEASE_LONG_PRESS.ordinal()] = 10;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.t.see.ToolsSeekBarState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
