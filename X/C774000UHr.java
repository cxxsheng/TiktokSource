package X;

import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774000UHr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardAnimState.State.values().length];
        try {
            iArr[CardAnimState.State.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.fra1.con5.CommonCardContext$registerCardCallback$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardAnimState.State.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.mes3.fra1.con5.CommonCardContext$registerCardCallback$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
