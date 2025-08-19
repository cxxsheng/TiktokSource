package X;

import com.bytedance.android.livesdk.revenue.condition.RevConditionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIH, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevConditionType.values().length];
        try {
            iArr[RevConditionType.SHOW_GIFT_EFFECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.condition.IRevConditionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
