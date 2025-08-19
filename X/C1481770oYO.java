package X;

import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1481770oYO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseHybridParamVo.HybridType.values().length];
        try {
            iArr[BaseHybridParamVo.HybridType.H5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.ba.BaseBannerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseHybridParamVo.HybridType.LYNX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.act.ban.ba.BaseBannerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
