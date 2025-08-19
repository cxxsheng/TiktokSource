package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.multi.rpc.annotation.SerializeType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1G8N, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1G8N {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SerializeType.values().length];
        try {
            iArr[SerializeType.JSON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.mul11.rpc.co.pro15.SerializeRequest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SerializeType.PB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mul11.rpc.co.pro15.SerializeRequest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SerializeType.FORM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.mul11.rpc.co.pro15.SerializeRequest$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
