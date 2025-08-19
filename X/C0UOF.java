package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UOF, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StrangerQueryType.values().length];
        try {
            iArr[StrangerQueryType.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.str3.StrangerListModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StrangerQueryType.STRANGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.str3.StrangerListModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StrangerQueryType.GARBAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.str3.StrangerListModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
