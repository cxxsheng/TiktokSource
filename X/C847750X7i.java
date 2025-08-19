package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0X7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C847750X7i {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EzPagingLoadType.values().length];
        try {
            iArr[EzPagingLoadType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ezviewmodel.lis.EzListViewModel$paging$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EzPagingLoadType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ezviewmodel.lis.EzListViewModel$paging$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EzPagingLoadType.LOAD_LATEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.ezviewmodel.lis.EzListViewModel$paging$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
