package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.widget.TempoUnit;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1872450yiW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TempoUnit.Unit.values().length];
        try {
            iArr[TempoUnit.Unit.PX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.ani1.AnimationParser$parse$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.PERCENTAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.v.ani1.AnimationParser$parse$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.VW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.v.ani1.AnimationParser$parse$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
