package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ylD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1874120ylD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VMRuntimeInstanceImpl.ItemType.values().length];
        try {
            iArr[VMRuntimeInstanceImpl.ItemType.METHOD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.vmruntime.im.VMRuntimeInstanceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VMRuntimeInstanceImpl.ItemType.MSG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.vmruntime.im.VMRuntimeInstanceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
