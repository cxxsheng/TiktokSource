package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;

/* renamed from: X.0T7I, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewApiComponent.ExecuteTemplateResult.values().length];
        try {
            iArr[PreviewApiComponent.ExecuteTemplateResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.ut.NewCoverMob$Companion$mobTemplateApplyTime$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewApiComponent.ExecuteTemplateResult.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.new4.ut.NewCoverMob$Companion$mobTemplateApplyTime$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewApiComponent.ExecuteTemplateResult.USER_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.edi.new4.ut.NewCoverMob$Companion$mobTemplateApplyTime$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewApiComponent.ExecuteTemplateResult.SUCCESS_CACHE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.edi.new4.ut.NewCoverMob$Companion$mobTemplateApplyTime$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
