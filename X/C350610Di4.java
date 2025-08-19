package X;

import Y.ACListenerS44S0100000_7;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Di4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350610Di4 extends QFragmentPresenter {
    public C350590Di2 a;
    public C20591515b4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C350610Di4(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view2;
        final C350590Di2 c350590Di2 = (C350590Di2) getQContext().vmOfFragment(C350590Di2.class);
        this.a = c350590Di2;
        LiveData<LoadingStatus> liveData = null;
        if (c350590Di2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c350590Di2 = null;
        }
        Context context = getQContext().context();
        int screenHeight = (int) ((UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context)) * 0.75f);
        View view3 = getQuery().find(R.id.root_layout).view();
        ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
        layoutParams3.height = screenHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
        Object parent = getView().getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior = (BottomSheetBehavior) behavior;
        } else {
            bottomSheetBehavior = null;
        }
        Object parent2 = getView().getParent();
        if (parent2 instanceof View) {
            view = (View) parent2;
        } else {
            view = null;
        }
        if (view != null) {
            view.setBackgroundColor(0);
        }
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0Di5
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        c350590Di2.f.setValue(new Action<>(Unit.INSTANCE));
                    }
                }
            });
        }
        getQuery().find(R.id.a6n).clickListener(new ACListenerS44S0100000_7(this, 9));
        final RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.sg2).view();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        C350590Di2 c350590Di22 = this.a;
        if (c350590Di22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c350590Di22 = null;
        }
        C20591515b4 c20591515b4 = new C20591515b4(lifecycleOwner, c350590Di22);
        this.b = c20591515b4;
        if (true != c20591515b4.b) {
            c20591515b4.b = true;
        }
        C20591515b4 c20591515b42 = this.b;
        if (c20591515b42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerRecordsAdapter");
            c20591515b42 = null;
        }
        c20591515b42.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Di6
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                if (i == 0) {
                    recyclerView.scrollToPosition(0);
                }
            }
        });
        C20591515b4 c20591515b43 = this.b;
        if (c20591515b43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerRecordsAdapter");
            c20591515b43 = null;
        }
        recyclerView.setAdapter(c20591515b43);
        recyclerView.setLayoutManager(new LinearLayoutManager(getFragment().getContext()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(null);
        ECStatusView eCStatusView = (ECStatusView) getQuery().find(R.id.l7m).view();
        View viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d345d, eCStatusView, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y8s)).setText(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f111899));
        eCStatusView.setEmptyViewAndErrorView(getQContext().context(), null, viewInflate);
        C350590Di2 c350590Di23 = this.a;
        if (c350590Di23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c350590Di23 = null;
        }
        LiveData<PagedList<C20591615b5>> liveData2 = c350590Di23.c;
        if (liveData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("records");
            liveData2 = null;
        }
        liveData2.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 79));
        C350590Di2 c350590Di24 = this.a;
        if (c350590Di24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c350590Di24 = null;
        }
        LiveData<LoadingStatus> liveData3 = c350590Di24.e;
        if (liveData3 != null) {
            liveData = liveData3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLoadingStatus");
        }
        liveData.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 80));
    }
}
