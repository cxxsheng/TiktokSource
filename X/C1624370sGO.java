package X;

import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1624370sGO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICardLifecycle$State.values().length];
        try {
            iArr[ICardLifecycle$State.Showed.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.bu.condition.CardShowIntervalTimeLimitCondition$interceptShow$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
