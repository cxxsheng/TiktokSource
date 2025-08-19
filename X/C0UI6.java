package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardAnimState;

/* renamed from: X.0UI6, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KeyboardAnimState.values().length];
        try {
            iArr[KeyboardAnimState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ke.str.KeyboardAnimSpeedStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KeyboardAnimState.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com3.ke.str.KeyboardAnimSpeedStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
