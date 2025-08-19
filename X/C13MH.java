package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor;

/* renamed from: X.13MH, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C13MH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IADPlayTimePredictor.TriggerType.values().length];
        LIZ = iArr;
        try {
            iArr[IADPlayTimePredictor.TriggerType.Preload.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim21.ADPlayTimePredictor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IADPlayTimePredictor.TriggerType.Play.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.sim21.ADPlayTimePredictor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
