package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;

/* renamed from: X.0ktw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1341370ktw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAwemeCollectEventDispatcher.CollectEventReason.values().length];
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.COLLECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.COLLECT_SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.COLLECT_FAIL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT_FAIL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pla.col.imp30.aw.AwemeCollectEventManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
