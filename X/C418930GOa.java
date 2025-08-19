package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AILoraScene;

/* renamed from: X.0GOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C418930GOa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AILoraScene.values().length];
        try {
            iArr[AILoraScene.AILoraModel.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$mobState$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AILoraScene.AILoraStyle.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$mobState$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
