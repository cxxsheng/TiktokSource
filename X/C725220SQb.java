package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType;

/* renamed from: X.0SQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C725220SQb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ADVEditorEffectApplyType.values().length];
        try {
            iArr[ADVEditorEffectApplyType.PERSONAL_EFFECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.ef.mob.ADVEditorEffectPanelMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorEffectApplyType.GRAPHIC_EFFECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.ef.mob.ADVEditorEffectPanelMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
