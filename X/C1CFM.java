package X;

import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1CFM, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1CFM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JoinConversationCallback.Type.values().length];
        try {
            iArr[JoinConversationCallback.Type.REQUEST_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JoinConversationCallback.Type.GROUP_FULL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JoinConversationCallback.Type.JUMP_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JoinConversationCallback.Type.NOT_AUTHENTICATE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JoinConversationCallback.Type.INTERNAL_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JoinConversationCallback.Type.APPLY_FAIL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.se.cp.ha.i.JoinAwemeConversationApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
