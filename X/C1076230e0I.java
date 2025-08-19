package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0e0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1076230e0I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChainLifecycleOwner.Scope.values().length];
        try {
            iArr[ChainLifecycleOwner.Scope.FRAGMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.qcomponent.lif.OwnerViewModelLazy$ensureInit$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChainLifecycleOwner.Scope.ACTIVITY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.qcomponent.lif.OwnerViewModelLazy$ensureInit$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChainLifecycleOwner.Scope.V_HOLDER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.qcomponent.lif.OwnerViewModelLazy$ensureInit$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
