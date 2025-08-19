package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;

/* renamed from: X.1FkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2319771FkS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PluginStateRegistry.PhaseState.values().length];
        try {
            iArr[PluginStateRegistry.PhaseState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry$PluginLifeCycle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PluginStateRegistry.PhaseState.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.tra2.PluginStateRegistry$PluginLifeCycle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PluginStateRegistry.PhaseState.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.plu.tra2.PluginStateRegistry$PluginLifeCycle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
