package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C903250ZOu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SizeMode.values().length];
        try {
            iArr[SizeMode.AUTO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.PortraitLayoutCalculator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SizeMode.FIXED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.gamestickerv2.PortraitLayoutCalculator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
