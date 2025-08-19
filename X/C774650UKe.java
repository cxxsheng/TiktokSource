package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.following.ui.moreOption.factory.ItemFactoryType;

/* renamed from: X.0UKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774650UKe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ItemFactoryType.values().length];
        try {
            iArr[ItemFactoryType.CardItemFactory.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.fac.ItemFactoryInstance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemFactoryType.ListItemFactory.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fol.ui.mor4.fac.ItemFactoryInstance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemFactoryType.PopupItemFactory.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fol.ui.mor4.fac.ItemFactoryInstance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
