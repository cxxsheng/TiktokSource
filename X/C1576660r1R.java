package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0r1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1576660r1R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ContainerType.values().length];
        try {
            iArr[ContainerType.PublicScreen.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.man.ChatChannelGreetingManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ContainerType.MultiTab.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.cha71.man.ChatChannelGreetingManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
