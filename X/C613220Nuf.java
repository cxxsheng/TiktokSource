package X;

import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C613220Nuf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ControllerState.values().length];
        try {
            iArr[ControllerState.ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.hol.el.pre.ECWindowInnerFlowVideoElementPresenter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ControllerState.DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.inn5.hol.el.pre.ECWindowInnerFlowVideoElementPresenter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
