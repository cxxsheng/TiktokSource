package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C608600NnD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLayoutType.values().length];
        try {
            iArr[WindowLayoutType.SINGLECOLUMN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.pro14.pre.pla5.ECWindowPlayableProductCardGroupPresenter$adapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
