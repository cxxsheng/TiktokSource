package X;

import Y.ACallableS57S0101000_33;
import android.R;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659880tBf extends BaseCommonHorizonPresenter {
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public int f3584m;
    public final int n;
    public final int o;

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int width;
        HandyViewPager handyViewPager;
        super.onPageSelected(i);
        if (getParams().LJJIIJ != 0 && getParams().LJJIIJZLJL != 0 && this.n != 0 && this.o != 0) {
            ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
            if (commonHorizonView != null && (handyViewPager = commonHorizonView.getHandyViewPager()) != null) {
                width = handyViewPager.getWidth();
            } else {
                width = 0;
            }
            this.f3584m = width;
            Task.callInBackground(new ACallableS57S0101000_33(this, i, 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659880tBf(CommonHorizonParams params) {
        int width;
        FragmentActivity activity;
        View viewFindViewById;
        FragmentActivity activity2;
        View viewFindViewById2;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = "SlidesPhotoSizeCheckPresenter";
        Fragment feedItemFragment = params.getFeedItemFragment();
        int height = 0;
        if (feedItemFragment != null && (activity2 = feedItemFragment.getActivity()) != null && (viewFindViewById2 = activity2.findViewById(R.id.content)) != null) {
            width = viewFindViewById2.getWidth();
        } else {
            width = 0;
        }
        this.n = width;
        Fragment feedItemFragment2 = params.getFeedItemFragment();
        if (feedItemFragment2 != null && (activity = feedItemFragment2.getActivity()) != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            height = viewFindViewById.getHeight();
        }
        this.o = height;
    }
}
