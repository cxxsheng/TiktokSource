package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;

/* renamed from: X.1DMY, reason: invalid class name */
/* loaded from: classes44.dex */
public /* synthetic */ class C1DMY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseMusicDataModel.SearchState.values().length];
        try {
            iArr[ChooseMusicDataModel.SearchState.SearchIntermediateHistoryState.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.SearchMusicIntermediateView$setChooseMusicDataModel$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
