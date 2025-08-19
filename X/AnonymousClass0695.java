package X;

import com.bytedance.android.livesdkapi.feed.arch.PreViewRoomControllerLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0695, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class AnonymousClass0695 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreViewRoomControllerLifeCycle.values().length];
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_START_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_BIND_START.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_INJECT_HANDLE_FUN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_BIND_END.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_SELECT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_UN_SELECT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_UN_BIND.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_BEHAVIOR_LOAD.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_WIDGET_LOADED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_BEHAVIOR_UN_LOAD.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreViewRoomControllerLifeCycle.CLEAR_ROOM_CONTROLLER.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.li.mergecomponents.roomcontroller.PreviewRoomControllerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
