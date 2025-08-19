package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.TASMVerifyType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UV1, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UV1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TASMVerifyType.values().length];
        try {
            iArr[TASMVerifyType.SIGN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.aspect.h.TASMFileHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
