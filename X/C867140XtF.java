package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel.StaggerPlayerStatus;

/* renamed from: X.0XtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C867140XtF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StaggerPlayerStatus.values().length];
        try {
            iArr[StaggerPlayerStatus.STATE_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.q.pre.SearchCardRecommendPresenter$onBindSafe$6$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
