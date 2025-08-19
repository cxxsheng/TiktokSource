package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0yfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1870740yfl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TempoUnit.Unit.values().length];
        try {
            iArr[TempoUnit.Unit.PERCENTAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.yoga.ext2.AttrKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.PX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.yoga.ext2.AttrKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TempoUnit.Unit.PPX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.yoga.ext2.AttrKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
