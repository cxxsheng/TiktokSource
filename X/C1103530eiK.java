package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus;

/* renamed from: X.0eiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1103530eiK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentPageLoadMoreStatus.values().length];
        try {
            iArr[MomentPageLoadMoreStatus.LOADING_FINISH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPullWidgetComponent$listenerFloorContentChange$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
