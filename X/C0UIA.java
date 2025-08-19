package X;

import com.aweme.im.platform.host.business.crossplatform.HunterPosition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIA, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HunterPosition.values().length];
        try {
            iArr[HunterPosition.GROUP_CHAINS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.cro1.IMHunterAbilityImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
