package X;

import com.bytedance.android.live.openplatform.api.model.event.ToolbarEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1470250oFo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ToolbarEvent.EventType.values().length];
        try {
            iArr[ToolbarEvent.EventType.ShowToolbarAnimation.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarOpenPlatformMiniAppBehavior$subscribeToolbarEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
