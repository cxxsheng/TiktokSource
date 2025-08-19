package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HQP, reason: invalid class name */
/* loaded from: classes3.dex */
public /* synthetic */ class C0HQP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetworkMethodEnum.values().length];
        LIZ = iArr;
        try {
            iArr[NetworkMethodEnum.GET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.n.im.RequestExecutorHandler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[NetworkMethodEnum.POST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.kite_device.n.im.RequestExecutorHandler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
