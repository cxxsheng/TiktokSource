package X;

import com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C651270PZq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KtvRoomUserLabel.values().length];
        try {
            iArr[KtvRoomUserLabel.SINGER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.sea388.lay1.KtvRoomGuestMicSeatBasicLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvRoomUserLabel.ORDERED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ktv1.sea388.lay1.KtvRoomGuestMicSeatBasicLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvRoomUserLabel.NEXT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ktv.ktv1.sea388.lay1.KtvRoomGuestMicSeatBasicLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
