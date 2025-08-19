package X;

import Y.AConsumerS113S0100000_26;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1198350hBG extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable {
    public PhotoSearchModel c;
    public C1189180gwT d;
    public PhotoSearchResultFragment e;
    public String f = "";
    public C0YNK g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/BasePriceBidResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePriceBidResultFragment";
    }

    public final void uV() {
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        PhotoSearchModel photoSearchModel = this.c;
        if (photoSearchModel != null && (mutableLiveDataQx = photoSearchModel.qx()) != null) {
            mutableLiveDataQx.setValue(new C1197710hAE<>(null, null, Status.Failed, null));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        PhotoSearchResultFragment photoSearchResultFragment = this.e;
        if (photoSearchResultFragment != null) {
            photoSearchResultFragment.setUserVisibleHint(z);
        }
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        String searchImageUrl;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.e = new PhotoSearchResultFragment();
            this.d = C0YNI.LIZIZ(activity);
            PhotoSearchModel photoSearchModel = (PhotoSearchModel) ViewModelProviders.of(this).get(PhotoSearchModel.class);
            this.c = photoSearchModel;
            if (photoSearchModel != null) {
                photoSearchModel.Ca0(hashCode());
            }
            PhotoSearchModel photoSearchModel2 = this.c;
            PhotoEnterModel photoEnterModel3 = null;
            if (photoSearchModel2 != null) {
                C1189180gwT c1189180gwT = this.d;
                if (c1189180gwT != null) {
                    photoEnterModel3 = c1189180gwT.a;
                }
                photoSearchModel2.sl1(photoEnterModel3);
            }
            this.g = C0YNJ.LIZ(getActivity());
            Bundle arguments = getArguments();
            String str = "";
            if (arguments == null || (string = arguments.getString("tab_name", "")) == null) {
                string = "";
            }
            this.f = string;
            C1189180gwT c1189180gwT2 = this.d;
            if (c1189180gwT2 != null && (photoEnterModel = c1189180gwT2.a) != null && photoEnterModel.getSearchImageUrl() != null) {
                C1199820hDd.LIZLLL = System.currentTimeMillis();
                PhotoSearchModel photoSearchModel3 = this.c;
                if (photoSearchModel3 != null) {
                    C1189180gwT c1189180gwT3 = this.d;
                    if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null && (searchImageUrl = photoEnterModel2.getSearchImageUrl()) != null) {
                        str = searchImageUrl;
                    }
                    Observable observableFl1 = photoSearchModel3.fl1(getContext(), Uri.parse(str));
                    if (observableFl1 != null) {
                        observableFl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 555), 39), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 556), 39));
                        return;
                    }
                    return;
                }
                return;
            }
            uV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        PhotoSearchResultFragment photoSearchResultFragment = this.e;
        Intrinsics.checkNotNull(photoSearchResultFragment);
        fragmentTransactionBeginTransaction.replace(R.id.b_g_res_0x7f0a12ae, photoSearchResultFragment, "PhotoSearchFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d27cf, viewGroup, false);
    }
}
