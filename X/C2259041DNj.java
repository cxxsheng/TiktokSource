package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;

/* renamed from: X.1DNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2259041DNj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseMusicDataModel.CurMusicFrom.values().length];
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Recommend.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$handleCollect$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Collection.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$handleCollect$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
