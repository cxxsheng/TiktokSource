package com.bytedance.android.live.effect.beauty.filter;

import X.C04YA;
import X.C07IB;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1435660nM1;
import X.C1436680nNf;
import X.C1436690nNg;
import X.C1436710nNi;
import X.C1436730nNk;
import X.C1436750nNm;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1433650nIm;
import X.InterfaceC1433880nJ9;
import X.InterfaceC1435140nLB;
import X.InterfaceC1435550nLq;
import Y.ACListenerS57S0100000_20;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterFragment;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveComposerFilterFragment extends C04YA {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final C1435660nM1 d;
    public final String e;
    public final boolean f;
    public Map<Integer, View> g;
    public boolean h;
    public final C1436710nNi j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5769m;
    public final C1436750nNm n;
    public final C1436690nNg o;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/filter/LiveComposerFilterFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveComposerFilterFragment";
    }

    public final C1436680nNf uV() {
        return (C1436680nNf) this.f5769m.getValue();
    }

    public final LiveComposerFilterHelper vV() {
        return (LiveComposerFilterHelper) this.k.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.c).LIZ().LLZ(this.j);
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((InterfaceC1435140nLB) this.l.getValue()).LIZLLL(this.n, C1431860nFt.LJIIJJI);
        super.onDestroyView();
        ((LinkedHashMap) this.g).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1436680nNf c1436680nNfUV = uV();
        c1436680nNfUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        LiveComposerFilterHelper liveComposerFilterHelperLJI = C1435400nLb.LIZ(c1436680nNfUV.b).LIZIZ().LJI();
        C1436730nNk callback = c1436680nNfUV.k;
        liveComposerFilterHelperLJI.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((ArrayList) liveComposerFilterHelperLJI.LIZLLL).contains(callback)) {
            ((ArrayList) liveComposerFilterHelperLJI.LIZLLL).remove(callback);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1436680nNf c1436680nNfUV = uV();
        c1436680nNfUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        LiveComposerFilterHelper liveComposerFilterHelperLJI = C1435400nLb.LIZ(c1436680nNfUV.b).LIZIZ().LJI();
        C1436730nNk callback = c1436680nNfUV.k;
        liveComposerFilterHelperLJI.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((ArrayList) liveComposerFilterHelperLJI.LIZLLL).contains(callback)) {
            ((ArrayList) liveComposerFilterHelperLJI.LIZLLL).add(callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshView() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterFragment.refreshView():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            refreshView();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3af9, (ViewGroup) null);
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS57S0100000_20(this, 26));
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.loading_view);
        if (loadingStatusView != null) {
            C07IB c07ib = new C07IB(getContext());
            c07ib.LIZLLL = viewInflate;
            loadingStatusView.setBuilder(c07ib);
        }
        LoadingStatusView loadingStatusView2 = (LoadingStatusView) _$_findCachedViewById(R.id.loading_view);
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZLLL();
        }
        InterfaceC1394760mI3 interfaceC1394760mI3 = new InterfaceC1394760mI3() { // from class: X.0nNh
            @Override // X.InterfaceC1394760mI3
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZLLL(int i) {
                Sticker stickerLLLLIL = this.LIZ.uV().LLLLIL();
                if (stickerLLLLIL.getComposerConfigList().isEmpty()) {
                    return;
                }
                LiveComposerFilterHelper liveComposerFilterHelperVV = this.LIZ.vV();
                C1434790nKc composerConfig = (C1434790nKc) CollectionsKt___CollectionsKt.first((List) stickerLLLLIL.getComposerConfigList());
                liveComposerFilterHelperVV.getClass();
                Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
                liveComposerFilterHelperVV.LIZLLL().LLLZIL(C1431860nFt.LIZ, stickerLLLLIL, composerConfig.LJFF(), C1434810nKe.LIZLLL(composerConfig, i), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                C1434230nJi.LIZ(this.LIZ.c);
            }
        };
        if (this.f) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.io__res_0x7f0a3bec);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ipa);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            BeautifyAdjustPercentBar beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) _$_findCachedViewById(R.id.ipa);
            if (beautifyAdjustPercentBar != null) {
                beautifyAdjustPercentBar.D1(C1621630sBy.LJ(R.color.__res_0x7f061ef1), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
                beautifyAdjustPercentBar.setOnLevelChangeListener(interfaceC1394760mI3);
                LayoutParamExtensionsKt.LJIIJJI(beautifyAdjustPercentBar, C1621630sBy.LIZJ(69.0f));
            }
        } else {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.io__res_0x7f0a3bec);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(0);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.ipa);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) _$_findCachedViewById(R.id.io__res_0x7f0a3bec);
            if (adjustPercentBar != null) {
                adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ef0), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
                adjustPercentBar.setDefaultCircleConfig(R.color.white);
                adjustPercentBar.setOnLevelChangeListener(interfaceC1394760mI3);
            }
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.c).LIZ().LLLLLL(this.j);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.vfv);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView.ItemDecoration itemDecoration = this.d.LIZIZ;
        if (itemDecoration != null && (recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vfv)) != null) {
            recyclerView.addItemDecoration(itemDecoration);
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.vfv);
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(uV());
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id._0st_res_0x7f0aae6c);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, new View.OnClickListener() { // from class: X.04e4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1188104e4.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1188104e4 viewOnClickListenerC1188104e4, View view2) {
                    String simpleName;
                    viewOnClickListenerC1188104e4.getClass();
                    ToastUtil.centerToast(R.string.__res_0x7f1195dc);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1188104e4.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.fi.LiveComposerFilterFragment$initView$5", "com_bytedance_android_live_effect_beauty_filter_LiveComposerFilterFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (this.f) {
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.vfv);
            if (view_$_findCachedViewById6 != null) {
                LayoutParamExtensionsKt.LJIIJ(view_$_findCachedViewById6, C1621630sBy.LIZJ(102.0f));
            }
            RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R.id.vfv);
            if (recyclerView4 != null) {
                recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T5
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view2, parent, state);
                        if (parent.getChildAdapterPosition(view2) == 0) {
                            outRect.set(C1621630sBy.LIZJ(14.0f), 0, 0, 0);
                        } else {
                            outRect.set(0, 0, 0, 0);
                        }
                    }
                });
            }
        }
        refreshView();
        vV().LJFF(this.o, this.e);
        if (((InterfaceC1435140nLB) this.l.getValue()).LIZ()) {
            ((InterfaceC1435140nLB) this.l.getValue()).LIZIZ(this.n, C1431860nFt.LJIIJJI);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b11, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0nNm] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0nNg] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nNi] */
    public LiveComposerFilterFragment(LiveEffectContextFactoryDelegate$Type type, C1435660nM1 template, String page, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(page, "page");
        this.c = type;
        this.d = template;
        this.e = page;
        this.f = z;
        this.g = new LinkedHashMap();
        this.j = new InterfaceC1433650nIm() { // from class: X.0nNi
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(final String str, final Sticker sticker, final String str2, final float f, HashMap<String, String> map) {
                View view_$_findCachedViewById;
                LiveComposerFilterFragment liveComposerFilterFragment = this.a;
                if (liveComposerFilterFragment.f && liveComposerFilterFragment.h && (view_$_findCachedViewById = liveComposerFilterFragment._$_findCachedViewById(R.id.vfv)) != null) {
                    final LiveComposerFilterFragment liveComposerFilterFragment2 = this.a;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nNn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1436680nNf c1436680nNfUV = liveComposerFilterFragment2.uV();
                            String str3 = str;
                            Sticker sticker2 = sticker;
                            String str4 = str2;
                            float f2 = f;
                            c1436680nNfUV.getClass();
                            C1433660nIn.LIZ(c1436680nNfUV, str3, sticker2, str4, f2);
                        }
                    });
                }
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 488));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 486));
        this.f5769m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 487));
        this.n = new InterfaceC1435550nLq() { // from class: X.0nNm
            @Override // X.InterfaceC1435550nLq
            public final void LIZ() {
                this.LIZ.refreshView();
            }

            @Override // X.InterfaceC1435550nLq
            public final void onChange() {
                LiveComposerFilterFragment liveComposerFilterFragment = this.LIZ;
                LiveComposerFilterHelper.LIZ(liveComposerFilterFragment.vV(), null, "LiveComposerFilterFragment_onBeautyModeChange", liveComposerFilterFragment.e, true, false, 48);
                liveComposerFilterFragment.vV().LJFF(liveComposerFilterFragment.o, liveComposerFilterFragment.e);
            }
        };
        this.o = new InterfaceC1433880nJ9() { // from class: X.0nNg
            @Override // X.InterfaceC1433880nJ9
            public final void onError() {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.loading_view);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // X.InterfaceC1433880nJ9
            public final void onSuccess(List<Sticker> stickerList) {
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                if (stickerList.isEmpty()) {
                    C1436050nMe.LIZLLL(1000, C1431860nFt.LIZ, "LiveComposerFilterFragment empty list");
                    LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.loading_view);
                    if (loadingStatusView != null) {
                        loadingStatusView.LIZJ();
                        return;
                    }
                    return;
                }
                C1436680nNf c1436680nNfUV = this.LIZ.uV();
                c1436680nNfUV.getClass();
                ((ArrayList) c1436680nNfUV.g).clear();
                ((ArrayList) c1436680nNfUV.g).addAll(stickerList);
                ((ArrayList) c1436680nNfUV.h).clear();
                List<String> list = c1436680nNfUV.h;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickerList, 10));
                Iterator<T> it = stickerList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Sticker) it.next()).getEffectId());
                }
                ((ArrayList) list).addAll(arrayList);
                c1436680nNfUV.notifyDataSetChanged();
                LoadingStatusView loadingStatusView2 = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.loading_view);
                if (loadingStatusView2 != null) {
                    loadingStatusView2.LIZ();
                }
                this.LIZ.refreshView();
            }
        };
    }
}
