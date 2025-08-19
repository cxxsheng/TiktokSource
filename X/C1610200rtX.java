package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.PublicScreenFeatureLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1610200rtX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublicScreenFeatureLevel.values().length];
        try {
            iArr[PublicScreenFeatureLevel.LEVEL_ONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.v3.str.PublicScreenDegradeStrategyV3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
