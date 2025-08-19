package X;

import com.bytedance.android.livesdk.revenue.service.livecore.ICharacterEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P67, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P67 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICharacterEnumParam.values().length];
        try {
            iArr[ICharacterEnumParam.ANCHOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainCharacter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICharacterEnumParam.GUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainCharacter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
