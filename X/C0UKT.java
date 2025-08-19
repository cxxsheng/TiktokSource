package X;

import com.bd.im.model.group.collect.CollectAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UKT, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UKT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CollectAction.values().length];
        try {
            iArr[CollectAction.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ImGroupServiceExtImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CollectAction.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.se.ImGroupServiceExtImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
