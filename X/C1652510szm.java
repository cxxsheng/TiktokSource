package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicLabelStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0szm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1652510szm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TopicLabelStatus.values().length];
        try {
            iArr[TopicLabelStatus.ARROW_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftTabViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopicLabelStatus.ARROW_UP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftTabViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TopicLabelStatus.ARROW_GONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftTabViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
