package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.PanelStatus;

/* renamed from: X.0SRT, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SRT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PanelStatus.values().length];
        try {
            iArr[PanelStatus.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.logiccomponent.ADVEditorEffectLogicComponent$onCreate$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
