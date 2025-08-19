package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;

/* renamed from: X.1CmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2244401CmB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchMusicDataModel.ListDataType.values().length];
        try {
            iArr[SearchMusicDataModel.ListDataType.Result.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.SearchMusicFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
