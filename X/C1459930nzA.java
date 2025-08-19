package X;

import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1459930nzA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MiniAppPluginContext.StopType.values().length];
        try {
            iArr[MiniAppPluginContext.StopType.ON_APP_EXIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.con5.MiniAppPluginContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
