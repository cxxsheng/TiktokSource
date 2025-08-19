package X;

import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UL1, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UL1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LittleWindowPos.values().length];
        try {
            iArr[LittleWindowPos.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayoutManager$BaseLayoutStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LittleWindowPos.LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayoutManager$BaseLayoutStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LittleWindowPos.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayoutManager$BaseLayoutStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LittleWindowPos.RIGHT_BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayoutManager$BaseLayoutStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LittleWindowPos.CUSTOM.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayoutManager$BaseLayoutStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
