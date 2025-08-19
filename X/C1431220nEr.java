package X;

import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1431220nEr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PluginType.values().length];
        try {
            iArr[PluginType.MINI_APP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.OpenPlatformMiniAppDebugger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
