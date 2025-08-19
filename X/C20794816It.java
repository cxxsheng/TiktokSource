package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.mall.model.SelectorType;

/* renamed from: X.16It, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20794816It {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SelectorType.values().length];
        try {
            iArr[SelectorType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.FLOOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.CATEGORY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SelectorType.SORT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.p.ma.v.PoiMallFilterDitoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
