package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;

/* renamed from: X.0MAE, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MAE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonUiState.values().length];
        try {
            iArr[CommonUiState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.the.ada.ThemeTabAdapter$ThemeTabContentViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonUiState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.dyl1.the.ada.ThemeTabAdapter$ThemeTabContentViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
