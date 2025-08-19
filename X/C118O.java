package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;

/* renamed from: X.118O, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C118O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MateObdListVM.NetworkState.values().length];
        try {
            iArr[MateObdListVM.NetworkState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MateObdListVM.NetworkState.PARTLY_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MateObdListVM.NetworkState.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MateObdListVM.NetworkState.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
