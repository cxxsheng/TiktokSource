package X;

import Y.AObjectS141S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.AdSlidesPhotoIndicator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* renamed from: X.047f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10880047f extends QPresenter {
    public AdSlidesPhotoIndicator a;
    public C1665340tKT b;
    public C1659990tBq c;
    public final AObjectS141S0100000_1 d = new AObjectS141S0100000_1(this, 16);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Integer> qArchLiveData;
        super.onUnBind();
        C1659990tBq c1659990tBq = this.c;
        if (c1659990tBq != null && (qArchLiveData = c1659990tBq.e) != null) {
            qArchLiveData.removeObserver(this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1665340tKT c1665340tKT;
        AdSlidesPhotoIndicator adSlidesPhotoIndicator;
        QArchLiveData<Integer> qArchLiveData;
        int size;
        List<ImageUrlStruct> list;
        C1659990tBq c1659990tBq = null;
        if (qModel instanceof C1665340tKT) {
            c1665340tKT = (C1665340tKT) qModel;
        } else {
            c1665340tKT = null;
        }
        this.b = c1665340tKT;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._1u_res_0x7f0a04ad);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof AdSlidesPhotoIndicator) {
            adSlidesPhotoIndicator = (AdSlidesPhotoIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            adSlidesPhotoIndicator = null;
        }
        this.a = adSlidesPhotoIndicator;
        C1665340tKT c1665340tKT2 = this.b;
        if (c1665340tKT2 != null) {
            if (adSlidesPhotoIndicator != null) {
                Aweme aweme = c1665340tKT2.a;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                adSlidesPhotoIndicator.setIndicatorNumber(size);
            }
            AdSlidesPhotoIndicator adSlidesPhotoIndicator2 = this.a;
            if (adSlidesPhotoIndicator2 != null) {
                adSlidesPhotoIndicator2.setPosition(c1665340tKT2.b);
            }
        }
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1659990tBq = (C1659990tBq) viewModelProviderLIZ.get(C1659990tBq.class);
            }
            this.c = c1659990tBq;
            if (c1659990tBq != null && (qArchLiveData = c1659990tBq.e) != null) {
                qArchLiveData.observe(fragment, this.d);
            }
        }
    }
}
