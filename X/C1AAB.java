package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;

/* renamed from: X.1AAB, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CacheType.values().length];
        try {
            iArr[CacheType.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.inn1.man.InnerCacheManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CacheType.Horizontal.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.inn1.man.InnerCacheManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
