package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1541910q7O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ContainerType.values().length];
        try {
            iArr[ContainerType.ACTIVITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.BasePlayableRifle$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ContainerType.FRAGMENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla5.BasePlayableRifle$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
