package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.NextStepType;

/* renamed from: X.0Rr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C712950Rr8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NextStepType.values().length];
        try {
            iArr[NextStepType.NORMAL_PUBLISH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.skipextractcover.SkipExtractCoverLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
