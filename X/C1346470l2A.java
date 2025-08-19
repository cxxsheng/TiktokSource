package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;

/* renamed from: X.0l2A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1346470l2A {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MemoriesPlaceHolderView.StatusType.values().length];
        try {
            iArr[MemoriesPlaceHolderView.StatusType.EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.dat.MemoriesPlaceHolderView$initView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MemoriesPlaceHolderView.StatusType.NET_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.com3.dat.MemoriesPlaceHolderView$initView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
