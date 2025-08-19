package X;

import Y.AObserverS249S0100000_19;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818130VwO extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2358m;

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        int i;
        View view = this.f2358m;
        if (view != null) {
            if (V(this.j)) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dye);
        if (V(this.j)) {
            i = 8;
        } else {
            i = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        this.f2358m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<C1672530tW4> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.e) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 10));
        }
    }

    public final boolean V(Aweme aweme) {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        if (aweme == null || (interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) == null || !interfaceC1658650t9gLJIILIIL.LJIIIIZZ(aweme) || aweme.isStory() || PhotosService.LIZIZ.LJIIL(aweme) || aweme.isOriginText || aweme.getAwemeType() == 122 || aweme.animatedImageInfo != null || C0W61.LIZIZ.LIZIZ(aweme) || !PrivacyPermissionService.LIZIZ.LJJIJIL(aweme)) {
            return true;
        }
        return false;
    }
}
