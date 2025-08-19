package X;

import com.bytedance.android.shopping.api.mall.MallLoadMoreStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0N6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C592680N6h {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MallLoadMoreStatus.values().length];
        try {
            iArr[MallLoadMoreStatus.START_LOAD_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.com3.MallFollowRefreshComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MallLoadMoreStatus.FINISH_LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.com3.MallFollowRefreshComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MallLoadMoreStatus.NO_MORE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.fo.com3.MallFollowRefreshComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
