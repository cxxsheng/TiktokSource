package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel;

/* renamed from: X.1DN7, reason: invalid class name */
/* loaded from: classes44.dex */
public /* synthetic */ class C1DN7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LyricChooseMusicDataModel.CurMusicFrom.values().length];
        try {
            iArr[LyricChooseMusicDataModel.CurMusicFrom.Recommend.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.LyricChooseMusicFragment$handleCollect$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
