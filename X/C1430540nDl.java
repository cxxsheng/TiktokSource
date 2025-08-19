package X;

import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1430540nDl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractTool.InteractionPluginType.values().length];
        try {
            iArr[InteractTool.InteractionPluginType.Effect.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.InteractToolInfoUploadServiceWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
