package X;

import com.bytedance.android.live.effect.avadjust.AvAdjustTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1437500nOz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AvAdjustTemplate.AvAdjustContentType.values().length];
        try {
            iArr[AvAdjustTemplate.AvAdjustContentType.COLOR_ADJUST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ava3.LiveAVAdjustFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AvAdjustTemplate.AvAdjustContentType.LENS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.ava3.LiveAVAdjustFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
