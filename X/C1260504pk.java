package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.net.NetworkState;

/* renamed from: X.04pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final /* synthetic */ class C1260504pk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetworkState.values().length];
        try {
            iArr[NetworkState.NOT_AVAILABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ne.NetworkStateDescUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NetworkState.FAKE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.ne.NetworkStateDescUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
