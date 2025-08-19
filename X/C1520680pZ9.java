package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;

/* renamed from: X.0pZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1520680pZ9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthPriority.values().length];
        try {
            iArr[AuthPriority.HIGH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pro12.aut.XBridgeAuthManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
