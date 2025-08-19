package X;

import com.bytedance.android.ec.window.base.search.datasource.WindowLoadEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NTC, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NTC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLoadEvent.values().length];
        try {
            iArr[WindowLoadEvent.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sea.dat3.WindowSearchProductListDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadEvent.RECOMMEND_ON_NO_RESULT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sea.dat3.WindowSearchProductListDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadEvent.RECOMMEND_ON_LESS_RESULT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.wi.ba.sea.dat3.WindowSearchProductListDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
