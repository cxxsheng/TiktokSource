package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1870750yfm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TempoUnit.Unit.values().length];
        try {
            iArr[TempoUnit.Unit.PX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.dra3.RadialGradientDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.PPX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.v.dra3.RadialGradientDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.PERCENTAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.v.dra3.RadialGradientDrawer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
