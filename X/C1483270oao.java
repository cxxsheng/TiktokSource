package X;

import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1483270oao {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILatchService.PrefetchStrategy.values().length];
        try {
            iArr[ILatchService.PrefetchStrategy.Prefetch.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.Annie$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
