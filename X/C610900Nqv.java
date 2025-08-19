package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C610900Nqv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowProductCategoryVODeprecated.CategoryType.values().length];
        try {
            iArr[WindowProductCategoryVODeprecated.CategoryType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.tab.ent1.WindowProductCategoryVODeprecated$Category$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowProductCategoryVODeprecated.CategoryType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.rep.tab.ent1.WindowProductCategoryVODeprecated$Category$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
