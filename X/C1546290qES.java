package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0qES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1546290qES {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IHybridComponent.HybridType.values().length];
        try {
            iArr[IHybridComponent.HybridType.H5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.hy.im.com3.BaseCommonHybridComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IHybridComponent.HybridType.LYNX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev1.pla.hy.im.com3.BaseCommonHybridComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
