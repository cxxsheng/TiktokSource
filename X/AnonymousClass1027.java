package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;

/* renamed from: X.1027, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1027 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FavoritesMaintainAction.values().length];
        try {
            iArr[FavoritesMaintainAction.CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.api.FavoritesFolderApi$maintainFavorites$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FavoritesMaintainAction.REMOVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.api.FavoritesFolderApi$maintainFavorites$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FavoritesMaintainAction.MODIFY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fav1.api.FavoritesFolderApi$maintainFavorites$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
