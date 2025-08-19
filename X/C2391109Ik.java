package X;

import X.C09L0;
import X.C09L5;
import X.C1689230tx0;
import X.C2392609Iz;
import X.InterfaceC2383809Fp;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterLynxCardSyncOpt;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.PageCardManager;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.card.LVPageAnnieXCard;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.card.LVPageHunterCard;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.card.LVPageTopSpaceCard$Factory;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.card.LVPageWatchHistoryCard;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomVideoInfoPanelModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control.BottomPlayerControlModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center.CenterPlayerModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control.TopPlayerControlModule;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.09Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2391109Ik {
    public final Map<Integer, C09L3> LIZ;

    public final int LIZ(C09L5 card) {
        Intrinsics.checkNotNullParameter(card, "card");
        Iterator<Map.Entry<Integer, C09L3>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().LIZ(card)) {
                return card.LIZIZ;
            }
        }
        return -1;
    }

    public C2391109Ik(final Fragment fragment, final Function1 onFocused, final Fragment rvLifecycleOwner, final TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter, HashMap extra) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map<Integer, C09L3> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(CardType.UNKNOWN.getVALUE()), new C09L3(fragment) { // from class: X.09Il
            @Override // X.C09L3
            public final boolean LIZ(C09L5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return false;
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 data, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C09L0(new View(parent.getContext()));
            }
        }), TuplesKt.to(Integer.valueOf(CardType.BANNER.getVALUE()), new C09L3(fragment) { // from class: com.ss.android.ugc.aweme.lvideo.theater.dynamic.card.LVPageBannerCard$Factory
            public final Fragment LIZ;

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LIZ = fragment;
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ == CardType.BANNER.getVALUE()) {
                    return true;
                }
                return false;
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                Fragment fragment2 = this.LIZ;
                C1689230tx0 c1689230tx0 = (C1689230tx0) new C2392609Iz(new ALambdaS279S0300000_4(fragment2, new ALambdaS835S0100000_4(fragment2, 570), (Function0) null, 12)).LIZ();
                Fragment fragment3 = this.LIZ;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2374, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new LVTBannerViewHolderV2(fragment3, c1689230tx0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 data, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!(holder instanceof LVTBannerViewHolderV2)) {
                    return;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                try {
                    GsonUtil gsonUtil = GsonUtil.LIZ;
                    JSONObject jSONObject = data.LIZJ;
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    gsonUtil.getClass();
                    InterfaceC2383809Fp interfaceC2383809Fp = (InterfaceC2383809Fp) GsonUtil.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EntTheaterBlockStruct.class);
                    if (interfaceC2383809Fp != null) {
                        ((LVTBannerViewHolderV2) holder).h2(interfaceC2383809Fp, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.car.lvp", "bi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.KING_KONG.getVALUE()), new C09L3(fragment, rvLifecycleOwner) { // from class: X.09Ih
            public static final /* synthetic */ KProperty<Object>[] LJ;
            public final Fragment LIZ;
            public final LifecycleOwner LIZIZ;
            public final C2392609Iz LIZJ;
            public final C2392609Iz LIZLLL;

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2390809Ih.class, "dataVM", "getDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C2390809Ih.class, "dataDynamicVM", "getDataDynamicVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                Reflection.property1(propertyReference1Impl2);
                LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C2390709Ig(this.LIZ, parent, this.LIZIZ);
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ == CardType.KING_KONG.getVALUE()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
                this.LIZ = fragment;
                this.LIZIZ = rvLifecycleOwner;
                this.LIZJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 13));
                this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 14));
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
            @Override // X.C09L3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C09L0 r7, X.C09L5 r8, int r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    boolean r0 = r7 instanceof X.C2390709Ig
                    if (r0 != 0) goto Lf
                    return
                Lf:
                    r5 = 0
                    com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil r2 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZ     // Catch: java.lang.Exception -> Lb7
                    org.json.JSONObject r0 = r8.LIZJ     // Catch: java.lang.Exception -> Lb7
                    if (r0 == 0) goto L26
                    java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> Lb7
                L1a:
                    java.lang.Class<com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct> r0 = com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct.class
                    r2.getClass()     // Catch: java.lang.Exception -> Lb7
                    java.lang.Object r0 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZ(r1, r0)     // Catch: java.lang.Exception -> Lb7
                    com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct r0 = (com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct) r0     // Catch: java.lang.Exception -> Lb7
                    goto L28
                L26:
                    r1 = r5
                    goto L1a
                L28:
                    if (r0 == 0) goto Lc3
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.List r0 = r0.getItemList()
                    if (r0 == 0) goto L38
                    r3.addAll(r0)
                L38:
                    X.09Iz r1 = r6.LIZJ
                    kotlin.reflect.KProperty<java.lang.Object>[] r4 = X.C2390809Ih.LJ
                    r2 = 0
                    r0 = r4[r2]
                    java.lang.Object r0 = r1.LIZIZ(r0)
                    com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM r0 = (com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM) r0
                    if (r0 == 0) goto L5c
                    com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp r0 = r0.k
                    if (r0 == 0) goto L5c
                    com.ss.android.ugc.aweme.feed.model.LogPbBean r1 = r0.getLogPB()
                    if (r1 == 0) goto L5c
                    com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil r0 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZ
                    r0.getClass()
                    java.lang.String r1 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZIZ(r1)
                    if (r1 != 0) goto L78
                L5c:
                    X.09Iz r1 = r6.LIZLLL
                    r0 = 1
                    r0 = r4[r0]
                    java.lang.Object r0 = r1.LIZIZ(r0)
                    com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM r0 = (com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM) r0
                    if (r0 == 0) goto L9f
                    com.ss.android.ugc.aweme.feed.model.LogPbBean r1 = r0.gl1()
                    if (r1 == 0) goto L9f
                    com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil r0 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZ
                    r0.getClass()
                    java.lang.String r1 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZIZ(r1)
                L78:
                    X.09Ig r7 = (X.C2390709Ig) r7
                    if (r7 == 0) goto Lb6
                    X.09Ib r0 = r7.g
                    r0.getClass()
                    r0.c = r3
                    X.09Ib r0 = r7.g
                    r0.b = r1
                    androidx.fragment.app.Fragment r0 = r7.e
                    android.content.Context r3 = r0.getContext()
                    if (r3 == 0) goto Lb1
                    androidx.recyclerview.widget.RecyclerView r0 = r7.h
                    int r1 = r0.getItemDecorationCount()
                L95:
                    if (r2 >= r1) goto La1
                    androidx.recyclerview.widget.RecyclerView r0 = r7.h
                    r0.removeItemDecorationAt(r2)
                    int r2 = r2 + 1
                    goto L95
                L9f:
                    r1 = r5
                    goto L78
                La1:
                    androidx.recyclerview.widget.RecyclerView r2 = r7.h
                    X.09Ii r1 = new X.09Ii
                    X.09Ib r0 = r7.g
                    int r0 = r0.getItemCount()
                    r1.<init>(r3, r0)
                    r2.addItemDecoration(r1)
                Lb1:
                    X.09Ib r0 = r7.g
                    r0.notifyDataSetChanged()
                Lb6:
                    return
                Lb7:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.lv.th.dy.car.lvp2"
                    java.lang.String r2 = "bi"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                Lc3:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2390809Ih.LIZIZ(X.09L0, X.09L5, int):void");
            }
        }), TuplesKt.to(Integer.valueOf(CardType.WATCHED_HISTORY.getVALUE()), new C09L3(fragment, rvLifecycleOwner) { // from class: X.09Hw
            public final Fragment LIZ;
            public final LifecycleOwner LIZIZ;

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new LVPageWatchHistoryCard(this.LIZ, parent, this.LIZIZ);
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 data) {
                JSONObject jSONObject;
                JSONArray jSONArray;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ != CardType.WATCHED_HISTORY.getVALUE() || !AccountProxyService.get().userService().isLogin() || (jSONObject = data.LIZJ) == null || (jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "item_list")) == null || jSONArray.length() <= 0) {
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
                this.LIZ = fragment;
                this.LIZIZ = rvLifecycleOwner;
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                try {
                    GsonUtil gsonUtil = GsonUtil.LIZ;
                    JSONObject jSONObject = card.LIZJ;
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    gsonUtil.getClass();
                    EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) GsonUtil.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EntTheaterBlockStruct.class);
                    if (entTheaterBlockStruct != null && (holder instanceof LVPageWatchHistoryCard)) {
                        View view = holder.itemView;
                        if (LVTheaterLargeFontAdaptationExp.LIZ() && view != null) {
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_title);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_arrow);
                            if (textView != null) {
                                C1111104Gc.LIZJ(textView, 17.0f);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C1111104Gc.LIZ(16, 24, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            }
                        }
                        LVPageWatchHistoryCard lVPageWatchHistoryCard = (LVPageWatchHistoryCard) holder;
                        String blockTitle = entTheaterBlockStruct.getBlockTitle();
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lVPageWatchHistoryCard.itemView, R.id.history_title);
                        if (StringExtKt.isNotNullOrEmpty(blockTitle)) {
                            if (textView2 != null) {
                                textView2.setText(blockTitle);
                            }
                        } else if (textView2 != null) {
                            AhaUtil.Companion.getClass();
                            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115630);
                            if (strLJFF == null) {
                                strLJFF = "";
                            }
                            textView2.setText(strLJFF);
                        }
                        lVPageWatchHistoryCard.h.LLLLIL(entTheaterBlockStruct);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.car.lvp1", "gblbea1bcard", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.TITLE.getVALUE()), new C09L3(fragment) { // from class: X.09Ht
            public final Fragment LIZ;

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LIZ = fragment;
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(final ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final Fragment fragment2 = this.LIZ;
                return new C09L0(parent, fragment2) { // from class: X.09Hu
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2362, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                };
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ == CardType.TITLE.getVALUE()) {
                    return true;
                }
                return false;
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                TextView textView;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                String str = card.LJIILL;
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.vmz);
                if (textView2 != null && StringExtKt.isNotNullOrEmpty(str)) {
                    textView2.setText(str);
                }
                View view = holder.itemView;
                if (LVTheaterLargeFontAdaptationExp.LIZ() && view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vmz)) != null) {
                    C1111104Gc.LIZJ(textView, 17.0f);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.LV_THEATER_RECOMMEND_LONG_VIDEO.getVALUE()), new C09L3(fragment, onFocused, theaterDynamicPageListLoadPresenter) { // from class: X.09HM
            public static final /* synthetic */ KProperty<Object>[] LJFF;
            public final Fragment LIZ;
            public final Function1<String, Unit> LIZIZ;
            public final C09GZ LIZJ;
            public final C2392609Iz LIZLLL;
            public final C2392609Iz LJ;

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C09HM.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C09HM.class, "theaterDynamicDataVM", "getTheaterDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                Reflection.property1(propertyReference1Impl2);
                LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 card) {
                Intrinsics.checkNotNullParameter(card, "card");
                Map<Integer, Integer> map = PageCardManager.LIZ;
                return PageCardManager.LJ(card.LIZ);
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d238c, parent, false);
                Fragment fragment2 = this.LIZ;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RecommendVideoPresenterV2 recommendVideoPresenterV2 = new RecommendVideoPresenterV2(this.LIZ);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                float f = 16;
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tk4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.smu);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tkj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ct_res_0x7f0ac51a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                return new RecommendVideoVHV2(fragment2, new C1683170tnE(context, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, recommendVideoPresenterV2, marginLayoutParams, CollectionsKt__CollectionsKt.listOf((Object[]) new BaseLVRecommendModule[]{new TopPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new CenterPlayerModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new BottomPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3), new BottomVideoInfoPanelModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)}), CollectionsKt__CollectionsJVMKt.listOf(new C2383309Fk()), DPlayerScene.LVT_RECOMMEND, 2), this.LIZIZ, this.LIZJ);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(onFocused, "onFocused");
                this.LIZ = fragment;
                this.LIZIZ = onFocused;
                this.LIZJ = theaterDynamicPageListLoadPresenter;
                this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 16));
                this.LJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 17));
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                C09HY c09hy;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                InterfaceC2383809Fp interfaceC2383809Fp = card.LIZLLL;
                if (interfaceC2383809Fp != null && (interfaceC2383809Fp instanceof C2383509Fm) && (holder instanceof RecommendVideoVHV2)) {
                    C2392609Iz c2392609Iz = this.LIZLLL;
                    KProperty<Object>[] kPropertyArr = LJFF;
                    int iZk1 = 0;
                    C09HY c09hy2 = (C09HY) c2392609Iz.LIZIZ(kPropertyArr[0]);
                    if (c09hy2 == null || c09hy2.Zk1() <= 0 ? (c09hy = (C09HY) this.LJ.LIZIZ(kPropertyArr[1])) != null : (c09hy = (C09HY) this.LIZLLL.LIZIZ(kPropertyArr[0])) != null) {
                        iZk1 = c09hy.Zk1();
                    }
                    C2383509Fm c2383509Fm = (C2383509Fm) interfaceC2383809Fp;
                    c2383509Fm.g = i - iZk1;
                    RecommendVideoVHV2 recommendVideoVHV2 = (RecommendVideoVHV2) holder;
                    LogPbBean logPbBean = c2383509Fm.d;
                    if (logPbBean != null) {
                        GsonUtil.LIZ.getClass();
                        strLIZIZ = GsonUtil.LIZIZ(logPbBean);
                    } else {
                        strLIZIZ = null;
                    }
                    recommendVideoVHV2.h2(c2383509Fm, strLIZIZ);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.LV_THEATER_RECOMMEND_SERIES.getVALUE()), new C09L3(fragment, onFocused, theaterDynamicPageListLoadPresenter) { // from class: X.09HM
            public static final /* synthetic */ KProperty<Object>[] LJFF;
            public final Fragment LIZ;
            public final Function1<String, Unit> LIZIZ;
            public final C09GZ LIZJ;
            public final C2392609Iz LIZLLL;
            public final C2392609Iz LJ;

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C09HM.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C09HM.class, "theaterDynamicDataVM", "getTheaterDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                Reflection.property1(propertyReference1Impl2);
                LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 card) {
                Intrinsics.checkNotNullParameter(card, "card");
                Map<Integer, Integer> map = PageCardManager.LIZ;
                return PageCardManager.LJ(card.LIZ);
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d238c, parent, false);
                Fragment fragment2 = this.LIZ;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RecommendVideoPresenterV2 recommendVideoPresenterV2 = new RecommendVideoPresenterV2(this.LIZ);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                float f = 16;
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tk4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.smu);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tkj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ct_res_0x7f0ac51a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                return new RecommendVideoVHV2(fragment2, new C1683170tnE(context, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, recommendVideoPresenterV2, marginLayoutParams, CollectionsKt__CollectionsKt.listOf((Object[]) new BaseLVRecommendModule[]{new TopPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new CenterPlayerModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new BottomPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3), new BottomVideoInfoPanelModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)}), CollectionsKt__CollectionsJVMKt.listOf(new C2383309Fk()), DPlayerScene.LVT_RECOMMEND, 2), this.LIZIZ, this.LIZJ);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(onFocused, "onFocused");
                this.LIZ = fragment;
                this.LIZIZ = onFocused;
                this.LIZJ = theaterDynamicPageListLoadPresenter;
                this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 16));
                this.LJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 17));
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                C09HY c09hy;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                InterfaceC2383809Fp interfaceC2383809Fp = card.LIZLLL;
                if (interfaceC2383809Fp != null && (interfaceC2383809Fp instanceof C2383509Fm) && (holder instanceof RecommendVideoVHV2)) {
                    C2392609Iz c2392609Iz = this.LIZLLL;
                    KProperty<Object>[] kPropertyArr = LJFF;
                    int iZk1 = 0;
                    C09HY c09hy2 = (C09HY) c2392609Iz.LIZIZ(kPropertyArr[0]);
                    if (c09hy2 == null || c09hy2.Zk1() <= 0 ? (c09hy = (C09HY) this.LJ.LIZIZ(kPropertyArr[1])) != null : (c09hy = (C09HY) this.LIZLLL.LIZIZ(kPropertyArr[0])) != null) {
                        iZk1 = c09hy.Zk1();
                    }
                    C2383509Fm c2383509Fm = (C2383509Fm) interfaceC2383809Fp;
                    c2383509Fm.g = i - iZk1;
                    RecommendVideoVHV2 recommendVideoVHV2 = (RecommendVideoVHV2) holder;
                    LogPbBean logPbBean = c2383509Fm.d;
                    if (logPbBean != null) {
                        GsonUtil.LIZ.getClass();
                        strLIZIZ = GsonUtil.LIZIZ(logPbBean);
                    } else {
                        strLIZIZ = null;
                    }
                    recommendVideoVHV2.h2(c2383509Fm, strLIZIZ);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.LV_THEATER_RECOMMEND_RESERVATION.getVALUE()), new C09L3(fragment, onFocused, theaterDynamicPageListLoadPresenter) { // from class: X.09HM
            public static final /* synthetic */ KProperty<Object>[] LJFF;
            public final Fragment LIZ;
            public final Function1<String, Unit> LIZIZ;
            public final C09GZ LIZJ;
            public final C2392609Iz LIZLLL;
            public final C2392609Iz LJ;

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C09HM.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C09HM.class, "theaterDynamicDataVM", "getTheaterDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
                Reflection.property1(propertyReference1Impl2);
                LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 card) {
                Intrinsics.checkNotNullParameter(card, "card");
                Map<Integer, Integer> map = PageCardManager.LIZ;
                return PageCardManager.LJ(card.LIZ);
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d238c, parent, false);
                Fragment fragment2 = this.LIZ;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RecommendVideoPresenterV2 recommendVideoPresenterV2 = new RecommendVideoPresenterV2(this.LIZ);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                float f = 16;
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tk4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.smu);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tkj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ct_res_0x7f0ac51a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                return new RecommendVideoVHV2(fragment2, new C1683170tnE(context, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, recommendVideoPresenterV2, marginLayoutParams, CollectionsKt__CollectionsKt.listOf((Object[]) new BaseLVRecommendModule[]{new TopPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new CenterPlayerModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), new BottomPlayerControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3), new BottomVideoInfoPanelModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)}), CollectionsKt__CollectionsJVMKt.listOf(new C2383309Fk()), DPlayerScene.LVT_RECOMMEND, 2), this.LIZIZ, this.LIZJ);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(onFocused, "onFocused");
                this.LIZ = fragment;
                this.LIZIZ = onFocused;
                this.LIZJ = theaterDynamicPageListLoadPresenter;
                this.LIZLLL = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 16));
                this.LJ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 17));
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                C09HY c09hy;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                InterfaceC2383809Fp interfaceC2383809Fp = card.LIZLLL;
                if (interfaceC2383809Fp != null && (interfaceC2383809Fp instanceof C2383509Fm) && (holder instanceof RecommendVideoVHV2)) {
                    C2392609Iz c2392609Iz = this.LIZLLL;
                    KProperty<Object>[] kPropertyArr = LJFF;
                    int iZk1 = 0;
                    C09HY c09hy2 = (C09HY) c2392609Iz.LIZIZ(kPropertyArr[0]);
                    if (c09hy2 == null || c09hy2.Zk1() <= 0 ? (c09hy = (C09HY) this.LJ.LIZIZ(kPropertyArr[1])) != null : (c09hy = (C09HY) this.LIZLLL.LIZIZ(kPropertyArr[0])) != null) {
                        iZk1 = c09hy.Zk1();
                    }
                    C2383509Fm c2383509Fm = (C2383509Fm) interfaceC2383809Fp;
                    c2383509Fm.g = i - iZk1;
                    RecommendVideoVHV2 recommendVideoVHV2 = (RecommendVideoVHV2) holder;
                    LogPbBean logPbBean = c2383509Fm.d;
                    if (logPbBean != null) {
                        GsonUtil.LIZ.getClass();
                        strLIZIZ = GsonUtil.LIZIZ(logPbBean);
                    } else {
                        strLIZIZ = null;
                    }
                    recommendVideoVHV2.h2(c2383509Fm, strLIZIZ);
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.FE_HUNTER_CARD.getVALUE()), new C09L3(fragment) { // from class: X.1FqU
            public final Fragment LIZ;
            public final HunterCachePool LIZIZ;

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new LVPageHunterCard(this.LIZIZ, this.LIZ, parent);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LIZ = fragment;
                this.LIZIZ = new HunterCachePool(0, 3, 0);
            }

            @Override // X.C09L3
            public final boolean LIZ(C09L5 card) {
                Intrinsics.checkNotNullParameter(card, "card");
                if (card.LIZ == CardType.FE_HUNTER_CARD.getVALUE()) {
                    return true;
                }
                return false;
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                String str;
                String str2;
                C09HI c09hi;
                String str3;
                C09HI c09hi2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                if (holder instanceof LVPageHunterCard) {
                    LVPageHunterCard lVPageHunterCard = (LVPageHunterCard) holder;
                    lVPageHunterCard.getClass();
                    lVPageHunterCard.i = card;
                    lVPageHunterCard.j = i;
                    String str4 = card.LJFF;
                    if (str4 != null && (str = card.LJ) != null) {
                        int i2 = (int) card.LJII;
                        if (i2 <= 0) {
                            i2 = 282;
                        }
                        Uri uri = Uri.parse(str4);
                        C552300Leb.LIZLLL(lVPageHunterCard.h, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        HunterContainerView hunterContainerView = lVPageHunterCard.h;
                        if (hunterContainerView != null) {
                            Intrinsics.checkNotNull(uri);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                String str5 = "";
                                if (!lVPageHunterCard.f.isAdded() || (c09hi2 = (C09HI) lVPageHunterCard.g.LIZIZ(LVPageHunterCard.k[0])) == null || (str2 = c09hi2.g) == null) {
                                    str2 = "";
                                }
                                jSONObject.put("enter_from", str2);
                                if (lVPageHunterCard.f.isAdded() && (c09hi = (C09HI) lVPageHunterCard.g.LIZIZ(LVPageHunterCard.k[0])) != null && (str3 = c09hi.h) != null) {
                                    str5 = str3;
                                }
                                jSONObject.put("previous_page", str5);
                                Result.m1866constructorimpl(jSONObject.put("rank", lVPageHunterCard.j));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.dy.car.lvp3", "clid", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            HunterDynamicData hunterDynamicData = new HunterDynamicData(str, jSONObject, null, null, null, null, null, null, 1016);
                            HunterCachePool hunterCachePool = lVPageHunterCard.e;
                            C1678790tgA c1678790tgA = new C1678790tgA(uri);
                            c1678790tgA.LIZ = true;
                            if (!((Boolean) TheaterLynxCardSyncOpt.LIZ.getValue()).booleanValue()) {
                                c1678790tgA = null;
                            }
                            hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, null, c1678790tgA, hunterCachePool, false, null, null, 115), lVPageHunterCard);
                        }
                    }
                }
            }
        }), TuplesKt.to(Integer.valueOf(CardType.FE_ANNIEX_CARD.getVALUE()), new LVPageAnnieXCard.Factory(fragment)), TuplesKt.to(Integer.valueOf(CardType.SPACE.getVALUE()), new LVPageTopSpaceCard$Factory(fragment)));
        if (LiveOuterService.LLLLLLIL().isLiveAvailable() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL.LJZL();
            C941340aUj c941340aUj = C941340aUj.LIZ;
            HashMap<String, String> map = new HashMap<>();
            map.put("module", "living_zone");
            map.put("group_id", "");
            map.putAll(extra);
            mapMutableMapOf.put(Integer.valueOf(CardType.TREND_LIVE.getVALUE()), c941340aUj.liveDynamicHolderFactory(fragment, map));
        }
        this.LIZ = mapMutableMapOf;
    }
}
