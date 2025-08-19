package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.listen.v2.module.root.RootType;

/* renamed from: X.0l5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1348560l5X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RootType.values().length];
        try {
            iArr[RootType.COMMON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.mod.sub.LAFavouriteModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RootType.COMPILATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lis1.v2.mod.sub.LAFavouriteModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RootType.MUSIC_CARD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lis1.v2.mod.sub.LAFavouriteModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
