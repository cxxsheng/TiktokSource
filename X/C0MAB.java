package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;

/* renamed from: X.0MAB, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MAB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonUiState.values().length];
        try {
            iArr[CommonUiState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.AbstractSearchViewContainer$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonUiState.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.v.in.sea.AbstractSearchViewContainer$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonUiState.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.v.in.sea.AbstractSearchViewContainer$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
