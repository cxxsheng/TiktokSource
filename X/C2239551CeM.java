package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;

/* renamed from: X.1CeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2239551CeM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseMusicDataModel.LoadingState.values().length];
        try {
            iArr[ChooseMusicDataModel.LoadingState.None.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$viewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.LoadingState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$viewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.LoadingState.Loading.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$viewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
