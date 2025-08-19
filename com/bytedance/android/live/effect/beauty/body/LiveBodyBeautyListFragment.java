package com.bytedance.android.live.effect.beauty.body;

import X.C04YA;
import X.C07IB;
import X.C1434410nK0;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435020nKz;
import X.C1435300nLR;
import X.C1435320nLT;
import X.C1435400nLb;
import X.C1436000nMZ;
import X.C1437300nOf;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433650nIm;
import X.InterfaceC1433880nJ9;
import X.InterfaceC1435550nLq;
import Y.ACListenerS67S0100000_30;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyListFragment;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
public final class LiveBodyBeautyListFragment extends C04YA {
    public static final /* synthetic */ int u = 0;
    public Sticker d;
    public View f;
    public View g;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5767m;
    public boolean n;
    public final C1435320nLT o;
    public final C1435020nKz p;
    public final Lazy q;
    public final Lazy r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final C1435300nLR f5768t;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean e = true;
    public int h = R.layout.__res_0x7f0d3b19;
    public int j = R.layout.__res_0x7f0d3b17;
    public LiveEffectContextFactoryDelegate$Type k = LiveEffectContextFactoryDelegate$Type.DEFAULT;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/body/LiveBodyBeautyListFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBodyBeautyListFragment";
    }

    public final LiveBodyBeautyAdapter vV() {
        return (LiveBodyBeautyAdapter) this.f5767m.getValue();
    }

    public final View wV() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View xV() {
        return (View) this.q.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZ().LLZ(this.o);
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZLLL(this.p, "livebody");
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        LiveBodyBeautyAdapter liveBodyBeautyAdapterVV = vV();
        liveBodyBeautyAdapterVV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1434410nK0 c1434410nK0LJIJ = C1435400nLb.LIZ(liveBodyBeautyAdapterVV.c).LIZIZ().LJIJ();
        C1436000nMZ callback = liveBodyBeautyAdapterVV.f5766m;
        c1434410nK0LJIJ.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((ArrayList) c1434410nK0LJIJ.LIZJ).contains(callback)) {
            ((ArrayList) c1434410nK0LJIJ.LIZJ).remove(callback);
        }
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LiveBodyBeautyAdapter liveBodyBeautyAdapterVV = vV();
        liveBodyBeautyAdapterVV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1434410nK0 c1434410nK0LJIJ = C1435400nLb.LIZ(liveBodyBeautyAdapterVV.c).LIZIZ().LJIJ();
        C1436000nMZ callback = liveBodyBeautyAdapterVV.f5766m;
        c1434410nK0LJIJ.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((ArrayList) c1434410nK0LJIJ.LIZJ).contains(callback)) {
            ((ArrayList) c1434410nK0LJIJ.LIZJ).add(callback);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nLR] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0nLT] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nKz] */
    public LiveBodyBeautyListFragment() {
        new C1437300nOf("beauty");
        this.f5767m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 483));
        this.o = new InterfaceC1433650nIm() { // from class: X.0nLT
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(final String str, final Sticker sticker, final String str2, final float f, HashMap<String, String> map) {
                View view_$_findCachedViewById;
                LiveBodyBeautyListFragment liveBodyBeautyListFragment = this.a;
                if (liveBodyBeautyListFragment.l && liveBodyBeautyListFragment.n && (view_$_findCachedViewById = liveBodyBeautyListFragment._$_findCachedViewById(R.id.yl0)) != null) {
                    final LiveBodyBeautyListFragment liveBodyBeautyListFragment2 = this.a;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nLV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveBodyBeautyAdapter liveBodyBeautyAdapterVV = liveBodyBeautyListFragment2.vV();
                            String str3 = str;
                            Sticker sticker2 = sticker;
                            String str4 = str2;
                            float f2 = f;
                            liveBodyBeautyAdapterVV.getClass();
                            C1433660nIn.LIZ(liveBodyBeautyAdapterVV, str3, sticker2, str4, f2);
                        }
                    });
                }
            }
        };
        this.p = new InterfaceC1435550nLq() { // from class: X.0nKz
            @Override // X.InterfaceC1435550nLq
            public final void LIZ() {
                this.LIZ.refreshView();
            }

            @Override // X.InterfaceC1435550nLq
            public final void onChange() {
                LiveBodyBeautyListFragment liveBodyBeautyListFragment = this.LIZ;
                liveBodyBeautyListFragment.getClass();
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveBodyBeautyListFragment.k).LIZ().LLLLLLLLLL("livebody", null, true, "LiveBodyBeautyListFragment_onBeautyModeChange");
                C1435400nLb.LIZ(liveBodyBeautyListFragment.k).LIZIZ().LJIJ().LIZIZ(liveBodyBeautyListFragment.f5768t);
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 485));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 484));
        this.f5768t = new InterfaceC1433880nJ9() { // from class: X.0nLR
            @Override // X.InterfaceC1433880nJ9
            public final void onError() {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // X.InterfaceC1433880nJ9
            public final void onSuccess(List<Sticker> stickerList) {
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                LiveBodyBeautyAdapter liveBodyBeautyAdapterVV = this.LIZ.vV();
                liveBodyBeautyAdapterVV.getClass();
                ((ArrayList) liveBodyBeautyAdapterVV.f).clear();
                ((ArrayList) liveBodyBeautyAdapterVV.f).addAll(stickerList);
                ((ArrayList) liveBodyBeautyAdapterVV.g).clear();
                List<String> list = liveBodyBeautyAdapterVV.g;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickerList, 10));
                Iterator<T> it = stickerList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Sticker) it.next()).getEffectId());
                }
                ((ArrayList) list).addAll(arrayList);
                liveBodyBeautyAdapterVV.notifyDataSetChanged();
                LiveBodyBeautyListFragment liveBodyBeautyListFragment = this.LIZ;
                if (liveBodyBeautyListFragment.d == null && InterfaceC1432320nGd.LJIILLIIL.LIZ(liveBodyBeautyListFragment.k).booleanValue()) {
                    this.LIZ.d = stickerList.get(0);
                }
                if (this.LIZ._$_findCachedViewById(R.id.ylz) != null) {
                    this.LIZ._$_findCachedViewById(R.id.ylz).setVisibility(8);
                }
                this.LIZ.refreshView();
            }
        };
    }

    public final void uV() {
        int iLIZ;
        String strLJFF;
        int iLIZ2;
        String strLJFF2;
        List<String> list = LiveEffectContext.LJII;
        boolean z = false;
        for (Sticker sticker : C1435400nLb.LIZ(this.k).LIZ().getCurrentSticker("livebody")) {
            float fFloatValue = 0.0f;
            String str = "";
            if (this.l) {
                C1434790nKc c1434790nKc = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) sticker.getComposerConfigList());
                if (c1434790nKc != null) {
                    iLIZ = c1434790nKc.LIZ();
                } else {
                    iLIZ = 0;
                }
                float fLIZJ = C1434810nKe.LIZJ(iLIZ, sticker);
                List<String> list2 = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.k).LIZ();
                String effectId = sticker.getEffectId();
                C1434790nKc c1434790nKc2 = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) sticker.getComposerConfigList());
                if (c1434790nKc2 != null && (strLJFF = c1434790nKc2.LJFF()) != null) {
                    str = strLJFF;
                }
                Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(effectId, str);
                if (fLLLZLL != null) {
                    fFloatValue = fLLLZLL.floatValue();
                }
                if (fFloatValue != fLIZJ) {
                    z = true;
                }
            } else {
                C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
                if (smallItemConfig != null) {
                    iLIZ2 = smallItemConfig.LIZ();
                } else {
                    iLIZ2 = 0;
                }
                List<String> list3 = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(this.k).LIZ();
                String effectId2 = sticker.getEffectId();
                C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
                if (smallItemConfig2 != null && (strLJFF2 = smallItemConfig2.LJFF()) != null) {
                    str = strLJFF2;
                }
                Float fLLLZLL2 = iLiveEffectComposerManagerLIZ2.LLLZLL(effectId2, str);
                if (fLLLZLL2 != null) {
                    fFloatValue = fLLLZLL2.floatValue();
                }
                if (fFloatValue > iLIZ2) {
                    z = true;
                }
            }
        }
        this.e = z;
        if (z) {
            wV().setClickable(true);
            wV().setAlpha(1.0f);
            wV().setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f1195e2));
        } else {
            wV().setClickable(false);
            wV().setAlpha(0.5f);
            wV().setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f1195e5));
        }
    }

    public final void refreshView() {
        String name;
        String effectId;
        AdjustPercentBar adjustPercentBar;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        AdjustPercentBar adjustPercentBar2;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar2;
        C1434790nKc smallItemConfig;
        AdjustPercentBar adjustPercentBar3;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar3;
        C1434790nKc smallItemConfig2;
        C1434790nKc smallItemConfig3;
        String strLJFF;
        if (xV() == null) {
            return;
        }
        if (!InterfaceC1432320nGd.LJIILLIIL.LIZ(this.k).booleanValue()) {
            xV().setVisibility(8);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.yl0);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setAlpha(0.75f);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.k).LIZ().refresh(false, "LiveBodyBeautyListFragment_refreshView_enable");
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.yl0);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setAlpha(1.0f);
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZ().refresh(false, "LiveBodyBeautyListFragment_refreshView_disable");
        if (C1435400nLb.LIZ(this.k).LIZ().LLZL("livebody") > 0) {
            xV().setVisibility(8);
            return;
        }
        Sticker sticker = this.d;
        Integer numValueOf = null;
        if (sticker != null && sticker.getSmallItemConfig() != null) {
            xV().setVisibility(0);
            View viewXV = xV();
            Sticker sticker2 = this.d;
            if (sticker2 != null) {
                name = sticker2.getName();
            } else {
                name = null;
            }
            viewXV.setTag(name);
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.k).LIZ();
            Sticker sticker3 = this.d;
            String str = "";
            if (sticker3 == null || (effectId = sticker3.getEffectId()) == null) {
                effectId = "";
            }
            Sticker sticker4 = this.d;
            if (sticker4 != null && (smallItemConfig3 = sticker4.getSmallItemConfig()) != null && (strLJFF = smallItemConfig3.LJFF()) != null) {
                str = strLJFF;
            }
            Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(effectId, str);
            if (fLLLZLL == null) {
                Sticker sticker5 = this.d;
                Intrinsics.checkNotNull(sticker5);
                Sticker sticker6 = this.d;
                if (sticker6 != null && (smallItemConfig2 = sticker6.getSmallItemConfig()) != null) {
                    numValueOf = Integer.valueOf(smallItemConfig2.LIZ());
                }
                Intrinsics.checkNotNull(numValueOf);
                fLLLZLL = Float.valueOf(C1434810nKe.LIZJ(numValueOf.intValue(), sticker5));
            }
            Sticker sticker7 = this.d;
            if (sticker7 != null && (smallItemConfig = sticker7.getSmallItemConfig()) != null && smallItemConfig.LIZIZ()) {
                if (xV() instanceof BeautifyAdjustPercentBar) {
                    View viewXV2 = xV();
                    if ((viewXV2 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar3 = (BeautifyAdjustPercentBar) viewXV2) != null) {
                        beautifyAdjustPercentBar3.H1(50, -50, 0, false);
                    }
                } else if (xV() instanceof AdjustPercentBar) {
                    View viewXV3 = xV();
                    if ((viewXV3 instanceof AdjustPercentBar) && (adjustPercentBar3 = (AdjustPercentBar) viewXV3) != null) {
                        adjustPercentBar3.LIZLLL(50, -50, 0, false);
                    }
                }
            } else if (xV() instanceof BeautifyAdjustPercentBar) {
                View viewXV4 = xV();
                if ((viewXV4 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewXV4) != null) {
                    beautifyAdjustPercentBar.H1(100, 0, 0, true);
                }
            } else if (xV() instanceof AdjustPercentBar) {
                View viewXV5 = xV();
                if ((viewXV5 instanceof AdjustPercentBar) && (adjustPercentBar = (AdjustPercentBar) viewXV5) != null) {
                    adjustPercentBar.LIZLLL(100, 0, 0, true);
                }
            }
            if (xV() instanceof BeautifyAdjustPercentBar) {
                View viewXV6 = xV();
                if ((viewXV6 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar2 = (BeautifyAdjustPercentBar) viewXV6) != null) {
                    Sticker sticker8 = this.d;
                    Intrinsics.checkNotNull(sticker8);
                    beautifyAdjustPercentBar2.setPercent(C1434810nKe.LIZIZ(sticker8, fLLLZLL.floatValue()));
                }
            } else if (xV() instanceof AdjustPercentBar) {
                View viewXV7 = xV();
                if ((viewXV7 instanceof AdjustPercentBar) && (adjustPercentBar2 = (AdjustPercentBar) viewXV7) != null) {
                    Sticker sticker9 = this.d;
                    Intrinsics.checkNotNull(sticker9);
                    adjustPercentBar2.setPercent(C1434810nKe.LIZIZ(sticker9, fLLLZLL.floatValue()));
                }
            }
            Sticker sticker10 = this.d;
            if (sticker10 != null) {
                C1435400nLb.LIZ(this.k).LIZ().addCurrentSticker("livebody", sticker10, "LiveBodyBeautyListFragment_refreshView");
                return;
            }
            return;
        }
        xV().setVisibility(8);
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

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AdjustPercentBar adjustPercentBar;
        AdjustPercentBar adjustPercentBar2;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS67S0100000_30(this, 17));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ylz);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ylz)).LIZLLL();
        if (xV() instanceof BeautifyAdjustPercentBar) {
            View viewXV = xV();
            if ((viewXV instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar2 = (BeautifyAdjustPercentBar) viewXV) != null) {
                beautifyAdjustPercentBar2.D1(C1621630sBy.LJ(R.color.__res_0x7f061ef1), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
            }
        } else if (xV() instanceof AdjustPercentBar) {
            View viewXV2 = xV();
            if ((viewXV2 instanceof AdjustPercentBar) && (adjustPercentBar = (AdjustPercentBar) viewXV2) != null) {
                adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ef1), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
            }
        }
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.v47);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.v49);
        InterfaceC1394760mI3 interfaceC1394760mI3 = new InterfaceC1394760mI3() { // from class: X.0nLS
            @Override // X.InterfaceC1394760mI3
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZLLL(int i) {
                String strLJFF;
                C1434790nKc smallItemConfig;
                C1434790nKc smallItemConfig2;
                LiveBodyBeautyListFragment liveBodyBeautyListFragment = this.LIZ;
                if (liveBodyBeautyListFragment.d == null) {
                    return;
                }
                int iLIZ = 0;
                LiveBeautyLogger.LIZIZ = false;
                List<String> list = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveBodyBeautyListFragment.k).LIZ();
                Sticker sticker = this.LIZ.d;
                Intrinsics.checkNotNull(sticker);
                Sticker sticker2 = this.LIZ.d;
                if (sticker2 == null || (smallItemConfig2 = sticker2.getSmallItemConfig()) == null || (strLJFF = smallItemConfig2.LJFF()) == null) {
                    strLJFF = "";
                }
                Sticker sticker3 = this.LIZ.d;
                Intrinsics.checkNotNull(sticker3);
                iLiveEffectComposerManagerLIZ.LLLZIL("livebody", sticker, strLJFF, C1434810nKe.LIZJ(i, sticker3), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                LiveAccessibilityHelper.LJIILJJIL(this.LIZ.xV());
                Sticker sticker4 = this.LIZ.d;
                if (sticker4 != null && (smallItemConfig = sticker4.getSmallItemConfig()) != null) {
                    iLIZ = smallItemConfig.LIZ();
                }
                LiveBodyBeautyListFragment liveBodyBeautyListFragment2 = this.LIZ;
                if (!liveBodyBeautyListFragment2.e) {
                    if (i == iLIZ) {
                        return;
                    }
                } else if (i != iLIZ) {
                    return;
                }
                liveBodyBeautyListFragment2.uV();
            }
        };
        if (xV() instanceof BeautifyAdjustPercentBar) {
            View viewXV3 = xV();
            if ((viewXV3 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewXV3) != null) {
                beautifyAdjustPercentBar.setOnLevelChangeListener(interfaceC1394760mI3);
            }
        } else if (xV() instanceof AdjustPercentBar) {
            View viewXV4 = xV();
            if ((viewXV4 instanceof AdjustPercentBar) && (adjustPercentBar2 = (AdjustPercentBar) viewXV4) != null) {
                adjustPercentBar2.setOnLevelChangeListener(interfaceC1394760mI3);
            }
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZ().LLLLLL(this.o);
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter(vV());
        if (this.l) {
            View view2 = getView();
            if (view2 != null) {
                LayoutParamExtensionsKt.LJIIJ(view2, C1621630sBy.LIZJ(102.0f));
            }
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.yl0), C1621630sBy.LIZJ(102.0f));
            ((RecyclerView) _$_findCachedViewById(R.id.yl0)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T4
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view3, parent, state);
                    if (parent.getChildAdapterPosition(view3) == 1) {
                        outRect.set(C1621630sBy.LIZJ(4.5f), 0, 0, 0);
                    } else {
                        outRect.set(0, 0, 0, 0);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(wV(), new ACListenerS67S0100000_30(this, 18));
        refreshView();
        uV();
        C1435400nLb.LIZ(this.k).LIZIZ().LJIJ().LIZIZ(this.f5768t);
        if (C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZIZ(this.p, "livebody");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0d, viewGroup, false);
    }
}
