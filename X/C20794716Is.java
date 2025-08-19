package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.view.mall.model.SelectorType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20794716Is {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SelectorType.values().length];
        try {
            iArr[SelectorType.FLOOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$filter$2$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.CATEGORY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$filter$2$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.SORT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.p.v.ma.v.PoiMallFilterDitoView$filter$2$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
