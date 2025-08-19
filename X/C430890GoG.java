package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;

/* renamed from: X.0GoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C430890GoG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniResourceMode.values().length];
        try {
            iArr[InfiniResourceMode.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.applytemplate.bu.custominfo.CKTemplateBaseCustomInfoProvider$getLocation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniResourceMode.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.applytemplate.bu.custominfo.CKTemplateBaseCustomInfoProvider$getLocation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
