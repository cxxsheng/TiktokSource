package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardAnimState;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;

/* renamed from: X.0UIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774260UIr {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[KeyboardAnimState.values().length];
        try {
            iArr[KeyboardAnimState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ke.SearchKeyboardComponent$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KeyboardAnimState.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com3.ke.SearchKeyboardComponent$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[KeyboardState.values().length];
        try {
            iArr2[KeyboardState.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com3.ke.SearchKeyboardComponent$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[KeyboardState.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.com3.ke.SearchKeyboardComponent$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
