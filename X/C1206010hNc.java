package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;

/* renamed from: X.0hNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1206010hNc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QueryBindingStateViewModel.BindStat.values().length];
        try {
            iArr[QueryBindingStateViewModel.BindStat.ON_BIND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.v2.pre.QueryImageStatePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
