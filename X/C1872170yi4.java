package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.span.VerticalAlignEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yi4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1872170yi4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VerticalAlignEnum.values().length];
        try {
            iArr[VerticalAlignEnum.TEXT_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.spa.NetworkImageSpan$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalAlignEnum.TEXT_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.v.spa.NetworkImageSpan$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalAlignEnum.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.v.spa.NetworkImageSpan$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalAlignEnum.BASELINE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.tempo2.v.spa.NetworkImageSpan$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
