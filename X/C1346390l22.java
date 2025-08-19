package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;

/* renamed from: X.0l22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346390l22 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Context context) {
        if (context != 0 && (context instanceof IMainActivity)) {
            IMainActivity iMainActivity = (IMainActivity) context;
            if (iMainActivity.getCurFragment() instanceof InterfaceC2209291BSa) {
                AbstractC21647719h2.w.getClass();
                if (C565630M0g.LIZ((FragmentActivity) iMainActivity).isCurrentPager("page_feed")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(Context context) {
        IABTestService iABTestServiceAbTestService;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        if (context == 0) {
            return false;
        }
        if (context instanceof AnonymousClass1463) {
            AbstractC21647719h2.w.getClass();
            return !C565630M0g.LIZ((FragmentActivity) ((AnonymousClass1463) context)).isCurrentPager("page_profile");
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() == null) {
            return false;
        }
        IActivityNameService iActivityNameServiceClassnameService = companion.getOrDefault().classnameService();
        if (!iActivityNameServiceClassnameService.getVideoRecordActivityClass().isInstance(context) && !iActivityNameServiceClassnameService.getVideoPublishPreviewActivityClass().isInstance(context)) {
            IExternalService orDefault = companion.getOrDefault();
            if (orDefault == null || (iABTestServiceAbTestService = orDefault.abTestService()) == null) {
                return false;
            }
            Boolean bool = Boolean.TRUE;
            if (!bool.equals(Boolean.valueOf(iABTestServiceAbTestService.enableVideoRecordFragment())) || (iRecordPageFragmentServiceRecordPageFragmentService = orDefault.recordPageFragmentService()) == null || !bool.equals(Boolean.valueOf(iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentVisible()))) {
                return false;
            }
        }
        return true;
    }
}
