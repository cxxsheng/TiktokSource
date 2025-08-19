package X;

import com.bytedance.android.livesdk.revenue.service.livecore.ITypeEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P6M, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P6M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITypeEnumParam.values().length];
        try {
            iArr[ITypeEnumParam.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITypeEnumParam.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
