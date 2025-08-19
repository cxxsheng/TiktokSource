package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20023813Gf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TransformType.values().length];
        try {
            iArr[TransformType.FEED_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.se.UniversalFeedRankService$createRankSceneConfig$config$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
