package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;

/* renamed from: X.0yom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1876330yom {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GenericTemplateUIComponent.AutoUseTemplateStrategy.values().length];
        try {
            iArr[GenericTemplateUIComponent.AutoUseTemplateStrategy.ALWAYS_LANDING_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.gen13.pa.GenericTemplateUIComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GenericTemplateUIComponent.AutoUseTemplateStrategy.ALWAYS_LANDING_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.gen13.pa.GenericTemplateUIComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GenericTemplateUIComponent.AutoUseTemplateStrategy.ONLY_FIRST_LANDING_FIRST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.gen13.pa.GenericTemplateUIComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
