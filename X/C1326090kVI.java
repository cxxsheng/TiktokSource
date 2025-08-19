package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;

/* renamed from: X.0kVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1326090kVI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeListCategoryStub.values().length];
        try {
            iArr[AwemeListCategoryStub.FavoriteMy.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.favoriteawemedialog.MyFavoriteAwemeFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListCategoryStub.PublishMine.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.favoriteawemedialog.MyFavoriteAwemeFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
