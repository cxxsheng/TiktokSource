package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditEvent;

/* renamed from: X.0TzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C769130TzY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlotEditEvent.values().length];
        try {
            iArr[SlotEditEvent.ENTER_EDIT_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mem1.MemoriesEditComponent$onCreate$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotEditEvent.CANCEL_EDIT_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.mem1.MemoriesEditComponent$onCreate$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotEditEvent.CANCEL_POPUP_CLICK_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.mem1.MemoriesEditComponent$onCreate$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotEditEvent.CANCEL_POPUP_CLICK_SURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.mem1.MemoriesEditComponent$onCreate$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlotEditEvent.CANCEL_POPUP_SHOW.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.mem1.MemoriesEditComponent$onCreate$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
