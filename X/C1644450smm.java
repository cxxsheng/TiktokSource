package X;

import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0smm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1644450smm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SendGiftStrategy.values().length];
        try {
            iArr[SendGiftStrategy.REQUEST_AFTER_RESPONSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.sen11.GiftTransaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
