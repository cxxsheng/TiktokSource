package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;

/* renamed from: X.1CyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2251921CyJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchMusicDataModel.LoadMoreState.values().length];
        try {
            iArr[SearchMusicDataModel.LoadMoreState.None.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.SearchMusicFragment$initViewModel$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchMusicDataModel.LoadMoreState.Empty.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.fra.SearchMusicFragment$initViewModel$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchMusicDataModel.LoadMoreState.Loading.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cho.fra.SearchMusicFragment$initViewModel$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
