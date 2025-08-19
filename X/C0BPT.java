package X;

import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BPT, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BPT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Contants$InflowType.values().length];
        try {
            iArr[Contants$InflowType.MIXED_INFLOW_PRODUCT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ent53.ProductCardAbilityComment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Contants$InflowType.INFEED_PRODUCT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ent53.ProductCardAbilityComment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
