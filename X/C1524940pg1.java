package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1524940pg1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResourceFrom.values().length];
        try {
            iArr[ResourceFrom.CDN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.sec10.ArgusLynxDelegateAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResourceFrom.GECKO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.sec10.ArgusLynxDelegateAdapterKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
