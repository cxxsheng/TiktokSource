package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.pdp.view.IconDisplayType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16Rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20817216Rj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IconDisplayType.values().length];
        try {
            iArr[IconDisplayType.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.GoodsHeaderView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
