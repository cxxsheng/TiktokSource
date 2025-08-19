package com.bytedance.android.live.effect.beauty.smallitem;

import X.C04YA;
import X.C07IB;
import X.C1425000n4p;
import X.C1431860nFt;
import X.C1434120nJX;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1436980nO9;
import X.C1436990nOA;
import X.C1437020nOD;
import X.C1437090nOK;
import X.C1437300nOf;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433380nIL;
import X.InterfaceC1433650nIm;
import X.InterfaceC1434210nJg;
import X.InterfaceC1434220nJh;
import X.InterfaceC1435550nLq;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS67S0100000_30;
import Y.ASListenerS20S0100000_30;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecLevelSlidingTab;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecondLevelFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveBeautySecondLevelFragment extends C04YA {
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public final C1436990nOA B;
    public boolean C;
    public Sticker d;
    public View e;
    public View g;
    public C1434120nJX k;
    public final TransmitHandler r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1436980nO9 f5774t;
    public final Lazy u;
    public final Lazy v;
    public View w;
    public View x;
    public final C1437020nOD y;
    public final C1437090nOK z;
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean f = true;
    public final int h = R.layout.__res_0x7f0d3b1a;
    public final int j = R.layout.__res_0x7f0d3af8;
    public LiveEffectContextFactoryDelegate$Type l = LiveEffectContextFactoryDelegate$Type.DEFAULT;

    /* renamed from: m, reason: collision with root package name */
    public final C1437300nOf f5773m = new C1437300nOf("beautyclassify");
    public String n = "";
    public final ArrayList<Integer> o = new ArrayList<>();
    public final ArrayList<Integer> p = new ArrayList<>();
    public final boolean q = LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZIZ();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/smallitem/LiveBeautySecondLevelFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBeautySecondLevelFragment";
    }

    public final View AV() {
        return (View) this.u.getValue();
    }

    public final LiveSmallItemBeautyTemplateAdapter vV() {
        return (LiveSmallItemBeautyTemplateAdapter) this.s.getValue();
    }

    public final View zV() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.l).LIZ().LLZ(this.z);
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = vV();
        liveSmallItemBeautyTemplateAdapterVV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveSmallItemBeautyTemplateAdapterVV.c).LIZIZ().LIZIZ().LJ(liveSmallItemBeautyTemplateAdapterVV.n);
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.l).LIZIZ().LJIIL().LIZLLL(this.f5774t, "beautyclassify");
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = vV();
        liveSmallItemBeautyTemplateAdapterVV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveSmallItemBeautyTemplateAdapterVV.c).LIZIZ().LIZIZ().LIZ(liveSmallItemBeautyTemplateAdapterVV.n);
        if (!this.C) {
            BV("on resume");
        } else {
            this.C = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0nO9] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0nOD] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0nOK] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0nOA] */
    public LiveBeautySecondLevelFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveBeautySecondLevelFragment_<init>_mHandler");
        this.r = transmitHandler;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 492));
        this.f5774t = new InterfaceC1435550nLq() { // from class: X.0nO9
            @Override // X.InterfaceC1435550nLq
            public final void LIZ() {
                this.LIZ.BV("BeautyModeChangeListener_onChangeComplete");
            }

            @Override // X.InterfaceC1435550nLq
            public final void onChange() {
                LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = this.LIZ;
                liveBeautySecondLevelFragment.getClass();
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZ().LLLLLLLLLL(C1431860nFt.LJIIIIZZ, null, true, "LiveBeautySecondLevelFragment_onBeautyModeChange");
                C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZIZ().LJIILLIIL().LIZJ("beautyclassify", liveBeautySecondLevelFragment.l, new WeakReference<>(liveBeautySecondLevelFragment.y), true);
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 494));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 493));
        this.y = new InterfaceC1434210nJg() { // from class: X.0nOD
            @Override // X.InterfaceC1434210nJg
            public final void onError() throws JSONException {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
                if (C1434330nJs.LIZ.getValue().booleanValue()) {
                    this.LIZ.f5773m.LJIJ();
                }
            }

            @Override // X.InterfaceC1434210nJg
            public final void onSuccess(final List<? extends EffectCategoryModel> stickerCategoryList) {
                Intrinsics.checkNotNullParameter(stickerCategoryList, "stickerCategoryList");
                final LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = this.LIZ;
                liveBeautySecondLevelFragment.r.post(new Runnable() { // from class: X.0nO8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final LiveBeautySecondLevelFragment liveBeautySecondLevelFragment2 = liveBeautySecondLevelFragment;
                        List<EffectCategoryModel> list = stickerCategoryList;
                        if (!liveBeautySecondLevelFragment2.isDestroyed() && list != null && !list.isEmpty()) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((EffectCategoryModel) it.next()).getName());
                            }
                            LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao);
                            ((ArrayList) liveBeautySecLevelSlidingTab.A).clear();
                            ((ArrayList) liveBeautySecLevelSlidingTab.A).addAll(arrayList);
                            liveBeautySecLevelSlidingTab.LIZ();
                            ((LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao)).setOnClickItemListener(new C0X0Z() { // from class: X.0nOM
                                @Override // X.C0X0Z
                                public final void LIZ(int i) {
                                    RecyclerView.LayoutManager layoutManager = ((RecyclerView) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.yl0)).getLayoutManager();
                                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(liveBeautySecondLevelFragment2.wV(i), 0);
                                    liveBeautySecondLevelFragment2.CV(i);
                                }
                            });
                            ((LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao)).LIZIZ(0);
                            List<String> list2 = LiveEffectContext.LJII;
                            C1435400nLb.LIZ(liveBeautySecondLevelFragment2.l).LIZIZ().LJIILLIIL().LIZ(liveBeautySecondLevelFragment2.l, "beautyclassify", list, liveBeautySecondLevelFragment2.B);
                        }
                    }
                });
            }
        };
        this.z = new InterfaceC1433650nIm() { // from class: X.0nOK
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(final String str, final Sticker sticker, final String str2, final float f, HashMap<String, String> map) {
                View view_$_findCachedViewById;
                LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = this.a;
                if (liveBeautySecondLevelFragment.A && (view_$_findCachedViewById = liveBeautySecondLevelFragment._$_findCachedViewById(R.id.yl0)) != null) {
                    final LiveBeautySecondLevelFragment liveBeautySecondLevelFragment2 = this.a;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nON
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = liveBeautySecondLevelFragment2.vV();
                            String str3 = str;
                            Sticker sticker2 = sticker;
                            String str4 = str2;
                            float f2 = f;
                            liveSmallItemBeautyTemplateAdapterVV.getClass();
                            C1433660nIn.LIZ(liveSmallItemBeautyTemplateAdapterVV, str3, sticker2, str4, f2);
                        }
                    });
                }
            }
        };
        this.B = new InterfaceC1434220nJh() { // from class: X.0nOA
            @Override // X.InterfaceC1434220nJh
            public final void onError() throws JSONException {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
                if (C1434330nJs.LIZ.getValue().booleanValue()) {
                    this.LIZ.f5773m.LJIJ();
                }
            }

            @Override // X.InterfaceC1434220nJh
            public final void LIZ(final List<Sticker> stickerList, final List<Integer> list) {
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                if (stickerList.isEmpty()) {
                    LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                    if (loadingStatusView != null) {
                        loadingStatusView.LIZJ();
                        return;
                    }
                    return;
                }
                final LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = this.LIZ;
                liveBeautySecondLevelFragment.r.post(new Runnable() { // from class: X.0nO6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int size;
                        List listEmptyList;
                        LiveBeautySecondLevelFragment liveBeautySecondLevelFragment2 = liveBeautySecondLevelFragment;
                        List<Sticker> list2 = stickerList;
                        List<Integer> list3 = list;
                        liveBeautySecondLevelFragment2.getClass();
                        Intrinsics.checkNotNullParameter(list2, "stickerList");
                        if (!liveBeautySecondLevelFragment2.isDestroyed()) {
                            if (list2.isEmpty()) {
                                C1436050nMe.LIZLLL(1000, C1431860nFt.LJIIIIZZ, "empty list");
                            }
                            if (liveBeautySecondLevelFragment2.q) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
                                for (Object obj : list2) {
                                    linkedHashMap.put(((Sticker) obj).getResourceId(), obj);
                                }
                                List<String> list4 = LiveEffectContext.LJII;
                                C1434080nJT c1434080nJTLIZ = C1435400nLb.LIZ(liveBeautySecondLevelFragment2.l).LIZIZ().LIZ();
                                int i = c1434080nJTLIZ.LJI;
                                if (i > 0) {
                                    listEmptyList = CollectionsKt___CollectionsKt.take(c1434080nJTLIZ.LJ, i);
                                } else {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                if (!listEmptyList.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = listEmptyList.iterator();
                                    while (it.hasNext()) {
                                        Object obj2 = linkedHashMap.get(it.next());
                                        if (obj2 != null) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    list2 = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) list2);
                                    size = arrayList.size();
                                    if (size > 0) {
                                        LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao);
                                        ((ArrayList) liveBeautySecLevelSlidingTab.A).add(0, "我的常用");
                                        liveBeautySecLevelSlidingTab.LIZ();
                                        ((LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao)).LIZIZ(0);
                                    }
                                } else {
                                    size = 0;
                                }
                            } else {
                                size = 0;
                            }
                            LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = liveBeautySecondLevelFragment2.vV();
                            liveSmallItemBeautyTemplateAdapterVV.getClass();
                            Intrinsics.checkNotNullParameter(list2, "list");
                            ((ArrayList) liveSmallItemBeautyTemplateAdapterVV.e).clear();
                            ((ArrayList) liveSmallItemBeautyTemplateAdapterVV.f).clear();
                            ((LinkedHashMap) liveSmallItemBeautyTemplateAdapterVV.g).clear();
                            ((ArrayList) liveSmallItemBeautyTemplateAdapterVV.e).addAll(list2);
                            List<String> list5 = liveSmallItemBeautyTemplateAdapterVV.f;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((Sticker) it2.next()).getEffectId());
                            }
                            ((ArrayList) list5).addAll(arrayList2);
                            liveSmallItemBeautyTemplateAdapterVV.notifyDataSetChanged();
                            liveBeautySecondLevelFragment2.CV(0);
                            if (liveBeautySecondLevelFragment2.d == null && InterfaceC1432320nGd.LIZLLL.LIZ(liveBeautySecondLevelFragment2.l).booleanValue() && (!list2.isEmpty())) {
                                liveBeautySecondLevelFragment2.d = list2.get(0);
                            }
                            if (liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.ylz) != null) {
                                liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.ylz).setVisibility(8);
                            }
                            if (list3 != null) {
                                liveBeautySecondLevelFragment2.o.clear();
                                if (liveBeautySecondLevelFragment2.q && size > 0) {
                                    liveBeautySecondLevelFragment2.o.add(Integer.valueOf(size));
                                }
                                Iterator<T> it3 = list3.iterator();
                                int i2 = 0;
                                while (it3.hasNext()) {
                                    int i3 = i2 + 1;
                                    int iIntValue = ((Number) it3.next()).intValue();
                                    if (iIntValue == 0) {
                                        LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab2 = (LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao);
                                        if (i2 >= 0) {
                                            if (i2 < ((ArrayList) liveBeautySecLevelSlidingTab2.A).size()) {
                                                ((ArrayList) liveBeautySecLevelSlidingTab2.A).remove(i2);
                                                liveBeautySecLevelSlidingTab2.LIZ();
                                            }
                                        } else {
                                            liveBeautySecLevelSlidingTab2.getClass();
                                        }
                                    } else {
                                        liveBeautySecondLevelFragment2.o.add(Integer.valueOf(iIntValue));
                                    }
                                    i2 = i3;
                                }
                                ((LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment2._$_findCachedViewById(R.id.cao)).LIZIZ(0);
                            }
                            liveBeautySecondLevelFragment2.p.clear();
                            int size2 = liveBeautySecondLevelFragment2.o.size();
                            for (int i4 = 1; i4 < size2; i4++) {
                                liveBeautySecondLevelFragment2.p.add(Integer.valueOf(liveBeautySecondLevelFragment2.wV(i4)));
                            }
                            liveBeautySecondLevelFragment2.BV("LiveBeautySecondLevelFragment_beautyLoadCallback_onSuccess");
                            C1434120nJX c1434120nJX = liveBeautySecondLevelFragment2.k;
                            if (c1434120nJX != null) {
                                C1425000n4p.LIZ(c1434120nJX.LIZ, c1434120nJX.LIZIZ, liveBeautySecondLevelFragment2.l);
                            }
                        }
                    }
                });
            }
        };
        this.C = true;
    }

    public final void uV() {
        int iLIZ;
        String strLJFF;
        float fFloatValue;
        List<String> list = LiveEffectContext.LJII;
        boolean z = false;
        for (Sticker sticker : C1435400nLb.LIZ(this.l).LIZ().getCurrentSticker(C1431860nFt.LJIIIIZZ)) {
            C1434790nKc c1434790nKc = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) sticker.getComposerConfigList());
            if (c1434790nKc != null) {
                iLIZ = c1434790nKc.LIZ();
            } else {
                iLIZ = 0;
            }
            float fLIZJ = C1434810nKe.LIZJ(iLIZ, sticker);
            List<String> list2 = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.l).LIZ();
            String effectId = sticker.getEffectId();
            C1434790nKc c1434790nKc2 = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) sticker.getComposerConfigList());
            if (c1434790nKc2 == null || (strLJFF = c1434790nKc2.LJFF()) == null) {
                strLJFF = "";
            }
            Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(effectId, strLJFF);
            if (fLLLZLL != null) {
                fFloatValue = fLLLZLL.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue != fLIZJ) {
                z = true;
            }
        }
        this.f = z;
        if (z) {
            zV().setClickable(true);
            zV().setAlpha(1.0f);
            zV().setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f1195e2));
        } else {
            zV().setClickable(false);
            zV().setAlpha(0.5f);
            zV().setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f1195e5));
        }
    }

    public final void CV(int i) {
        List<String> datas;
        LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) _$_findCachedViewById(R.id.cao);
        if (liveBeautySecLevelSlidingTab == null || (datas = liveBeautySecLevelSlidingTab.getDatas()) == null || datas.size() <= i) {
            return;
        }
        String eventPage = this.n;
        String str = datas.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("tab_name", str);
        C1425000n4p.LIZIZ("livesdk_beauty_subitem_tab_show", eventPage, map);
    }

    public final void EV(String str) {
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(this.l).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_detail");
        map.put("evnet_type", "click");
        map.put("evnet_belong", "live_take");
        interfaceC1433380nILLJII.sendLog(str, map);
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

    public final int wV(int i) {
        if (this.o.size() <= i) {
            return 0;
        }
        int iIntValue = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Integer num = this.o.get(i2);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            iIntValue += num.intValue();
        }
        if (iIntValue > 0) {
            return iIntValue + 1;
        }
        return iIntValue;
    }

    public final int xV(int i) {
        int size = this.o.size();
        int iIntValue = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Integer num = this.o.get(i2);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            iIntValue += num.intValue();
            if (i - 1 < iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHiddenChanged,hidden:");
        sb.append(z);
        ALogger.i("LiveBeautySecondLevelFragment", StringBuilderCache.release(sb));
        if (!z) {
            BV("onHiddenChanged");
            LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) _$_findCachedViewById(R.id.cao);
            if (liveBeautySecLevelSlidingTab != null) {
                CV(liveBeautySecLevelSlidingTab.getCurrentPosition());
            }
            LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = vV();
            Boolean boolLIZ = InterfaceC1432320nGd.LIZLLL.LIZ(this.l);
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            liveSmallItemBeautyTemplateAdapterVV.d = boolLIZ.booleanValue();
            liveSmallItemBeautyTemplateAdapterVV.notifyItemChanged(0);
        }
    }

    public final void BV(String str) {
        String name;
        String effectId;
        boolean z;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar2;
        int iLIZLLL;
        float f;
        float f2;
        float f3;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar3;
        C1434790nKc smallItemConfig;
        C1434790nKc smallItemConfig2;
        C1434790nKc smallItemConfig3;
        String strLJFF;
        if (AV() == null) {
            return;
        }
        int iRoundToInt = 0;
        if (!InterfaceC1432320nGd.LIZLLL.LIZ(this.l).booleanValue()) {
            AV().setVisibility(8);
            if (_$_findCachedViewById(R.id.yl0) != null) {
                _$_findCachedViewById(R.id.yl0).setAlpha(0.75f);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.l).LIZ().refresh(false, str);
            return;
        }
        if (_$_findCachedViewById(R.id.yl0) != null) {
            _$_findCachedViewById(R.id.yl0).setAlpha(1.0f);
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.l).LIZ().refresh(false, str);
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.l).LIZ();
        String str2 = C1431860nFt.LJIIIIZZ;
        if (iLiveEffectComposerManagerLIZ.LLZL(str2) > 0) {
            AV().setVisibility(8);
            return;
        }
        Sticker sticker = this.d;
        Integer numValueOf = null;
        if (sticker != null && sticker.getSmallItemConfig() != null) {
            AV().setVisibility(0);
            View viewAV = AV();
            Sticker sticker2 = this.d;
            if (sticker2 != null) {
                name = sticker2.getName();
            } else {
                name = null;
            }
            viewAV.setTag(name);
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(this.l).LIZ();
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
            Sticker sticker7 = this.d;
            if (sticker7 != null && (smallItemConfig = sticker7.getSmallItemConfig()) != null && smallItemConfig.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            int iLIZJ = 100;
            if (z) {
                View viewAV2 = AV();
                if ((viewAV2 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar3 = (BeautifyAdjustPercentBar) viewAV2) != null) {
                    beautifyAdjustPercentBar3.H1(50, -50, 0, false);
                }
            } else {
                View viewAV3 = AV();
                if ((viewAV3 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewAV3) != null) {
                    beautifyAdjustPercentBar.H1(100, 0, 0, true);
                }
            }
            View viewAV4 = AV();
            if ((viewAV4 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar2 = (BeautifyAdjustPercentBar) viewAV4) != null) {
                Sticker sticker8 = this.d;
                Intrinsics.checkNotNull(sticker8);
                float fFloatValue = fLLLZLL.floatValue();
                Intrinsics.checkNotNullParameter(sticker8, "sticker");
                C1434790nKc smallItemConfig4 = sticker8.getSmallItemConfig();
                if (fFloatValue != 0.0f) {
                    if (smallItemConfig4 != null) {
                        iLIZJ = smallItemConfig4.LIZJ();
                        iLIZLLL = smallItemConfig4.LIZLLL();
                        if (iLIZLLL < 0) {
                            if (fFloatValue > 0.0f) {
                                f3 = 5000 / iLIZJ;
                            } else {
                                f3 = (-5000) / iLIZLLL;
                            }
                            f = fFloatValue * f3;
                            f2 = 2;
                        }
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(f / f2);
                    } else {
                        iLIZLLL = 0;
                    }
                    f = fFloatValue * 10000;
                    f2 = iLIZJ - iLIZLLL;
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(f / f2);
                }
                beautifyAdjustPercentBar2.setPercent(iRoundToInt);
            }
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ3 = C1435400nLb.LIZ(this.l).LIZ();
            Sticker sticker9 = this.d;
            Intrinsics.checkNotNull(sticker9);
            iLiveEffectComposerManagerLIZ3.addCurrentSticker(str2, sticker9, "LiveBeautySecondLevelFragment_refreshView");
            return;
        }
        AV().setVisibility(8);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS67S0100000_30(this, 21));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ylz);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ylz)).LIZLLL();
        View viewAV = AV();
        if ((viewAV instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar2 = (BeautifyAdjustPercentBar) viewAV) != null) {
            beautifyAdjustPercentBar2.D1(C1621630sBy.LJ(R.color.__res_0x7f061ef1), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
        }
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(zV(), R.id.icon);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(zV(), R.id.v49);
        View viewAV2 = AV();
        if ((viewAV2 instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewAV2) != null) {
            beautifyAdjustPercentBar.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nO1
                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i) {
                    String strLJFF;
                    List<C1434790nKc> composerConfigList;
                    C1434790nKc c1434790nKc;
                    C1434790nKc smallItemConfig;
                    LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = this.LIZ;
                    if (liveBeautySecondLevelFragment.d == null) {
                        return;
                    }
                    int iLIZ = 0;
                    LiveBeautyLogger.LIZIZ = false;
                    List<String> list = LiveEffectContext.LJII;
                    ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZ();
                    String str = C1431860nFt.LJIIIIZZ;
                    Sticker sticker = this.LIZ.d;
                    Intrinsics.checkNotNull(sticker);
                    Sticker sticker2 = this.LIZ.d;
                    if (sticker2 == null || (smallItemConfig = sticker2.getSmallItemConfig()) == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                        strLJFF = "";
                    }
                    Sticker sticker3 = this.LIZ.d;
                    Intrinsics.checkNotNull(sticker3);
                    iLiveEffectComposerManagerLIZ.LLLZIL(str, sticker, strLJFF, C1434810nKe.LIZJ(i, sticker3), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_adjust_by_user", "")));
                    LiveAccessibilityHelper.LJIILJJIL(this.LIZ.AV());
                    C1434230nJi.LIZ(this.LIZ.l);
                    Sticker sticker4 = this.LIZ.d;
                    if (sticker4 != null && (composerConfigList = sticker4.getComposerConfigList()) != null && (c1434790nKc = (C1434790nKc) CollectionsKt___CollectionsKt.firstOrNull((List) composerConfigList)) != null) {
                        iLIZ = c1434790nKc.LIZ();
                    }
                    LiveBeautySecondLevelFragment liveBeautySecondLevelFragment2 = this.LIZ;
                    if (!liveBeautySecondLevelFragment2.f) {
                        if (i == iLIZ) {
                            return;
                        }
                    } else if (i != iLIZ) {
                        return;
                    }
                    liveBeautySecondLevelFragment2.uV();
                }
            });
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.l).LIZ().LLLLLL(this.z);
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter(vV());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.yl0);
        final ArrayList<Integer> arrayList = this.p;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(arrayList) { // from class: X.05Tb
            public final ArrayList<Integer> a;
            public final Paint b;
            public final float c;
            public final float d;
            public final float e;
            public final float f;
            public final int g;

            {
                Intrinsics.checkNotNullParameter(arrayList, "conditionList");
                this.a = arrayList;
                Paint paint = new Paint(5);
                paint.setColor(872415231);
                paint.setStyle(Paint.Style.FILL);
                this.b = paint;
                this.c = UtilityKotlinExtentionsKt.LJIIIZ(15);
                this.d = UtilityKotlinExtentionsKt.LJIIIZ(36);
                this.e = UtilityKotlinExtentionsKt.LJIIIZ(0.5f);
                float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(4.5f);
                this.f = fLJIIIZ;
                this.g = (int) (fLJIIIZ * 2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDraw(c, parent, state);
                int childCount = parent.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (this.a.contains(Integer.valueOf(parent.getChildAdapterPosition(parent.getChildAt(i))))) {
                        float left = r4.getLeft() - this.f;
                        float f = this.c;
                        c.drawRect(left, f, left + this.e, f + this.d, this.b);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                if (this.a.contains(Integer.valueOf(childAdapterPosition))) {
                    outRect.set(this.g, 0, 0, 0);
                } else if (childAdapterPosition == 1) {
                    outRect.set((int) this.f, 0, 0, 0);
                } else {
                    outRect.set(0, 0, 0, 0);
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).addOnScrollListener(new ASListenerS20S0100000_30(this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(zV(), new ACListenerS41S0100000_3(this, 39));
        BV("LiveBeautySecondLevelFragment_beautyInitView");
        uV();
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIIZ().LIZIZ();
        C1435400nLb.LIZ(this.l).LIZIZ().LJIILLIIL().LIZJ("beautyclassify", this.l, new WeakReference<>(this.y), false);
        if (C1435400nLb.LIZ(this.l).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.l).LIZIZ().LJIIL().LIZIZ(this.f5774t, "beautyclassify");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0e, viewGroup, false);
    }
}
