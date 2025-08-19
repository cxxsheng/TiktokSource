package X;

import com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C612430NtO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShopSearchBasePresenter.SearchMode.values().length];
        try {
            iArr[ShopSearchBasePresenter.SearchMode.HISTORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ShopSearchBasePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
