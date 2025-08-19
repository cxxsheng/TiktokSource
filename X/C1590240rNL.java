package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rNL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1590240rNL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PSMessageAction.values().length];
        try {
            iArr[PSMessageAction.SYSTEM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.str.waitbuffer.MultiActionAndPriorityMessageBuffer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PSMessageAction.BASIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.pub.str.waitbuffer.MultiActionAndPriorityMessageBuffer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PSMessageAction.BUSINESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.pub.str.waitbuffer.MultiActionAndPriorityMessageBuffer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
