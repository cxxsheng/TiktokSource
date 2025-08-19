package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.view.mall.model.SelectorType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20794616Ir {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SelectorType.values().length];
        try {
            iArr[SelectorType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.FLOOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.CATEGORY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.SORT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
