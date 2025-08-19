package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.commonui.feed.QueryType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ExR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C385620ExR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QueryType.values().length];
        try {
            iArr[QueryType.LOAD_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.com175.f.vm.FlexListViewModel$listenResult$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueryType.INITIAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.com175.f.vm.FlexListViewModel$listenResult$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueryType.REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.km.l.com175.f.vm.FlexListViewModel$listenResult$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueryType.IDLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.km.l.com175.f.vm.FlexListViewModel$listenResult$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
