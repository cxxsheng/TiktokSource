package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardRequestType;

/* renamed from: X.0UI7, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KeyboardRequestType.values().length];
        try {
            iArr[KeyboardRequestType.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ke.str.SearchInputBoxCursorStrategy$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KeyboardRequestType.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com3.ke.str.SearchInputBoxCursorStrategy$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
