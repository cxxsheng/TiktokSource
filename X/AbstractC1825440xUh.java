package X;

import Y.ASListenerS24S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.SpeedRecyclerView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1825440xUh<ADAPTER extends StickerAdapter<GenericEffectPanelModel>> extends Fragment implements InterfaceC1826720xWl<Fragment>, SceneInterface {
    public RecyclerView c;
    public LinearLayoutManager d;
    public InterfaceC21119517e2<CommonUiState> e;
    public ADAPTER f;
    public int g;
    public RecyclerView.RecycledViewPool h;
    public IGenericEffectDataManager j;
    public GenericEffectDependency$Optional k;
    public GenericEffectDependency$Required l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3778m;
    public boolean n;
    public final PublishSubject<Integer> o;

    public abstract void AV();

    @Override // X.InterfaceC1826720xWl
    public final Fragment asView() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/generic/view/page/fragment/AbstractGenericEffectFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbstractGenericEffectFragment";
    }

    public void zV() {
    }

    public final boolean xV() {
        if (this.j != null) {
            return true;
        }
        return false;
    }

    public AbstractC1825440xUh() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.o = publishSubjectCreate;
    }

    @Override // X.InterfaceC1826250xW0
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.o.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1826720xWl
    public final RecyclerView QJ() {
        if (this.c == null) {
            return null;
        }
        return getRecyclerView();
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final GenericEffectDependency$Optional uV() {
        GenericEffectDependency$Optional genericEffectDependency$Optional = this.k;
        if (genericEffectDependency$Optional != null) {
            return genericEffectDependency$Optional;
        }
        Intrinsics.throwUninitializedPropertyAccessException("optionalDependency");
        return null;
    }

    public final GenericEffectDependency$Required vV() {
        GenericEffectDependency$Required genericEffectDependency$Required = this.l;
        if (genericEffectDependency$Required != null) {
            return genericEffectDependency$Required;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requiredDependency");
        return null;
    }

    public final IGenericEffectDataManager wV() {
        IGenericEffectDataManager iGenericEffectDataManager = this.j;
        if (iGenericEffectDataManager != null) {
            return iGenericEffectDataManager;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!xV()) {
            return;
        }
        getRecyclerView().clearOnScrollListeners();
        getRecyclerView().clearOnChildAttachStateChangeListeners();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f3778m = z;
        if (this.n) {
            zV();
        }
    }

    public GridLayoutManager BV(View root) {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        if (!xV()) {
            i = 5;
        } else {
            i = vV().LIZLLL.LIZ;
        }
        return new GridLayoutManager(root.getContext(), i, 1, false);
    }

    public C703340Rbd CV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, new ALambdaS920S0100000_36(this, (AbstractC1825440xUh<StickerAdapter<GenericEffectPanelModel>>) 482)), TuplesKt.to(CommonUiState.EMPTY, new ALambdaS920S0100000_36(this, (AbstractC1825440xUh<StickerAdapter<GenericEffectPanelModel>>) 483)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS920S0100000_36(this, (AbstractC1825440xUh<StickerAdapter<GenericEffectPanelModel>>) 484)));
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, layoutParams);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(c703340Rbd);
        return c703340Rbd;
    }

    @Override // X.InterfaceC1826250xW0
    public final void l(int i, boolean z) {
        if (this.f != null && i >= 0) {
            getRecyclerView().scrollToPosition(i);
        }
    }

    @Override // X.InterfaceC1826250xW0
    public final void ca(GenericEffectPanelModel target, int i) {
        StickerAdapter stickerAdapter;
        int iLLLLJI;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(target, "target");
        RecyclerView.Adapter adapter = getRecyclerView().getAdapter();
        if ((adapter instanceof StickerAdapter) && (stickerAdapter = (StickerAdapter) adapter) != null && (iLLLLJI = stickerAdapter.LLLLJI(target)) >= 0) {
            RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(iLLLLJI + 1, i);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        C1827240xXb c1827240xXb;
        SpeedRecyclerView speedRecyclerView;
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GridLayoutManager gridLayoutManagerBV = BV(view);
        Intrinsics.checkNotNullParameter(gridLayoutManagerBV, "<set-?>");
        this.d = gridLayoutManagerBV;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4r);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!xV()) {
            i = 5;
        } else {
            i = vV().LIZLLL.LIZIZ;
        }
        recyclerView.setItemViewCacheSize(i);
        recyclerView.setRecycledViewPool(this.h);
        recyclerView.setHasFixedSize(C2314321Fbf.LIZIZ.LJII());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        if (this.l != null) {
            c1827240xXb = vV().LIZLLL.LJII;
        } else {
            c1827240xXb = null;
        }
        LinearLayoutManager linearLayoutManager = this.d;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addOnScrollListener(new ASListenerS24S0100000_36(this, 7));
        if (c1827240xXb != null && c1827240xXb.LJJIZ && vV().LIZLLL.LIZ == 4 && recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new C0OC2());
            recyclerView.setVerticalFadingEdgeEnabled(true);
            recyclerView.setFadingEdgeLength(20);
        }
        this.c = recyclerView;
        RecyclerView recyclerView2 = getRecyclerView();
        if ((recyclerView2 instanceof SpeedRecyclerView) && (speedRecyclerView = (SpeedRecyclerView) recyclerView2) != null) {
            if (!xV()) {
                f = 1.0f;
            } else {
                f = vV().LIZLLL.LIZJ;
            }
            speedRecyclerView.setFlingYRatio(f);
        }
        C703340Rbd c703340RbdCV = CV(view);
        Intrinsics.checkNotNullParameter(c703340RbdCV, "<set-?>");
        this.e = c703340RbdCV;
        this.n = true;
        if (this.f3778m) {
            zV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1e1b, viewGroup, false);
    }

    public final void EV(int i, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, RecyclerView.RecycledViewPool recycledViewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        this.g = i;
        this.j = requiredDependency.LIZ;
        this.l = requiredDependency;
        this.k = optionalDependency;
        this.h = recycledViewPool;
    }
}
