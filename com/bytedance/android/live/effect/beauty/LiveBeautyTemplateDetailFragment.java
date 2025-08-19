package com.bytedance.android.live.effect.beauty;

import X.C04YA;
import X.C07IB;
import X.C1425180n57;
import X.C1435400nLb;
import X.C1435570nLs;
import X.C1435590nLu;
import X.C1435600nLv;
import X.C1435610nLw;
import X.C1435620nLx;
import X.C1435630nLy;
import X.C1436560nNT;
import X.InterfaceC1432320nGd;
import X.InterfaceC1434210nJg;
import X.InterfaceC1434220nJh;
import X.InterfaceC1435540nLp;
import X.InterfaceC1435550nLq;
import X.InterfaceC2163808Sz;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS55S0201000_30;
import Y.ACListenerS67S0100000_30;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.lang.ref.WeakReference;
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

/* loaded from: classes25.dex */
public final class LiveBeautyTemplateDetailFragment extends C04YA {
    public static final /* synthetic */ int r = 0;
    public C1435620nLx d;
    public View e;
    public AdjustPercentBar f;
    public final TransmitHandler j;
    public final Lazy k;
    public final C1435590nLu l;

    /* renamed from: m, reason: collision with root package name */
    public long f5765m;
    public final C1435570nLs n;
    public final C1435600nLv o;
    public final C1435610nLw p;
    public final C1425180n57 q;
    public Map<Integer, View> c = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type g = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public String h = "";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/LiveBeautyTemplateDetailFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBeautyTemplateDetailFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    public final C1435630nLy uV() {
        return (C1435630nLy) this.k.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.g).LIZIZ().LJIIL().LIZLLL(this.l, "");
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0nLw] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0n57] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nLu] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0nLs] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nLv] */
    public LiveBeautyTemplateDetailFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveBeautyTemplateDetailFragment_<init>_mHandler");
        this.j = transmitHandler;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 481));
        this.l = new InterfaceC1435550nLq() { // from class: X.0nLu
            @Override // X.InterfaceC1435550nLq
            public final void onChange() {
            }

            @Override // X.InterfaceC1435550nLq
            public final void LIZ() {
                C1435630nLy c1435630nLyUV = this.LIZ.uV();
                if (c1435630nLyUV != null) {
                    C1436560nNT<Integer> c1436560nNT = InterfaceC1432320nGd.LJFF;
                    Integer numLIZ = c1436560nNT.LIZ(c1435630nLyUV.b);
                    Intrinsics.checkNotNull(numLIZ);
                    int iIntValue = numLIZ.intValue();
                    int i = c1435630nLyUV.e;
                    c1435630nLyUV.e = iIntValue;
                    c1436560nNT.LIZJ(c1435630nLyUV.b, Integer.valueOf(iIntValue));
                    c1435630nLyUV.notifyItemChanged(i);
                    c1435630nLyUV.notifyItemChanged(c1435630nLyUV.e);
                }
            }
        };
        this.n = new InterfaceC2163808Sz() { // from class: X.0nLs
            @Override // X.InterfaceC2163808Sz
            public final void onItemClick(int i) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment = this.LIZ;
                if (jCurrentTimeMillis - liveBeautyTemplateDetailFragment.f5765m < 1500) {
                    ToastUtil.centerToast("模板切换过快，请稍后再试");
                    return;
                }
                liveBeautyTemplateDetailFragment.f5765m = jCurrentTimeMillis;
                C1435630nLy c1435630nLyUV = liveBeautyTemplateDetailFragment.uV();
                if (c1435630nLyUV == null || ((ArrayList) c1435630nLyUV.c).size() <= i) {
                    return;
                }
                if (!InterfaceC1432320nGd.LJII.LIZ(this.LIZ.g).booleanValue()) {
                    C1435620nLx c1435620nLx = (C1435620nLx) ((ArrayList) c1435630nLyUV.c).get(i);
                    C1456850nuC c1456850nuC = new C1456850nuC(this.LIZ.getContext(), 2);
                    c1456850nuC.LIZ.LJIJI = false;
                    c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f1195eb), new ACListenerS55S0201000_30(this.LIZ, i, c1435620nLx, 1));
                    c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f1195ea), new ACListenerS257S0200000_30(this.LIZ, c1435620nLx, 13));
                    c1456850nuC.LIZ.LJI = C1621630sBy.LJJIII(R.string.__res_0x7f1195e9);
                    c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f1195e8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
                    String eventPage = this.LIZ.h;
                    String modelName = c1435620nLx.LIZIZ;
                    String modelId = c1435620nLx.LIZLLL;
                    Intrinsics.checkNotNullParameter(eventPage, "eventPage");
                    Intrinsics.checkNotNullParameter(modelName, "modelName");
                    Intrinsics.checkNotNullParameter(modelId, "modelId");
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    map.put("model_name", modelName);
                    map.put("model_id", modelId);
                    C1425000n4p.LIZIZ("livesdk_beauty_model_popup_window_show", eventPage, map);
                    return;
                }
                this.LIZ.wV(i);
            }
        };
        this.o = new InterfaceC1434210nJg() { // from class: X.0nLv
            @Override // X.InterfaceC1434210nJg
            public final void onError() {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // X.InterfaceC1434210nJg
            public final void onSuccess(final List<? extends EffectCategoryModel> stickerCategoryList) {
                Intrinsics.checkNotNullParameter(stickerCategoryList, "stickerCategoryList");
                final LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment = this.LIZ;
                liveBeautyTemplateDetailFragment.j.post(new Runnable() { // from class: X.0nLt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String uri;
                        LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment2 = liveBeautyTemplateDetailFragment;
                        List<EffectCategoryModel> stickerCategoryList2 = stickerCategoryList;
                        liveBeautyTemplateDetailFragment2.getClass();
                        Intrinsics.checkNotNullParameter(stickerCategoryList2, "stickerCategoryList");
                        if (!stickerCategoryList2.isEmpty() && !liveBeautyTemplateDetailFragment2.isDestroyed()) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickerCategoryList2, 10));
                            for (EffectCategoryModel effectCategoryModel : stickerCategoryList2) {
                                String key = effectCategoryModel.getKey();
                                String name = effectCategoryModel.getName();
                                C1484910odS c1484910odS = new C1484910odS();
                                UrlModel icon_selected = effectCategoryModel.getIcon_selected();
                                List<String> url_list = null;
                                if (icon_selected != null) {
                                    uri = icon_selected.getUri();
                                } else {
                                    uri = null;
                                }
                                c1484910odS.LIZJ(uri);
                                UrlModel icon_selected2 = effectCategoryModel.getIcon_selected();
                                if (icon_selected2 != null) {
                                    url_list = icon_selected2.getUrl_list();
                                }
                                c1484910odS.LIZLLL(url_list);
                                arrayList.add(new C1435620nLx(key, name, c1484910odS, effectCategoryModel.getId()));
                            }
                            C1435630nLy c1435630nLyUV = liveBeautyTemplateDetailFragment2.uV();
                            if (c1435630nLyUV != null) {
                                ((ArrayList) c1435630nLyUV.c).clear();
                                ((ArrayList) c1435630nLyUV.c).addAll(arrayList);
                                c1435630nLyUV.notifyDataSetChanged();
                            }
                            if (liveBeautyTemplateDetailFragment2.d == null) {
                                liveBeautyTemplateDetailFragment2.d = (C1435620nLx) arrayList.get(0);
                            }
                            List<String> list = LiveEffectContext.LJII;
                            C1435400nLb.LIZ(liveBeautyTemplateDetailFragment2.g).LIZIZ().LJIILLIIL().LIZ(liveBeautyTemplateDetailFragment2.g, "style", stickerCategoryList2, liveBeautyTemplateDetailFragment2.p);
                        }
                    }
                });
            }
        };
        this.p = new InterfaceC1434220nJh() { // from class: X.0nLw
            @Override // X.InterfaceC1434220nJh
            public final void onError() {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // X.InterfaceC1434220nJh
            public final void LIZ(final List<Sticker> stickerList, List<Integer> list) {
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                final LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment = this.LIZ;
                liveBeautyTemplateDetailFragment.j.post(new Runnable() { // from class: X.0nM0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (liveBeautyTemplateDetailFragment._$_findCachedViewById(R.id.ylz) != null) {
                            liveBeautyTemplateDetailFragment._$_findCachedViewById(R.id.ylz).setVisibility(8);
                        }
                        if (liveBeautyTemplateDetailFragment._$_findCachedViewById(R.id.yl0) != null) {
                            liveBeautyTemplateDetailFragment._$_findCachedViewById(R.id.yl0).setVisibility(0);
                        }
                        liveBeautyTemplateDetailFragment.vV(stickerList);
                    }
                });
            }
        };
        this.q = new InterfaceC1435540nLp() { // from class: X.0n57
            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker) {
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownloadStart,id:");
                String name = null;
                if (sticker != null) {
                    lValueOf = Long.valueOf(sticker.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(",name:");
                if (sticker != null) {
                    name = sticker.getName();
                }
                sb.append(name);
                ALogger.i("LiveBeautyTemlateDetaillFragment", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker, String str) {
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownloadFail,id:");
                String name = null;
                if (sticker != null) {
                    lValueOf = Long.valueOf(sticker.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(",name:");
                if (sticker != null) {
                    name = sticker.getName();
                }
                sb.append(name);
                ALogger.i("LiveBeautyTemlateDetaillFragment", StringBuilderCache.release(sb));
                if (sticker != null) {
                    sticker.setDownloaded(true);
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker, ExceptionResult exceptionResult) {
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownloadFail,id:");
                String name = null;
                if (sticker != null) {
                    lValueOf = Long.valueOf(sticker.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(",name:");
                if (sticker != null) {
                    name = sticker.getName();
                }
                sb.append(name);
                ALogger.i("LiveBeautyTemlateDetaillFragment", StringBuilderCache.release(sb));
            }
        };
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

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        C1435630nLy c1435630nLyUV;
        super.onHiddenChanged(z);
        if (isViewValid() && !z && (c1435630nLyUV = uV()) != null) {
            C1436560nNT<Integer> c1436560nNT = InterfaceC1432320nGd.LJFF;
            Integer numLIZ = c1436560nNT.LIZ(c1435630nLyUV.b);
            Intrinsics.checkNotNull(numLIZ);
            int iIntValue = numLIZ.intValue();
            int i = c1435630nLyUV.e;
            c1435630nLyUV.e = iIntValue;
            c1436560nNT.LIZJ(c1435630nLyUV.b, Integer.valueOf(iIntValue));
            c1435630nLyUV.notifyItemChanged(i);
            c1435630nLyUV.notifyItemChanged(c1435630nLyUV.e);
        }
    }

    public final boolean vV(List<Sticker> list) {
        List<String> list2 = LiveEffectContext.LJII;
        List<Sticker> list3 = C1435400nLb.LIZ(this.g).LIZIZ().LIZIZ().LJFF;
        ArrayList<Sticker> arrayListLJIIL = C1435400nLb.LIZ(this.g).LIZIZ().LJIIJJI().LJIIL();
        if (((ArrayList) list3).isEmpty()) {
            return false;
        }
        boolean z = true;
        for (Sticker sticker : list) {
            int styleType = sticker.getStyleType();
            if (styleType != 0) {
                if (styleType == 1) {
                    Iterator<Sticker> it = arrayListLJIIL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Sticker next = it.next();
                            if (Intrinsics.areEqual(next.getResourceId(), sticker.getResourceId())) {
                                if (next == null || xV(sticker)) {
                                }
                            }
                        }
                    }
                }
            } else if (!xV(sticker)) {
                z = false;
            }
        }
        return z;
    }

    public final boolean xV(Sticker sticker) {
        if (!sticker.isDownloaded()) {
            List<String> list = LiveEffectContext.LJII;
            if (!C1435400nLb.LIZ(this.g).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("item not download,id:");
                sb.append(sticker.getId());
                sb.append(",name:");
                sb.append(sticker.getName());
                ALogger.d("LiveBeautyTemlateDetaillFragment", StringBuilderCache.release(sb));
                C1435400nLb.LIZ(this.g).LIZIZ().getLiveComposerPresenter().E4(this.q, sticker, "style");
                return false;
            }
            sticker.setDownloaded(true);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0126, code lost:
    
        if (r14.isSubItem() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0128, code lost:
    
        r6 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII;
        X.C1435400nLb.LIZ(r19.g).LIZ().removeCurrentSticker(X.C1431860nFt.LJIIIIZZ, r14, "LiveBeautySecondLevelFragment_reset");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x013b, code lost:
    
        r6 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII;
        r12 = X.C1435400nLb.LIZ(r19.g).LIZ();
        r13 = X.C1431860nFt.LJIIIIZZ;
        r6 = r14.getSmallItemConfig();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r6);
        r12.LLLLLLLZIL(r13, r14, r6.LJFF(), X.C1434810nKe.LIZJ(0, r14), com.bytedance.android.live.effect.api.ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(int r20) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment.wV(int):void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AdjustPercentBar adjustPercentBar = this.f;
        if (adjustPercentBar != null) {
            adjustPercentBar.setVisibility(8);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS67S0100000_30(this, 19));
        _$_findCachedViewById(R.id.yl0).setVisibility(8);
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ylz);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ylz)).LIZLLL();
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter(uV());
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.g).LIZIZ().LJIILLIIL().LIZJ("style", this.g, new WeakReference<>(this.o), false);
        if (C1435400nLb.LIZ(this.g).LIZIZ().LJIIL().LIZ() && Intrinsics.areEqual(this.h, "live_take_page")) {
            C1435400nLb.LIZ(this.g).LIZIZ().LJIIL().LIZIZ(this.l, "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0f, viewGroup, false);
    }
}
