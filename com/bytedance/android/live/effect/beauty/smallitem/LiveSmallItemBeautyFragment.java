package com.bytedance.android.live.effect.beauty.smallitem;

import X.C04YA;
import X.C07IB;
import X.C1431860nFt;
import X.C1434120nJX;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1436960nO7;
import X.C1437010nOC;
import X.C1437300nOf;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433380nIL;
import X.InterfaceC1433880nJ9;
import X.InterfaceC1435550nLq;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS52S0100000_15;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class LiveSmallItemBeautyFragment extends C04YA {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f5775t = 0;
    public Sticker d;
    public View e;
    public AdjustPercentBar f;
    public C1434120nJX j;
    public View q;
    public View r;
    public Map<Integer, View> c = new LinkedHashMap();
    public int g = R.layout.__res_0x7f0d3b19;
    public int h = R.layout.__res_0x7f0d3b17;
    public LiveEffectContextFactoryDelegate$Type k = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final C1437300nOf l = new C1437300nOf("beauty");

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5776m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 496));
    public final C1437010nOC n = new InterfaceC1435550nLq() { // from class: X.0nOC
        @Override // X.InterfaceC1435550nLq
        public final void LIZ() {
            this.LIZ.xV("BeautyModeChangeListener_onChangeComplete");
        }

        @Override // X.InterfaceC1435550nLq
        public final void onChange() {
            LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = this.LIZ;
            liveSmallItemBeautyFragment.getClass();
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZ().LLLLLLLLLL(C1431860nFt.LJIIIIZZ, null, true, "LiveSmallItemBeautyFragment_onBeautyModeChange");
            C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZIZ().LIZIZ().LIZJ(liveSmallItemBeautyFragment.s, C1431860nFt.LJIIIIZZ, false);
        }
    };
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 498));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 497));
    public final C1436960nO7 s = new InterfaceC1433880nJ9() { // from class: X.0nO7
        @Override // X.InterfaceC1433880nJ9
        public final void onError() throws JSONException {
            LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
            if (loadingStatusView != null) {
                loadingStatusView.LIZJ();
            }
            if (C1434330nJs.LIZ.getValue().booleanValue()) {
                this.LIZ.l.LJIJ();
            }
        }

        @Override // X.InterfaceC1433880nJ9
        public final void onSuccess(List<Sticker> stickerList) {
            Intrinsics.checkNotNullParameter(stickerList, "stickerList");
            if (stickerList.isEmpty()) {
                C1436050nMe.LIZLLL(1000, C1431860nFt.LJIIIIZZ, "empty list");
            }
            LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapterUV = this.LIZ.uV();
            liveSmallItemBeautyAdapterUV.getClass();
            ((ArrayList) liveSmallItemBeautyAdapterUV.f).clear();
            ((ArrayList) liveSmallItemBeautyAdapterUV.f).addAll(stickerList);
            liveSmallItemBeautyAdapterUV.notifyDataSetChanged();
            List<String> list = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(this.LIZ.k).LIZIZ().LJIIL().LIZ()) {
                if (InterfaceC1432320nGd.LIZLLL.LIZ(this.LIZ.k).booleanValue()) {
                    this.LIZ.d = stickerList.get(0);
                }
            } else {
                LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = this.LIZ;
                if (liveSmallItemBeautyFragment.d == null && InterfaceC1432320nGd.LIZLLL.LIZ(liveSmallItemBeautyFragment.k).booleanValue()) {
                    this.LIZ.d = stickerList.get(0);
                }
            }
            if (InterfaceC1432320nGd.LIZLLL.LIZ(this.LIZ.k).booleanValue()) {
                this.LIZ.d = stickerList.get(0);
            }
            if (this.LIZ._$_findCachedViewById(R.id.ylz) != null) {
                this.LIZ._$_findCachedViewById(R.id.ylz).setVisibility(8);
            }
            this.LIZ.xV("LiveSmallItemBeautyFragment_beautyLoadCallback_onSuccess");
            LiveSmallItemBeautyFragment liveSmallItemBeautyFragment2 = this.LIZ;
            C1434120nJX c1434120nJX = liveSmallItemBeautyFragment2.j;
            if (c1434120nJX != null) {
                C1425000n4p.LIZ(c1434120nJX.LIZ, c1434120nJX.LIZIZ, liveSmallItemBeautyFragment2.k);
            }
        }
    };

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSmallItemBeautyFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    public final LiveSmallItemBeautyAdapter uV() {
        return (LiveSmallItemBeautyAdapter) this.f5776m.getValue();
    }

    public final View vV() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final AdjustPercentBar wV() {
        return (AdjustPercentBar) this.o.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapterUV = uV();
        liveSmallItemBeautyAdapterUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveSmallItemBeautyAdapterUV.c).LIZIZ().LIZIZ().LJ(liveSmallItemBeautyAdapterUV.l);
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapterUV = uV();
        liveSmallItemBeautyAdapterUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveSmallItemBeautyAdapterUV.c).LIZIZ().LIZIZ().LIZ(liveSmallItemBeautyAdapterUV.l);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZLLL(this.n, C1431860nFt.LJIIIIZZ);
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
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

    public final void zV(String str) {
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(this.k).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_detail");
        map.put("evnet_type", "click");
        map.put("evnet_belong", "live_take");
        interfaceC1433380nILLJII.sendLog(str, map);
    }

    public final void xV(String str) {
        String name;
        String effectId;
        C1434790nKc smallItemConfig;
        C1434790nKc smallItemConfig2;
        C1434790nKc smallItemConfig3;
        String strLJFF;
        if (wV() == null) {
            return;
        }
        if (!InterfaceC1432320nGd.LIZLLL.LIZ(this.k).booleanValue()) {
            wV().setVisibility(8);
            if (_$_findCachedViewById(R.id.yl0) != null) {
                _$_findCachedViewById(R.id.yl0).setAlpha(0.75f);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.k).LIZ().refresh(false, str);
            return;
        }
        if (_$_findCachedViewById(R.id.yl0) != null) {
            _$_findCachedViewById(R.id.yl0).setAlpha(1.0f);
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.k).LIZ().refresh(false, str);
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.k).LIZ();
        String str2 = C1431860nFt.LJIIIIZZ;
        if (iLiveEffectComposerManagerLIZ.LLZL(str2) > 0) {
            wV().setVisibility(8);
            return;
        }
        Sticker sticker = this.d;
        Integer numValueOf = null;
        if (sticker != null && sticker.getSmallItemConfig() != null) {
            wV().setVisibility(0);
            AdjustPercentBar adjustPercentBarWV = wV();
            Sticker sticker2 = this.d;
            if (sticker2 != null) {
                name = sticker2.getName();
            } else {
                name = null;
            }
            adjustPercentBarWV.setTag(name);
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(this.k).LIZ();
            Sticker sticker3 = this.d;
            String str3 = "";
            if (sticker3 == null || (effectId = sticker3.getEffectId()) == null) {
                effectId = "";
            }
            Sticker sticker4 = this.d;
            if (sticker4 != null && (smallItemConfig3 = sticker4.getSmallItemConfig()) != null && (strLJFF = smallItemConfig3.LJFF()) != null) {
                str3 = strLJFF;
            }
            Float fLLLZLL = iLiveEffectComposerManagerLIZ2.LLLZLL(effectId, str3);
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
            AdjustPercentBar adjustPercentBarWV2 = wV();
            Sticker sticker7 = this.d;
            Intrinsics.checkNotNull(sticker7);
            adjustPercentBarWV2.setPercent(C1434810nKe.LIZIZ(sticker7, fLLLZLL.floatValue()));
            Sticker sticker8 = this.d;
            if (sticker8 != null && (smallItemConfig = sticker8.getSmallItemConfig()) != null && smallItemConfig.LIZIZ()) {
                wV().LIZLLL(50, -50, 0, false);
            } else {
                wV().LIZLLL(100, 0, 0, true);
            }
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ3 = C1435400nLb.LIZ(this.k).LIZ();
            Sticker sticker9 = this.d;
            Intrinsics.checkNotNull(sticker9);
            iLiveEffectComposerManagerLIZ3.addCurrentSticker(str2, sticker9, "LiveSmallItemBeautyFragment_refreshView");
            return;
        }
        wV().setVisibility(8);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS52S0100000_15(this, 1));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ylz);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ylz)).LIZLLL();
        wV().LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ef0), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vV(), R.id.icon);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vV(), R.id.v49);
        wV().setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nO3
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
                LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = this.LIZ;
                if (liveSmallItemBeautyFragment.d == null) {
                    return;
                }
                LiveBeautyLogger.LIZIZ = false;
                List<String> list = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZ();
                String str = C1431860nFt.LJIIIIZZ;
                Sticker sticker = this.LIZ.d;
                Intrinsics.checkNotNull(sticker);
                Sticker sticker2 = this.LIZ.d;
                if (sticker2 == null || (smallItemConfig = sticker2.getSmallItemConfig()) == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                    strLJFF = "";
                }
                Sticker sticker3 = this.LIZ.d;
                Intrinsics.checkNotNull(sticker3);
                iLiveEffectComposerManagerLIZ.LLLZIL(str, sticker, strLJFF, C1434810nKe.LIZJ(i, sticker3), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                LiveAccessibilityHelper.LJIILJJIL(this.LIZ.wV());
                C1434230nJi.LIZ(this.LIZ.k);
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter(uV());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vV(), new ACListenerS41S0100000_3(this, 38));
        xV("LiveSmallItemBeautyFragment_beautyInitView");
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIIZ().LIZIZ();
        C1435400nLb.LIZ(this.k).LIZIZ().LIZIZ().LIZJ(this.s, C1431860nFt.LJIIIIZZ, false);
        if (C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.k).LIZIZ().LJIIL().LIZIZ(this.n, C1431860nFt.LJIIIIZZ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0d, viewGroup, false);
    }
}
