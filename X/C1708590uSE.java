package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.SwitchType;

/* renamed from: X.0uSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1708590uSE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SwitchType.values().length];
        try {
            iArr[SwitchType.DISABLE_ADV.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingSwitchGroup$bindData$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SwitchType.DISABLE_HUFEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingSwitchGroup$bindData$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
