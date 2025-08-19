package X;

import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NU2, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NU2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLayoutTypes.values().length];
        try {
            iArr[WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.tab.ent1.WindowLayoutType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.rep.tab.ent1.WindowLayoutType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
