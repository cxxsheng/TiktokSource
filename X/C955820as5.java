package X;

import com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0as5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C955820as5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfilePreviewEvent.EventType.values().length];
        try {
            iArr[ProfilePreviewEvent.EventType.EnterStart.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.con2.v2.biz.ani6.Mp4EnhancedEnterPlayer$listenProfilePreviewEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfilePreviewEvent.EventType.ExitEnd.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.ent10.con2.v2.biz.ani6.Mp4EnhancedEnterPlayer$listenProfilePreviewEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
