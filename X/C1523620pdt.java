package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.strategy.provider.client.PrefetchType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1523620pdt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrefetchType.values().length];
        try {
            iArr[PrefetchType.PrefetchV2.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.cli.PrefetchStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrefetchType.Latch.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.str.pro4.cli.PrefetchStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
