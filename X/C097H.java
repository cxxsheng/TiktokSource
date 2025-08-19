package X;

import com.bytedance.android.shopping.store.status.ECShopEmptyPageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.097H, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C097H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECShopEmptyPageType.values().length];
        try {
            iArr[ECShopEmptyPageType.CLASSIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sta12.ECShopEmptyStatusView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECShopEmptyPageType.SEARCH_RESULT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.sta12.ECShopEmptyStatusView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
