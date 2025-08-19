package X;

import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0C2M, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0C2M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinkApi.UpdateMcAction.values().length];
        try {
            iArr[LinkApi.UpdateMcAction.SET_KTV_HOST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.em.pa.InteractEmojiPanelPresenter$updateMcStatus$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinkApi.UpdateMcAction.UNSET_KTV_HOST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.voi1.em.pa.InteractEmojiPanelPresenter$updateMcStatus$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
