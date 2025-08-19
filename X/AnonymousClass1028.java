package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;

/* renamed from: X.1028, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1028 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FavoritesMaintainAction.values().length];
        try {
            iArr[FavoritesMaintainAction.CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.api.FavoritesFolderApi$longPressFavorites$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
