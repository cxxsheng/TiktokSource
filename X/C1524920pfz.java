package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.params.ArgusResourceFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524920pfz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ArgusResourceFrom.values().length];
        try {
            iArr[ArgusResourceFrom.CDN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.sec10.HybridSecureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ArgusResourceFrom.GECKO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.sec10.HybridSecureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
