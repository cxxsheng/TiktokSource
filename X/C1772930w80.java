package X;

import com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0w80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1772930w80 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NotesMomentTextComponent.Companion.NotesKeyboardStatus.values().length];
        try {
            iArr[NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_POP_UP_DUE_TO_CLICKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.not8.NotesMomentTextComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_AUTO_POP_UP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.not8.NotesMomentTextComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_POPPED_UP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.all1.t.now.cam1.not8.NotesMomentTextComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_HIDDEN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.all1.t.now.cam1.not8.NotesMomentTextComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
