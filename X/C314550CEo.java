package X;

import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C314550CEo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinkScreenCastType.values().length];
        try {
            iArr[LinkScreenCastType.CAST_TYPE_GAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin9.LinkCastOuterApiAdapter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinkScreenCastType.CAST_TYPE_MINI_APP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.lin9.LinkCastOuterApiAdapter$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
