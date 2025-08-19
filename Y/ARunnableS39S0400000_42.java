package Y;

import X.C1081320e8V;
import X.C20844016ah;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.RouterImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;

/* loaded from: classes38.dex */
public class ARunnableS39S0400000_42 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS39S0400000_42 aRunnableS39S0400000_42) {
        RouterImpl routerImpl = (RouterImpl) aRunnableS39S0400000_42.l0;
        Activity activity = (Activity) aRunnableS39S0400000_42.l1;
        String[] strArr = (String[]) aRunnableS39S0400000_42.l2;
        OnMicroShareEventListener onMicroShareEventListener = (OnMicroShareEventListener) aRunnableS39S0400000_42.l3;
        routerImpl.getClass();
        ShareDependService.LIZ.getClass();
        routerImpl.LIZ = C1081320e8V.LIZ().LJJJJ(activity, strArr, onMicroShareEventListener);
    }

    public static final void run$2(ARunnableS39S0400000_42 aRunnableS39S0400000_42) {
        com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl routerImpl = (com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl) aRunnableS39S0400000_42.l0;
        Activity activity = (Activity) aRunnableS39S0400000_42.l1;
        String[] strArr = (String[]) aRunnableS39S0400000_42.l2;
        OnMicroShareEventListener onMicroShareEventListener = (OnMicroShareEventListener) aRunnableS39S0400000_42.l3;
        routerImpl.getClass();
        ShareDependService.LIZ.getClass();
        routerImpl.LIZ = C1081320e8V.LIZ().LJJJJ(activity, strArr, onMicroShareEventListener);
    }

    public static final void run$0(ARunnableS39S0400000_42 aRunnableS39S0400000_42) {
        boolean z;
        C20844016ah c20844016ah = (C20844016ah) aRunnableS39S0400000_42.l0;
        Aweme aweme = (Aweme) aRunnableS39S0400000_42.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aRunnableS39S0400000_42.l2;
        CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) aRunnableS39S0400000_42.l3;
        c20844016ah.getClass();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme) || privacyPermissionService.LJIIJJI(aweme)) {
            if (createAwemeResponse != null && (!TextUtils.isEmpty(createAwemeResponse.getActivityH5Url()) || (createAwemeResponse.getPostLottieInfo() != null && (createAwemeResponse.getPostLottieInfo().getType() == 1 || createAwemeResponse.getPostLottieInfo().getType() == 2)))) {
                z = true;
            } else {
                z = false;
            }
            ShareProxyService.shareService().sharePrivateAfterPublishDialog(fragmentActivity, aweme, 0, z, new AObjectS320S0100000_29(fragmentActivity, aweme, 10));
        }
    }

    public ARunnableS39S0400000_42(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
