package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction;

/* renamed from: X.0QiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C681940QiD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniEnterAlbumAction.BuzScene.values().length];
        try {
            iArr[InfiniEnterAlbumAction.BuzScene.NoLimit.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.thu.w.jumpalbum.InfiniEnterAlbumAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniEnterAlbumAction.BuzScene.Photos.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.thu.w.jumpalbum.InfiniEnterAlbumAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
