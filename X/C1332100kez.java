package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.api.ChallengeRelatedPoiApi;
import com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi;
import com.ss.android.ugc.aweme.challenge.model.PoiChallengeRelatedListResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS1013S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0kez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332100kez extends AmeBaseFragment implements InterfaceC1330760kcp, InterfaceC1331000kdD, InterfaceC1341470ku6 {
    public InterfaceC1331770keS d;
    public Disposable f;
    public CollectActionPresenter h;
    public boolean j;
    public int k;
    public C2216808fb l;
    public Map<Integer, View> c = new LinkedHashMap();
    public String e = "";
    public boolean g = true;

    /* renamed from: m, reason: collision with root package name */
    public final List<ChallengeRelatedPoi> f3220m = new ArrayList();

    @Override // X.InterfaceC1330760kcp
    public final void LLLLZLL() {
    }

    @Override // X.InterfaceC1330760kcp
    public final /* synthetic */ boolean Ul() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/ChallengeRelatedPoiFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeRelatedPoiFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1330760kcp
    public final boolean T1() {
        return this.g;
    }

    @Override // X.InterfaceC1330760kcp
    public final void refresh() {
        xV();
    }

    @Override // X.InterfaceC1330760kcp, X.InterfaceC1324000kRv
    public final View LJJI() {
        return _$_findCachedViewById(R.id.recycler_view);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // X.InterfaceC1330760kcp
    public final void K8() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC1331000kdD
    public final String getTitle() {
        String string;
        Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
        if (resources != null && (string = resources.getString(R.string.__res_0x7f1110cf)) != null) {
            return string;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.f;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f) != null) {
            disposable.dispose();
        }
    }

    public final void xV() {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNeutralToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        if (TextUtils.isEmpty(this.e)) {
            InterfaceC1331770keS interfaceC1331770keS = this.d;
            if (interfaceC1331770keS != null) {
                interfaceC1331770keS.onLoadResult(this.g, 2);
            }
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showError();
            _$_findCachedViewById(R.id.recycler_view).setVisibility(8);
            return;
        }
        C2216808fb c2216808fb = this.l;
        if (c2216808fb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c2216808fb = null;
        }
        c2216808fb.c = this.e;
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
        this.g = false;
        ChallengeRelatedPoiApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ChallengeRelatedPoiApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        String str = this.e;
        Intrinsics.checkNotNull(str);
        ((ChallengeRelatedPoiApi) objCreate).requestChallengeRelatedPoiList(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PoiChallengeRelatedListResponse>() { // from class: X.0key
            @Override // io.reactivex.Observer
            public final void onComplete() {
                if (CollectionUtils.isEmpty(this.a.f3220m)) {
                    ((DmtStatusView) this.a._$_findCachedViewById(R.id.uje)).showEmpty();
                    this.a._$_findCachedViewById(R.id.recycler_view).setVisibility(8);
                    C1332100kez c1332100kez = this.a;
                    InterfaceC1331770keS interfaceC1331770keS2 = c1332100kez.d;
                    if (interfaceC1331770keS2 != null) {
                        interfaceC1331770keS2.onLoadResult(c1332100kez.g, 1);
                        return;
                    }
                    return;
                }
                ((DmtStatusView) this.a._$_findCachedViewById(R.id.uje)).reset();
                this.a._$_findCachedViewById(R.id.recycler_view).setVisibility(0);
                C1332100kez c1332100kez2 = this.a;
                InterfaceC1331770keS interfaceC1331770keS3 = c1332100kez2.d;
                if (interfaceC1331770keS3 == null) {
                    return;
                }
                interfaceC1331770keS3.onLoadResult(c1332100kez2.g, 0);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.f = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1332100kez c1332100kez = this.a;
                InterfaceC1331770keS interfaceC1331770keS2 = c1332100kez.d;
                if (interfaceC1331770keS2 != null) {
                    interfaceC1331770keS2.onLoadResult(c1332100kez.g, 2);
                }
                ((DmtStatusView) this.a._$_findCachedViewById(R.id.uje)).showError();
                this.a._$_findCachedViewById(R.id.recycler_view).setVisibility(8);
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiChallengeRelatedListResponse poiChallengeRelatedListResponse) {
                PoiChallengeRelatedListResponse resp = poiChallengeRelatedListResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                ((ArrayList) this.a.f3220m).clear();
                List<ChallengeRelatedPoi> list = this.a.f3220m;
                List<ChallengeRelatedPoi> poiList = resp.getPoiList();
                if (poiList == null) {
                    poiList = new ArrayList<>();
                }
                ((ArrayList) list).addAll(poiList);
                C2216808fb c2216808fb2 = this.a.l;
                C2216808fb c2216808fb3 = null;
                if (c2216808fb2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c2216808fb2 = null;
                }
                List<ChallengeRelatedPoi> list2 = this.a.f3220m;
                c2216808fb2.getClass();
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                c2216808fb2.a = list2;
                C2216808fb c2216808fb4 = this.a.l;
                if (c2216808fb4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c2216808fb3 = c2216808fb4;
                }
                c2216808fb3.notifyDataSetChanged();
            }
        });
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        CrashlyticsWrapper.logException(exc);
    }

    @Override // X.InterfaceC1330760kcp
    public final void r6(String str) {
        this.e = str;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final DmtTextView uV(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0616f0));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    public final C20745915zy vV(PoiStruct poiStruct) {
        C20745815zx c20745815zx = new C20745815zx();
        c20745815zx.LIZJ = this.e;
        c20745815zx.LIZLLL = "challenge";
        c20745815zx.LJI = poiStruct.poiId;
        c20745815zx.LIZ(poiStruct.getBackendTypeCode());
        c20745815zx.LJJIJ = poiStruct.getCityCode();
        c20745815zx.LJIILL = "click_cell_button";
        return new C20745915zy(c20745815zx);
    }

    public final void wV(int i) {
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.uje).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (i / 2) - ((int) UIUtils.dip2Px(getContext(), 72.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.uje), marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @Override // X.InterfaceC1341470ku6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCollectSuccess(com.ss.android.ugc.aweme.base.api.BaseResponse r9) {
        /*
            r8 = this;
            int r1 = r8.k
            java.util.List<com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi> r0 = r8.f3220m
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r1 < r0) goto Ld
            return
        Ld:
            java.util.List<com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi> r1 = r8.f3220m
            int r0 = r8.k
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi r0 = (com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi) r0
            com.ss.android.ugc.aweme.poi.model.PoiStruct r6 = r0.LIZJ()
            boolean r0 = r8.j
            r7 = 1
            r0 = r0 ^ 1
            r8.j = r0
            r5 = 0
            if (r6 == 0) goto L73
            java.lang.String r0 = r6.collectCount
        L29:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5e
            r3 = 0
        L31:
            boolean r0 = r8.j
            r1 = 1
            if (r0 == 0) goto L56
            if (r6 == 0) goto L45
            r6.setCollectStatus(r7)
            long r3 = r3 + r1
        L3d:
            if (r6 == 0) goto L45
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r6.collectCount = r0
        L45:
            X.08fb r0 = r8.l
            if (r0 != 0) goto L54
            java.lang.String r0 = "mAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L4e:
            int r0 = r8.k
            r5.notifyItemChanged(r0)
            return
        L54:
            r5 = r0
            goto L4e
        L56:
            if (r6 == 0) goto L45
            r0 = 0
            r6.setCollectStatus(r0)
            long r3 = r3 - r1
            goto L3d
        L5e:
            if (r6 == 0) goto L71
            java.lang.String r0 = r6.collectCount
            if (r0 == 0) goto L71
            long r0 = java.lang.Long.parseLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L6c:
            long r3 = X.C0G0D.LJII(r0)
            goto L31
        L71:
            r0 = r5
            goto L6c
        L73:
            r0 = r5
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1332100kez.onCollectSuccess(com.ss.android.ugc.aweme.base.api.BaseResponse):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C20744015zf event) {
        C2216808fb c2216808fb;
        String str;
        String str2;
        Long lValueOf;
        long jLJII;
        String str3;
        long j;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        Iterator it = ((ArrayList) this.f3220m).iterator();
        while (true) {
            c2216808fb = null;
            if (!it.hasNext()) {
                break;
            }
            PoiStruct poiStructLIZJ = ((ChallengeRelatedPoi) it.next()).LIZJ();
            if (poiStructLIZJ != null) {
                str = poiStructLIZJ.poiId;
            } else {
                str = null;
            }
            if (TextUtils.equals(str, event.LIZIZ.poiId)) {
                if (poiStructLIZJ != null) {
                    poiStructLIZJ.setCollectStatus(i);
                    str2 = poiStructLIZJ.collectCount;
                } else {
                    str2 = null;
                }
                if (TextUtils.isEmpty(str2)) {
                    jLJII = 0;
                } else {
                    if (poiStructLIZJ != null && (str3 = poiStructLIZJ.collectCount) != null) {
                        lValueOf = Long.valueOf(Long.parseLong(str3));
                    } else {
                        lValueOf = null;
                    }
                    jLJII = C0G0D.LJII(lValueOf);
                }
                if (i == 1) {
                    j = jLJII + 1;
                } else {
                    j = jLJII - 1;
                }
                if (poiStructLIZJ != null) {
                    poiStructLIZJ.collectCount = String.valueOf(j);
                }
            }
        }
        C2216808fb c2216808fb2 = this.l;
        if (c2216808fb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c2216808fb = c2216808fb2;
        }
        c2216808fb.notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l = new C2216808fb(this.f3220m, new ALambdaS1013S0100000_28(this, 0));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        C2216808fb c2216808fb = this.l;
        if (c2216808fb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c2216808fb = null;
        }
        recyclerView.setAdapter(c2216808fb);
        DmtTextView dmtTextViewUV = uV(R.string.__res_0x7f115413);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewUV, new ACListenerS40S0100000_2(this, 1535));
        DmtTextView dmtTextViewUV2 = uV(R.string.__res_0x7f1110d1);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(dmtTextViewUV2);
        builderCreateDefaultBuilder.setErrorView(dmtTextViewUV);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0631, viewGroup, false);
    }
}
