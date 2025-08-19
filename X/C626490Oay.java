package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.log.IHostInfoProvider;

/* renamed from: X.0Oay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C626490Oay {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IHostInfoProvider.InfoType.values().length];
        try {
            iArr[IHostInfoProvider.InfoType.COMMON_PARAMS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.LiveStream4$hostInfoProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IHostInfoProvider.InfoType.PERFORMANCE_PARAMS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pus1.LiveStream4$hostInfoProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
