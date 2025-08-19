package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameCPConnectionState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11KA, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C11KA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameCPConnectionState.values().length];
        try {
            iArr[GameCPConnectionState.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.GamePromoteManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
