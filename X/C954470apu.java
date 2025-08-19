package X;

import com.bytedance.android.live.profile.event.SpreadStateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0apu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C954470apu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SpreadStateType.values().length];
        try {
            iArr[SpreadStateType.Close.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.myl.ProfileSpreadMoreComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SpreadStateType.Open.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.ui.com3.des1.myl.ProfileSpreadMoreComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
