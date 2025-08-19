package X;

import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1949607db {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProbeState.values().length];
        try {
            iArr[ProbeState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ProbeItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProbeState.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.ProbeItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
