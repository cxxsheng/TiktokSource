package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;

/* renamed from: X.0U5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C770720U5b {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TemplateListCallback.TemplateResult.values().length];
        try {
            iArr[TemplateListCallback.TemplateResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$onRecyclerViewItemClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
