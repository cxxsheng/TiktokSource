package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ogq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1487010ogq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LaunchMode.values().length];
        try {
            iArr[LaunchMode.REMOVE_SAME_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.uti.AnnieXContainerManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
