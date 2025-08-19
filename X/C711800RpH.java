package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;

/* renamed from: X.0RpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C711800RpH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniScenario.values().length];
        try {
            iArr[InfiniScenario.MEMORIES_PLAYER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.InfiniBusinessDataParseKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
