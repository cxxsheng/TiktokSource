package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;

/* renamed from: X.1Ce6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2239391Ce6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchMusicDataModel.LoadingState.values().length];
        try {
            iArr[SearchMusicDataModel.LoadingState.None.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.SearchMusicFragment$model$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchMusicDataModel.LoadingState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.fra.SearchMusicFragment$model$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchMusicDataModel.LoadingState.Loading.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cho.fra.SearchMusicFragment$model$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchMusicDataModel.LoadingState.Empty.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cho.fra.SearchMusicFragment$model$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
