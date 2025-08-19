package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;

/* renamed from: X.0GQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C419530GQi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EditorHelperStatus.values().length];
        try {
            iArr[EditorHelperStatus.GENERATE_RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EditorHelperStatus.OPT_RUNNING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
