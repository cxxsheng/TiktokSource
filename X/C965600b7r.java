package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0b7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C965600b7r {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KLiveDataLifeCycleValue.values().length];
        try {
            iArr[KLiveDataLifeCycleValue.Active.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.klivedataflow.KLiveDataLifeCycle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KLiveDataLifeCycleValue.Destroy.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.klivedataflow.KLiveDataLifeCycle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
