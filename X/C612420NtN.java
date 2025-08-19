package X;

import com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C612420NtN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowSearchBasePresenter.SearchMode.values().length];
        try {
            iArr[WindowSearchBasePresenter.SearchMode.HISTORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.pre.WindowSearchBasePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
