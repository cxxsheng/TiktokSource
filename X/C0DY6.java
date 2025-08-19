package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.social.gif.GifScene;

/* renamed from: X.0DY6, reason: invalid class name */
/* loaded from: classes53.dex */
public /* synthetic */ class C0DY6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GifScene.values().length];
        try {
            iArr[GifScene.QUICK_GIF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.gif3.SearchGifViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GifScene.SEARCH_GIF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.gif3.SearchGifViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
