package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;

/* renamed from: X.12mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C19898412mZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniCameraPositionTagContainerView.SearchStatus.values().length];
        try {
            iArr[InfiniCameraPositionTagContainerView.SearchStatus.SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.cameraposition.InfiniCameraPositionTagContainerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniCameraPositionTagContainerView.SearchStatus.READ.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.tag.pag.cameraposition.InfiniCameraPositionTagContainerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
