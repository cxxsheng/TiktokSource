package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS166S0100000_29;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.recorder.filter.panel.RecordFilterPanelScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.view.api.FilterBoxActionType;
import com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxViewModel;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterTransitionView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368950lcQ implements IFilterBoxView {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1368940lcP LIZJ;
    public FilterBoxListView LIZLLL;
    public FilterTransitionView LJ;
    public final PublishSubject LJFF;
    public final PublishSubject LJI;
    public final C1368930lcO LJII;

    @Override // com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView
    public final Observable<Unit> LIZ() {
        Observable observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView
    public final void show() {
        InterfaceC1368940lcP interfaceC1368940lcP = this.LIZJ;
        if (interfaceC1368940lcP != null) {
            interfaceC1368940lcP.refreshData();
        }
        FilterTransitionView filterTransitionView = this.LJ;
        if (filterTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            filterTransitionView = null;
        }
        filterTransitionView.LIZLLL(null);
    }

    @Override // com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView
    public final void hide() {
        InterfaceC1368940lcP interfaceC1368940lcP = this.LIZJ;
        if (interfaceC1368940lcP != null) {
            interfaceC1368940lcP.xh();
        }
        FilterTransitionView filterTransitionView = this.LJ;
        FilterBoxListView filterBoxListView = null;
        if (filterTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            filterTransitionView = null;
        }
        filterTransitionView.LIZJ(null);
        FilterBoxListView filterBoxListView2 = this.LIZLLL;
        if (filterBoxListView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
        } else {
            filterBoxListView = filterBoxListView2;
        }
        filterBoxListView.setCategoryMap(CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lcO] */
    public C1368950lcQ(ViewGroup root, RecordFilterPanelScene lifecycleOwner, FilterBoxViewModel filterBoxViewModel, C1368910lcM filterBoxViewConfigure) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(filterBoxViewConfigure, "filterBoxViewConfigure");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = filterBoxViewModel;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJI = publishSubjectCreate2;
        this.LJII = new InterfaceC1369020lcX() { // from class: X.0lcO
            @Override // X.InterfaceC1369020lcX
            public final void LIZJ(EffectCategoryModel category, C1368830lcE filter) {
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(filter, "filter");
                C1368950lcQ c1368950lcQ = this.LIZ;
                InterfaceC1368940lcP interfaceC1368940lcP = c1368950lcQ.LIZJ;
                if (interfaceC1368940lcP != null) {
                    interfaceC1368940lcP.Ng1(filter);
                }
                c1368950lcQ.LJI.onNext(new C1368800lcB(FilterBoxActionType.BUILTIN_CLICK, filter));
            }

            @Override // X.InterfaceC1369020lcX
            public final void LIZ(EffectCategoryModel category, C1368830lcE filter, boolean z) {
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(filter, "filter");
                C1368950lcQ c1368950lcQ = this.LIZ;
                InterfaceC1368940lcP interfaceC1368940lcP = c1368950lcQ.LIZJ;
                if (interfaceC1368940lcP != null) {
                    interfaceC1368940lcP.eb1(filter);
                }
                if (z) {
                    c1368950lcQ.LJI.onNext(new C1368800lcB(FilterBoxActionType.REMOVE, filter));
                }
            }

            @Override // X.InterfaceC1369020lcX
            public final void LIZIZ(EffectCategoryModel category, C1368830lcE filter, boolean z) {
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(filter, "filter");
                C1368950lcQ c1368950lcQ = this.LIZ;
                InterfaceC1368940lcP interfaceC1368940lcP = c1368950lcQ.LIZJ;
                if (interfaceC1368940lcP != null) {
                    interfaceC1368940lcP.Ng1(filter);
                }
                if (z) {
                    c1368950lcQ.LJI.onNext(new C1368800lcB(FilterBoxActionType.INSERT, filter));
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d0290, root, false);
        root.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ins);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FilterBoxListView filterBoxListView = (FilterBoxListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = filterBoxListView;
        FilterTransitionView filterTransitionView = null;
        if (filterBoxListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            filterBoxListView = null;
        }
        filterBoxListView.setFilterBoxViewConfigure(filterBoxViewConfigure);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LJ = new FilterTransitionView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y3p), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5v), new ACListenerS40S0100000_2(this, 2202));
        FilterTransitionView filterTransitionView2 = this.LJ;
        if (filterTransitionView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            filterTransitionView = filterTransitionView2;
        }
        filterTransitionView.LJ();
        MutableLiveData<Pair<IFilterBoxView.State, C1368820lcD>> mutableLiveData = filterBoxViewModel.b;
        if (mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 141));
        }
    }
}
