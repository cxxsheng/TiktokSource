package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.update.Op;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UMD, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Op.values().length];
        try {
            iArr[Op.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.co.DitoFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
