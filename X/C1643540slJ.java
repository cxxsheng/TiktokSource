package X;

import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0slJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1643540slJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReceiverType.values().length];
        try {
            iArr[ReceiverType.Anchor.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.gif54.GiftListFilterService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReceiverType.OtherAnchor.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.co.gif54.GiftListFilterService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
