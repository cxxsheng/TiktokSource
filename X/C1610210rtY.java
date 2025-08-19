package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.PortraitDanmakuFeatureLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1610210rtY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PortraitDanmakuFeatureLevel.values().length];
        try {
            iArr[PortraitDanmakuFeatureLevel.LEVEL_ONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.v3.str.PortraitDanmakuDegradeStrategyV3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
