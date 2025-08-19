package com.bytedance.android.live.effect.beauty;

import X.C1424990n4o;
import X.C1425000n4p;
import X.C1431860nFt;
import X.C1434280nJn;
import X.C1435030nL0;
import X.C1435240nLL;
import X.C1435250nLM;
import X.C1435400nLb;
import X.C1621630sBy;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433380nIL;
import X.InterfaceC1435550nLq;
import X.InterfaceC1435890nMO;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.livesdk.config.LIVE_BLOCK_CODE_OPT;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveBeautifyFragmentNew extends Fragment implements SceneInterface {
    public static final Map<BeautifyTemplate.BeautifyContentType, Integer> x = MapsKt__MapsKt.mapOf(TuplesKt.to(BeautifyTemplate.BeautifyContentType.BEAUTY_TEMPLATE, Integer.valueOf(R.string.__res_0x7f1195e6)), TuplesKt.to(BeautifyTemplate.BeautifyContentType.BEAUTY, Integer.valueOf(R.string.__res_0x7f1195e7)), TuplesKt.to(BeautifyTemplate.BeautifyContentType.MAKEUPS, Integer.valueOf(R.string.__res_0x7f1195e1)), TuplesKt.to(BeautifyTemplate.BeautifyContentType.FILTER, Integer.valueOf(R.string.__res_0x7f119608)), TuplesKt.to(BeautifyTemplate.BeautifyContentType.BODY_BEAUTY, Integer.valueOf(R.string.__res_0x7f1195ec)), TuplesKt.to(BeautifyTemplate.BeautifyContentType.STICKER, Integer.valueOf(R.string.__res_0x7f11960a)));
    public boolean e;
    public Integer g;
    public long j;

    /* renamed from: t, reason: collision with root package name */
    public BeautifyTemplate.BeautifyContentType f5764t;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public LiveEffectContextFactoryDelegate$Type f = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final Map<BeautifyTemplate.BeautifyContentType, Pair<C1435240nLL, Fragment>> h = new LinkedHashMap();
    public boolean k = LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 474));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5763m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 475));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 479));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 478));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 476));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 480));
    public final C1435250nLM r = new InterfaceC1435890nMO() { // from class: X.0nLM
        @Override // X.InterfaceC1435890nMO
        public final void beforeAdd(String str, Sticker sticker) {
        }

        @Override // X.InterfaceC1435890nMO
        public final void onChange(boolean z, String str, Sticker sticker) {
            if (z) {
                String str2 = C1431860nFt.LJIIJ;
                if (StringUtils.equal(str, str2)) {
                    LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.a;
                    liveBeautifyFragmentNew.getClass();
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(liveBeautifyFragmentNew.f).LIZIZ().getLiveComposerPresenter().G4(str2, new C1435270nLO(liveBeautifyFragmentNew), true, true);
                }
            }
        }
    };
    public BeautifyTemplate s = new BeautifyTemplate(CollectionsKt__CollectionsJVMKt.listOf(BeautifyTemplate.BeautifyContentType.BEAUTY));
    public String u = C1431860nFt.LIZJ;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 477));
    public final C1435030nL0 w = new InterfaceC1435550nLq() { // from class: X.0nL0
        @Override // X.InterfaceC1435550nLq
        public final void LIZ() {
        }

        @Override // X.InterfaceC1435550nLq
        public final void onChange() {
            View view;
            View view2;
            LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.LIZ;
            for (Map.Entry entry : ((LinkedHashMap) liveBeautifyFragmentNew.h).entrySet()) {
                C1435240nLL c1435240nLL = (C1435240nLL) ((Pair) entry.getValue()).getFirst();
                Map<BeautifyTemplate.BeautifyContentType, Integer> map = LiveBeautifyFragmentNew.x;
                String strLIZ = C1435040nL1.LIZ((BeautifyTemplate.BeautifyContentType) entry.getKey(), liveBeautifyFragmentNew.k);
                InterfaceC1435140nLB.LIZ.getClass();
                if (C1435060nL3.LIZIZ.contains(strLIZ)) {
                    List<String> list = LiveEffectContext.LJII;
                    if (C1435400nLb.LIZ(liveBeautifyFragmentNew.f).LIZIZ().LJIIJ().LJIIIZ(strLIZ, "") != C1435400nLb.LIZ(liveBeautifyFragmentNew.f).LIZIZ().LJIIJ().LJIIL(strLIZ)) {
                        if (c1435240nLL != null && (view2 = c1435240nLL.f) != null) {
                            view2.setVisibility(0);
                        }
                    }
                }
                if (c1435240nLL != null && (view = c1435240nLL.f) != null) {
                    view.setVisibility(4);
                }
            }
            for (Map.Entry entry2 : ((LinkedHashMap) this.LIZ.h).entrySet()) {
                Map<BeautifyTemplate.BeautifyContentType, Integer> map2 = LiveBeautifyFragmentNew.x;
                String strLIZ2 = C1435040nL1.LIZ((BeautifyTemplate.BeautifyContentType) entry2.getKey(), this.LIZ.k);
                List<String> list2 = LiveEffectContext.LJII;
                if (!C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LJIIL().LJ().contains(strLIZ2)) {
                    String str = C1431860nFt.LJIIIIZZ;
                    if (Intrinsics.areEqual(strLIZ2, str)) {
                        C1435400nLb.LIZ(this.LIZ.f).LIZ().LLLLLLLLLL(str, null, true, "LiveSmallItemBeautyFragment_onBeautyModeChange");
                        C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LIZIZ().LIZJ(null, str, LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ());
                    } else if (Intrinsics.areEqual(strLIZ2, "beautyclassify")) {
                        C1435400nLb.LIZ(this.LIZ.f).LIZ().LLLLLLLLLL(str, null, true, "LiveBeautySecondLevelFragment_onBeautyModeChange");
                        C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LJIILLIIL().LIZJ("beautyclassify", this.LIZ.f, null, false);
                    } else if (Intrinsics.areEqual(strLIZ2, C1431860nFt.LJIIJJI)) {
                        C1435400nLb.LIZ(this.LIZ.f).LIZ().LLLLLLLLLL(C1431860nFt.LIZ, null, true, "LiveMakeupsBeautyFragment_onBeautyModeChange");
                        C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LJI().LJFF(null, this.LIZ.d);
                    } else {
                        String str2 = C1431860nFt.LJIIJ;
                        if (Intrinsics.areEqual(strLIZ2, str2)) {
                            C1435400nLb.LIZ(this.LIZ.f).LIZ().LLLLLLLLLL(str2, null, true, "LiveMakeupsBeautyFragment_onBeautyModeChange");
                            C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LJIIJJI().LJI(null);
                        } else if (Intrinsics.areEqual(strLIZ2, "livebody")) {
                            C1435400nLb.LIZ(this.LIZ.f).LIZ().LLLLLLLLLL("livebody", null, true, "LiveBodyBeautyListFragment_onBeautyModeChange");
                            C1435400nLb.LIZ(this.LIZ.f).LIZIZ().LJIJ().LIZIZ(null);
                        }
                    }
                }
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/LiveBeautifyFragmentNew";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBeautifyFragmentNew";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.f).LIZIZ().LJIIL().LIZLLL(this.w, "");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.e = false;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.f).LIZ().LLLLZLL(this.r);
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public final void uV() {
        C1435240nLL c1435240nLLZV = zV(BeautifyTemplate.BeautifyContentType.BODY_BEAUTY);
        if (c1435240nLLZV != null) {
            Boolean boolLIZ = InterfaceC1432320nGd.LJIIZILJ.LIZ(this.f);
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            c1435240nLLZV.setDotVisibility(boolLIZ.booleanValue());
        }
    }

    public final void wV() {
        C1435240nLL c1435240nLLZV = zV(BeautifyTemplate.BeautifyContentType.STICKER);
        if (c1435240nLLZV != null) {
            Boolean boolLIZ = InterfaceC1432320nGd.LJIJ.LIZ(this.f);
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            c1435240nLLZV.setDotVisibility(boolLIZ.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final void changeView() {
        ?? r2;
        int i;
        for (BeautifyTemplate.BeautifyContentType beautifyContentType : ((LinkedHashMap) this.h).keySet()) {
            C1435240nLL c1435240nLLZV = zV(beautifyContentType);
            if (c1435240nLLZV != null) {
                if (this.f5764t == beautifyContentType) {
                    r2 = 1;
                } else {
                    r2 = 0;
                }
                TextView textView = c1435240nLLZV.a;
                if (textView != null) {
                    if (r2 != 0) {
                        i = R.color.__res_0x7f061ee2;
                    } else {
                        i = R.color.__res_0x7f061ee3;
                    }
                    textView.setTextColor(C1621630sBy.LJ(i));
                }
                TextView textView2 = c1435240nLLZV.a;
                if (textView2 != 0) {
                    textView2.setTypeface(Typeface.DEFAULT, r2);
                }
                View view = c1435240nLLZV.c;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJJII(view, r2);
                }
                c1435240nLLZV.d = r2;
            }
        }
    }

    public final Fragment xV(BeautifyTemplate.BeautifyContentType beautifyContentType) {
        Pair pair = (Pair) ((LinkedHashMap) this.h).get(beautifyContentType);
        if (pair != null) {
            return (Fragment) pair.getSecond();
        }
        return null;
    }

    public final C1435240nLL zV(BeautifyTemplate.BeautifyContentType beautifyContentType) {
        Pair pair = (Pair) ((LinkedHashMap) this.h).get(beautifyContentType);
        if (pair != null) {
            return (C1435240nLL) pair.getFirst();
        }
        return null;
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

    public final void vV(final BeautifyTemplate.BeautifyContentType beautifyContentType) {
        String str;
        Fragment fragmentXV;
        BeautifyTemplate.BeautifyContentType beautifyContentType2 = BeautifyTemplate.BeautifyContentType.BODY_BEAUTY;
        if (beautifyContentType == beautifyContentType2) {
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf(((LinkedHashMap) this.h).keySet(), beautifyContentType) + 1;
            HashMap map = new HashMap();
            map.put("click_position", String.valueOf(iIndexOf));
            C1425000n4p.LIZIZ("livesdk_anchor_beautybody_icon_click", C1424990n4o.LIZ, map);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0nPA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    try {
                        Fragment fragmentXV2 = this.a.xV(beautifyContentType);
                        if (this.a._$_findCachedViewById(R.id.u3y) != null && (fragmentXV2 instanceof C1436890nO0)) {
                            int childCount = ((LinearLayout) this.a._$_findCachedViewById(R.id.u3y)).getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = ((LinearLayout) this.a._$_findCachedViewById(R.id.u3y)).getChildAt(i);
                                if (childAt.getId() == -1) {
                                    childAt.setId(View.generateViewId());
                                    SceneContextHookUtil.setViewInvokePoint(childAt, "com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew$changeFragment$1.run()");
                                }
                                if (i != 0) {
                                    ((LinearLayout) this.a._$_findCachedViewById(R.id.u3y)).getChildAt(i - 1).setAccessibilityTraversalBefore(childAt.getId());
                                }
                            }
                            if (this.a._$_findCachedViewById(R.id.u3y) != null && ((C1436890nO0) fragmentXV2).getView() != null) {
                                View view2 = (View) SequencesKt___SequencesKt.last(UtilityKotlinExtentionsKt.LJII((ViewGroup) this.a._$_findCachedViewById(R.id.u3y)));
                                View view3 = ((C1436890nO0) fragmentXV2).getView();
                                if (view3 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v4__res_0x7f0a90b8);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                }
                                view2.setAccessibilityTraversalBefore(((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getId());
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautifyFragmentNew$changeFragment$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (this.f5764t == beautifyContentType) {
            return;
        }
        if (beautifyContentType == beautifyContentType2) {
            InterfaceC1432320nGd.LJIIZILJ.LIZJ(this.f, Boolean.FALSE);
            uV();
        }
        if (beautifyContentType == BeautifyTemplate.BeautifyContentType.STICKER) {
            InterfaceC1432320nGd.LJIJ.LIZJ(this.f, Boolean.FALSE);
            wV();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        for (BeautifyTemplate.BeautifyContentType beautifyContentType3 : ((LinkedHashMap) this.h).keySet()) {
            if (beautifyContentType != beautifyContentType3 && (fragmentXV = xV(beautifyContentType3)) != null) {
                fragmentTransactionBeginTransaction.hide(fragmentXV);
            }
        }
        Fragment fragmentXV2 = xV(beautifyContentType);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.e3p);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.content_layout);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(this.f).LJII();
        Intrinsics.checkNotNullParameter(beautifyContentType, "beautifyContentType");
        int i = C1434280nJn.LIZ[beautifyContentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "livesdk_anchor_beautybody_tab_show";
                    }
                } else {
                    str = "livesdk_filter_tab_show";
                }
            } else {
                str = "livesdk_makeup_tab_show";
            }
        } else {
            str = "livesdk_beauty_tab_show";
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("event_page", this.d);
        interfaceC1433380nILLJII.sendLog(str, map2);
        if (fragmentXV2 != null) {
            if (fragmentXV2.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragmentXV2);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.content_layout, fragmentXV2);
                fragmentTransactionBeginTransaction.show(fragmentXV2);
            }
        }
        if (LIVE_BLOCK_CODE_OPT.INSTANCE.getValue().booleanValue()) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        this.f5764t = beautifyContentType;
    }

    public final void AV(final EffectChannelResponse effectChannelResponse, final int i) {
        C1435240nLL c1435240nLLZV;
        if (i < effectChannelResponse.getAllCategoryEffects().size() && i != 30) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.f).LIZIZ().LJIIJJI().LJIIJ(effectChannelResponse.getAllCategoryEffects().get(i), new IIsTagNeedUpdatedListener() { // from class: X.0nLN
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                public final void onTagNeedNotUpdate() {
                    this.LIZ.AV(effectChannelResponse, i + 1);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                public final void onTagNeedUpdate() {
                    C1435240nLL c1435240nLLZV2;
                    LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.LIZ;
                    if (liveBeautifyFragmentNew.e && (c1435240nLLZV2 = liveBeautifyFragmentNew.zV(BeautifyTemplate.BeautifyContentType.MAKEUPS)) != null) {
                        c1435240nLLZV2.setDotVisibility(true);
                    }
                }
            });
        } else if (this.e && (c1435240nLLZV = zV(BeautifyTemplate.BeautifyContentType.MAKEUPS)) != null) {
            c1435240nLLZV.setDotVisibility(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0257  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0b, viewGroup, false);
    }
}
