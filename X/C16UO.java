package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager;

/* renamed from: X.16UO, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16UO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GoodsLynxTimingApiManager.FLAG.values().length];
        try {
            iArr[GoodsLynxTimingApiManager.FLAG.PRELOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.op.GoodsLynxTimingApiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GoodsLynxTimingApiManager.FLAG.DEFAULT_VIEW_RENDER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tra16.goo.op.GoodsLynxTimingApiManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
