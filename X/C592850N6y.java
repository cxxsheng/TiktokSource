package X;

import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0N6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C592850N6y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SourceType.values().length];
        try {
            iArr[SourceType.SWITCH_APP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.com3.ECMTHybridPageAnnieComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SourceType.SWITCH_BOTTOM_TAB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.com3.ECMTHybridPageAnnieComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SourceType.SWITCH_TOP_TAB_TAP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.com3.ECMTHybridPageAnnieComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SourceType.SWITCH_TOP_TAB_SLIDE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.com3.ECMTHybridPageAnnieComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
