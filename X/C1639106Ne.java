package X;

import com.bytedance.android.livesdk.microom.api.GrabOnOffStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1639106Ne {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GrabOnOffStatus.values().length];
        try {
            iArr[GrabOnOffStatus.OPEN_ON_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mic1.di.OChannelGrabMicShowDialog$initClickListener$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GrabOnOffStatus.CLOSE_ON_OFF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.mic1.di.OChannelGrabMicShowDialog$initClickListener$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
