package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trade.goods.view.IconDisplayType;

/* renamed from: X.16Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20817316Rk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IconDisplayType.values().length];
        try {
            iArr[IconDisplayType.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.GoodsHeaderView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
