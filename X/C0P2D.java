package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P2D, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P2D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MixStreamType.values().length];
        try {
            iArr[MixStreamType.SERVER_MIX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.CommonStreamMixManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MixStreamType.RTC_CLIENT_MIX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.ba.rt.CommonStreamMixManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MixStreamType.CLIENT_MIX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.ba.rt.CommonStreamMixManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
