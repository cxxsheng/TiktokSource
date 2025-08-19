package com.bytedance.android.live.effect.beauty.makeups;

import X.C04YA;
import X.C07IB;
import X.C1431860nFt;
import X.C1434790nKc;
import X.C1435050nL2;
import X.C1435090nL6;
import X.C1435100nL7;
import X.C1435130nLA;
import X.C1435160nLD;
import X.C1435400nLb;
import X.C1621630sBy;
import X.InterfaceC1433650nIm;
import X.InterfaceC1433980nJJ;
import X.InterfaceC1434040nJP;
import X.InterfaceC1435550nLq;
import Y.ACListenerS67S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyFragment;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveMakeupsBeautyFragment extends C04YA {
    public static final /* synthetic */ int o = 0;
    public Sticker d;
    public boolean j;
    public boolean k;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 491));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 490));
    public final Map<String, C1435100nL7> g = new HashMap();
    public LiveEffectContextFactoryDelegate$Type h = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final C1435130nLA l = new InterfaceC1433650nIm() { // from class: X.0nLA
        @Override // X.InterfaceC1433670nIo
        public final void LLILLL(String str, Sticker sticker, String str2, float f) {
            C1433660nIn.LIZ(this, str, sticker, str2, f);
        }

        @Override // X.InterfaceC1433650nIm
        public final void LLIILII(final String str, final Sticker sticker, final String str2, final float f, HashMap<String, String> map) {
            View view_$_findCachedViewById;
            LiveMakeupsBeautyFragment liveMakeupsBeautyFragment = this.a;
            if (liveMakeupsBeautyFragment.j && liveMakeupsBeautyFragment.k && (view_$_findCachedViewById = liveMakeupsBeautyFragment._$_findCachedViewById(R.id.qfw)) != null) {
                final LiveMakeupsBeautyFragment liveMakeupsBeautyFragment2 = this.a;
                TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nLC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1435160nLD c1435160nLDUV = liveMakeupsBeautyFragment2.uV();
                        String str3 = str;
                        Sticker sticker2 = sticker;
                        String str4 = str2;
                        float f2 = f;
                        c1435160nLDUV.getClass();
                        C1433660nIn.LIZ(c1435160nLDUV, str3, sticker2, str4, f2);
                    }
                });
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C1435050nL2 f5770m = new InterfaceC1435550nLq() { // from class: X.0nL2
        @Override // X.InterfaceC1435550nLq
        public final void LIZ() throws Throwable {
            this.LIZ.vV();
            this.LIZ.refreshView();
        }

        @Override // X.InterfaceC1435550nLq
        public final void onChange() {
            LiveMakeupsBeautyFragment liveMakeupsBeautyFragment = this.LIZ;
            liveMakeupsBeautyFragment.getClass();
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveMakeupsBeautyFragment.h).LIZ().LLLLLLLLLL(C1431860nFt.LJIIJ, null, true, "LiveMakeupsBeautyFragment_onBeautyModeChange");
            C1435400nLb.LIZ(liveMakeupsBeautyFragment.h).LIZIZ().LJIIJJI().LJFF(liveMakeupsBeautyFragment.n);
        }
    };
    public final C1435090nL6 n = new InterfaceC1433980nJJ() { // from class: X.0nL6
        @Override // X.InterfaceC1433980nJJ
        public final void onError() {
            LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.qfv);
            if (loadingStatusView != null) {
                loadingStatusView.LIZJ();
            }
        }

        @Override // X.InterfaceC1433980nJJ
        public final void onSuccess(List<Sticker> stickerList) throws Throwable {
            Intrinsics.checkNotNullParameter(stickerList, "stickerList");
            if (stickerList.isEmpty()) {
                C1436050nMe.LIZLLL(1000, C1431860nFt.LJIIJ, "empty list");
            }
            C1435160nLD c1435160nLDUV = this.LIZ.uV();
            c1435160nLDUV.getClass();
            ((ArrayList) c1435160nLDUV.d).clear();
            ((ArrayList) c1435160nLDUV.d).addAll(stickerList);
            ((ArrayList) c1435160nLDUV.e).clear();
            List<String> list = c1435160nLDUV.e;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickerList, 10));
            Iterator<T> it = stickerList.iterator();
            while (it.hasNext()) {
                arrayList.add(((Sticker) it.next()).getEffectId());
            }
            ((ArrayList) list).addAll(arrayList);
            c1435160nLDUV.notifyDataSetChanged();
            LiveMakeupsBeautyFragment liveMakeupsBeautyFragment = this.LIZ;
            if (liveMakeupsBeautyFragment.j) {
                LoadingStatusView loadingStatusView = (LoadingStatusView) liveMakeupsBeautyFragment._$_findCachedViewById(R.id.qfv);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZ();
                }
            } else if (liveMakeupsBeautyFragment._$_findCachedViewById(R.id.qfv) != null) {
                this.LIZ._$_findCachedViewById(R.id.qfv).setVisibility(8);
            }
            this.LIZ.vV();
        }
    };

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveMakeupsBeautyFragment";
    }

    public final C1435160nLD uV() {
        return (C1435160nLD) this.e.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.h).LIZ().LLZ(this.l);
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        C1435160nLD c1435160nLDUV = uV();
        c1435160nLDUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(c1435160nLDUV.b).LIZIZ().LJIIJJI().LIZLLL(c1435160nLDUV.i);
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1435160nLD c1435160nLDUV = uV();
        c1435160nLDUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(c1435160nLDUV.b).LIZIZ().LJIIJJI().LJ(c1435160nLDUV.i);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.h).LIZIZ().LJIIL().LIZLLL(this.f5770m, C1431860nFt.LJIIJ);
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public final void vV() throws Throwable {
        List<String> list = LiveEffectContext.LJII;
        this.d = C1435400nLb.LIZ(this.h).LIZIZ().LJIIJJI().LJIIIZ();
        int i = 0;
        C1435400nLb.LIZ(this.h).LIZIZ().LJIIJJI().LIZJ(false, "LiveMakeupsBeautyFragment_resetSelectSticker_", this.d);
        C1435160nLD c1435160nLDUV = uV();
        Sticker sticker = this.d;
        int i2 = c1435160nLDUV.f;
        Iterator it = ((ArrayList) c1435160nLDUV.d).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((Sticker) it.next()).equals(sticker)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i3 = i + 1;
        c1435160nLDUV.f = i3;
        if (i3 >= 0 && i3 < c1435160nLDUV.getItemCount()) {
            c1435160nLDUV.notifyItemChanged(i2);
            c1435160nLDUV.notifyItemChanged(c1435160nLDUV.f);
        }
        refreshView();
    }

    public final void refreshView() throws Throwable {
        List<C1434790nKc> composerConfigList;
        Sticker sticker;
        List<C1434790nKc> composerConfigList2;
        String effectId;
        String effectId2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        String effectId3;
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.xmr);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL(C1431860nFt.LJIIJ) > 0 || getContext() == null) {
            return;
        }
        Sticker sticker2 = this.d;
        if (sticker2 != null) {
            composerConfigList = sticker2.getComposerConfigList();
        } else {
            composerConfigList = null;
        }
        if (!Lists.isEmpty(composerConfigList) && (sticker = this.d) != null && (composerConfigList2 = sticker.getComposerConfigList()) != null) {
            for (C1434790nKc c1434790nKc : composerConfigList2) {
                if (!((HashMap) this.g).containsKey(c1434790nKc.LJFF())) {
                    Context context = getContext();
                    if (this.j && context != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = new BeautifyAdjustPercentBar(context, null, 6, 0);
                    } else {
                        Object value = this.f.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) value, R.layout.__res_0x7f0d3b24, (ViewGroup) _$_findCachedViewById(R.id.xmr), false);
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Sticker sticker3 = this.d;
                    Intrinsics.checkNotNull(sticker3);
                    C1435100nL7 c1435100nL7 = new C1435100nL7(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, sticker3, c1434790nKc);
                    Map<String, C1435100nL7> map = this.g;
                    StringBuilder sb = StringBuilderCache.get();
                    Sticker sticker4 = this.d;
                    if (sticker4 != null) {
                        effectId3 = sticker4.getEffectId();
                    } else {
                        effectId3 = null;
                    }
                    sb.append(effectId3);
                    sb.append(c1434790nKc.LJFF());
                    ((HashMap) map).put(StringBuilderCache.release(sb), c1435100nL7);
                }
                Map<String, C1435100nL7> map2 = this.g;
                StringBuilder sb2 = StringBuilderCache.get();
                Sticker sticker5 = this.d;
                if (sticker5 != null) {
                    effectId = sticker5.getEffectId();
                } else {
                    effectId = null;
                }
                sb2.append(effectId);
                sb2.append(c1434790nKc.LJFF());
                C1435100nL7 c1435100nL72 = (C1435100nL7) ((HashMap) map2).get(StringBuilderCache.release(sb2));
                if (c1435100nL72 != null) {
                    ((ViewGroup) _$_findCachedViewById(R.id.xmr)).addView(c1435100nL72.LIZ);
                    List<String> list2 = LiveEffectContext.LJII;
                    InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(this.h).LIZIZ().LJIIJJI();
                    Sticker sticker6 = this.d;
                    if (sticker6 == null || (effectId2 = sticker6.getEffectId()) == null) {
                        effectId2 = "";
                    }
                    int iLIZIZ = interfaceC1434040nJPLJIIJJI.LIZIZ(effectId2, c1434790nKc);
                    View view = c1435100nL72.LIZ;
                    if (view instanceof BeautifyAdjustPercentBar) {
                        ((BeautifyAdjustPercentBar) view).setPercent(iLIZIZ);
                    } else {
                        c1435100nL72.LIZLLL.setPercent(iLIZIZ);
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) throws Throwable {
        super.onHiddenChanged(z);
        if (!z) {
            vV();
        }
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
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3af9, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS67S0100000_30(this, 20));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.qfv);
        C07IB c07ib = new C07IB(getContext());
        c07ib.LIZLLL = viewInflate;
        c07ib.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ib);
        if (!this.j || ((ArrayList) uV().d).isEmpty()) {
            ((LoadingStatusView) _$_findCachedViewById(R.id.qfv)).LIZLLL();
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.h).LIZ().LLLLLL(this.l);
        if (this.j) {
            ((RecyclerView) _$_findCachedViewById(R.id.qfw)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T6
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
        ((RecyclerView) _$_findCachedViewById(R.id.qfw)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.qfw)).setAdapter(uV());
        if (this.j) {
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.qfw), C1621630sBy.LIZJ(102.0f));
            LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.xmr), C1621630sBy.LIZJ(228.0f));
        }
        refreshView();
        C1435400nLb.LIZ(this.h).LIZIZ().LJIIJJI().LJFF(this.n);
        vV();
        if (C1435400nLb.LIZ(this.h).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.h).LIZIZ().LJIIL().LIZIZ(this.f5770m, C1431860nFt.LJIIJ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0c, viewGroup, false);
    }
}
