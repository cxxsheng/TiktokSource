package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.ShowMobType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNU, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShowMobType.values().length];
        try {
            iArr[ShowMobType.END.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.MobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShowMobType.FAIL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.popviewmanager.MobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
