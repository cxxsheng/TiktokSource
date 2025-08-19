package X;

import com.bytedance.android.live.effect.utils.LiveAnchorBeautifyLogHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1436810nNs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveAnchorBeautifyLogHelper.Companion.UseTimeTriggerType.values().length];
        try {
            iArr[LiveAnchorBeautifyLogHelper.Companion.UseTimeTriggerType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ut.LiveAnchorBeautifyLogHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveAnchorBeautifyLogHelper.Companion.UseTimeTriggerType.CHANGE_VALUE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.ut.LiveAnchorBeautifyLogHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveAnchorBeautifyLogHelper.Companion.UseTimeTriggerType.REMOVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ef.ut.LiveAnchorBeautifyLogHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
