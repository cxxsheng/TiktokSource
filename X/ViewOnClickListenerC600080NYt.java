package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.shopping.store.home.entity.StoreUITheme;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.bytedance.android.shopping.store.home.view.ECStoreCollapsibleTextView;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0NYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC600080NYt extends ECShopBasePresenter implements View.OnClickListener {
    public Integer A;
    public Pair<Integer, Integer> B;
    public Pair<Integer, Integer> C;
    public Pair<Integer, Integer> D;
    public int[] E;
    public int[] F;
    public final int[] G;
    public ECStoreCollapsibleTextView r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f1854t;
    public ECViewFlipper u;
    public View v;
    public final C0DVF w;
    public boolean x;
    public Pair<Integer, Integer> y;
    public Integer z;

    public final int Q0() {
        Integer numValueOf;
        ECTagListView eCTagListViewLIZJ;
        ECShopMarqueeTextView view;
        C0NZ1 c0nz1 = d0().m4.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC600130NYy.class));
        Integer numValueOf2 = null;
        if (!(c0nz1 instanceof InterfaceC600130NYy)) {
            c0nz1 = null;
        }
        InterfaceC600130NYy interfaceC600130NYy = (InterfaceC600130NYy) c0nz1;
        if (interfaceC600130NYy != null && (view = interfaceC600130NYy.getView()) != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            numValueOf = Integer.valueOf(ArraysKt___ArraysKt.first(new int[]{view.getMeasuredWidth(), view.getMeasuredHeight()}));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(0, numValueOf);
        C0NZ1 c0nz12 = d0().m4.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC600130NYy.class));
        if (!(c0nz12 instanceof InterfaceC600130NYy)) {
            c0nz12 = null;
        }
        InterfaceC600130NYy interfaceC600130NYy2 = (InterfaceC600130NYy) c0nz12;
        if (interfaceC600130NYy2 != null && (eCTagListViewLIZJ = interfaceC600130NYy2.LIZJ()) != null) {
            numValueOf2 = Integer.valueOf(eCTagListViewLIZJ.getMeasuredWidth());
        }
        return Math.max(iLJFF, C337620D5h.LJFF(0, numValueOf2));
    }

    public final void S0() {
        Integer storeUITheme = d0().f.getStoreUITheme();
        int iOrdinal = StoreUITheme.DefaultDark.ordinal();
        if (storeUITheme != null && storeUITheme.intValue() == iOrdinal) {
            ECStoreCollapsibleTextView eCStoreCollapsibleTextView = this.r;
            if (eCStoreCollapsibleTextView != null) {
                eCStoreCollapsibleTextView.setStrokeColor(this.G);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(d0().Bl1(), Boolean.TRUE)) {
            ECStoreCollapsibleTextView eCStoreCollapsibleTextView2 = this.r;
            if (eCStoreCollapsibleTextView2 == null) {
                return;
            }
            eCStoreCollapsibleTextView2.setStrokeColor(this.E);
            return;
        }
        ECStoreCollapsibleTextView eCStoreCollapsibleTextView3 = this.r;
        if (eCStoreCollapsibleTextView3 == null) {
            return;
        }
        eCStoreCollapsibleTextView3.setStrokeColor(this.F);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC600080NYt.class.getName());
            M0(this, view);
        }
    }

    public final void R0(SearchSuggestWord searchSuggestWord) {
        ECStoreViewModel eCStoreViewModelD0 = d0();
        PageFinder pageFinderVia = PageFinder.via((View) this.r);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("module_name", "top_title_bar_search_hint_word");
        pairArr[1] = TuplesKt.to("shop_id", d0().f.getShopId());
        String word = searchSuggestWord.getWord();
        if (word == null) {
            word = "";
        }
        pairArr[2] = TuplesKt.to("words_content", word);
        eCStoreViewModelD0.doAnyEventActionWithBtm("a1.b6269.c5887.d2396", pageFinderVia, "show_ecom_component", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
    }

    public ViewOnClickListenerC600080NYt(Fragment fragment) {
        super(fragment);
        this.w = new C0DVF();
        this.y = new Pair<>(-1726605277, 1447971);
        this.B = new Pair<>(-50350, 16726866);
        this.C = new Pair<>(-592135, 16185081);
        this.D = new Pair<>(-15329245, -1073741825);
        this.E = new int[]{-12825727, -12825727};
        this.F = new int[]{-112278, -112278};
        this.G = new int[]{ViewCompat.MEASURED_SIZE_MASK, ViewCompat.MEASURED_SIZE_MASK};
    }

    public final void U0(float f) {
        if (f < 0.0f) {
            return;
        }
        float fR0 = 1.0f - r0(0.5f);
        if (fR0 == 1.0f) {
            ECStoreCollapsibleTextView eCStoreCollapsibleTextView = this.r;
            if (eCStoreCollapsibleTextView != null) {
                eCStoreCollapsibleTextView.setStrokeColor(this.G);
            }
        } else {
            S0();
        }
        if (f != 0.0f && f != 1.0f) {
            View view = this.v;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        ECStoreCollapsibleTextView eCStoreCollapsibleTextView2 = this.r;
        if (eCStoreCollapsibleTextView2 != null) {
            eCStoreCollapsibleTextView2.LIZIZ(fR0);
        }
        int iBlendARGB = ColorUtils.blendARGB(this.D.getFirst().intValue(), this.D.getSecond().intValue(), fR0);
        ImageView imageView = this.f1854t;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchSmallIconView");
            imageView = null;
        }
        imageView.setColorFilter(iBlendARGB);
        if (fR0 == 0.0f && !this.x) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1.b6269.c5887.d51683", pageFinderVia);
            ArrayList arrayList = new ArrayList(mapCreateReportParams.size());
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
            }
            d0().doEventAction("photo_search_icon_show", MapsKt__MapsKt.toMap(arrayList), TuplesKt.to("current_page", "shop_search_page"));
            this.x = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ECStoreCollapsibleTextView eCStoreCollapsibleTextView = (ECStoreCollapsibleTextView) getQuery().find(R.id.g_u).view();
        this.r = eCStoreCollapsibleTextView;
        if (eCStoreCollapsibleTextView != null) {
            eCStoreCollapsibleTextView.setComponentCreator(new InterfaceC600120NYx() { // from class: X.0DVD
                @Override // X.InterfaceC600120NYx
                public final TextView LIZ(ECStoreCollapsibleTextView parentView) {
                    LinearLayout.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    final TextView textView = new TextView(parentView.getContext());
                    if (ECShopABSettings.getEC_SHOP_SEARCH_BAR_UI_OPTIMIZE() != 0) {
                        layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(4), 0);
                    } else {
                        layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(12), 0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    textView.setPadding(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(4));
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0D8I
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lazy lazy = TransitionAnimationHelper.LIZ;
                            TransitionAnimationHelper.LJIIIIZZ(r2.getHeight() / 2, textView, false);
                        }
                    });
                    return textView;
                }

                @Override // X.InterfaceC600120NYx
                public final View LIZIZ(ECStoreCollapsibleTextView parentView) {
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    if (ECShopABSettings.getEC_SHOP_SEARCH_HOT_WORD_SCROLL() != 0) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(0), -1);
                        layoutParams.weight = 1.0f;
                        FrameLayout frameLayout = new FrameLayout(parentView.getContext());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                        Context context = parentView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ECViewFlipper eCViewFlipper = new ECViewFlipper(context, null, 0);
                        final ViewOnClickListenerC600080NYt viewOnClickListenerC600080NYt = this.LIZ;
                        viewOnClickListenerC600080NYt.u = eCViewFlipper;
                        eCViewFlipper.setPositionChangeListener(new C0DVC() { // from class: X.0DVE
                            @Override // X.C0DVC
                            public final void LIZ() {
                                int currentPos;
                                SearchSuggestWord searchSuggestWord;
                                ECViewFlipper eCViewFlipper2 = viewOnClickListenerC600080NYt.u;
                                if (eCViewFlipper2 == null || (currentPos = eCViewFlipper2.getCurrentPos()) == -1 || (searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.getOrNull(viewOnClickListenerC600080NYt.w.a, currentPos)) == null) {
                                    return;
                                }
                                viewOnClickListenerC600080NYt.R0(searchSuggestWord);
                            }
                        });
                        eCViewFlipper.setScrollSpeed(800);
                        eCViewFlipper.setInterval(PageSessionHandleDelay.DEFAULT);
                        eCViewFlipper.setViewFlipperAdapter(viewOnClickListenerC600080NYt.w);
                        frameLayout.addView(eCViewFlipper);
                        ViewOnClickListenerC600080NYt viewOnClickListenerC600080NYt2 = this.LIZ;
                        View view = new View(parentView.getContext());
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(14), -1);
                        layoutParams2.topMargin = C357840Dtj.LIZIZ(2);
                        layoutParams2.bottomMargin = C357840Dtj.LIZIZ(2);
                        layoutParams2.gravity = 8388613;
                        view.setBackground(new C04B3(new int[]{0, -1}));
                        frameLayout.addView(view, layoutParams2);
                        viewOnClickListenerC600080NYt2.v = view;
                        return frameLayout;
                    }
                    TextView textView = new TextView(parentView.getContext());
                    textView.setTextSize(2, 13.0f);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(0), -2);
                    layoutParams3.weight = 1.0f;
                    layoutParams3.setMargins(0, 0, C357840Dtj.LIZIZ(12), 0);
                    textView.setMaxLines(1);
                    textView.setEllipsize(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
                    return textView;
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f1854t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.view.View.OnClickListener");
        ECStoreCollapsibleTextView eCStoreCollapsibleTextView2 = this.r;
        if (eCStoreCollapsibleTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCStoreCollapsibleTextView2, this);
        }
        ImageView imageView = this.f1854t;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchSmallIconView");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        if (ECAppInfoService.INSTANCE.isSaas()) {
            ImageView imageView3 = this.f1854t;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchSmallIconView");
            } else {
                imageView2 = imageView3;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f081b1a);
        }
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 73), false);
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 74), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 75), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void M0(X.ViewOnClickListenerC600080NYt r5, android.view.View r6) throws org.json.JSONException {
        /*
            r5.getClass()
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getId()
            boolean r0 = X.C362780E4b.LIZ(r0)
            if (r0 != 0) goto L69
            boolean r0 = r5.isFullScreen()
            if (r0 == 0) goto L69
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r5.d0()
            com.bytedance.android.shopping.store.home.api.ECStoreParam r0 = r0.f
            boolean r0 = r0.isPreview()
            if (r0 != 0) goto L69
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.getEC_SHOP_SEARCH_HOT_WORD_SCROLL()
            r4 = 0
            if (r0 == 0) goto L67
            r0 = 1
        L2c:
            java.lang.String r3 = ""
            if (r0 == 0) goto L58
            X.0DVF r2 = r5.w
            com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper r0 = r5.u
            if (r0 == 0) goto L48
            int r0 = r0.getCurrentPos()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L48
            int r4 = r1.intValue()
        L48:
            java.util.List<com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord> r0 = r2.a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord r0 = (com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord) r0
            if (r0 == 0) goto L58
            java.lang.String r2 = r0.getWord()
            if (r2 != 0) goto L59
        L58:
            r2 = r3
        L59:
            int r0 = r6.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 8
            com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter.G0(r5, r3, r2, r1, r0)
            goto L69
        L67:
            r0 = 0
            goto L2c
        L69:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb3
            if (r0 == 0) goto Lbf
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb3
            if (r0 == 0) goto Lbf
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb3
            r2.<init>()     // Catch: java.lang.Exception -> Lb3
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb3
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lb3
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb3
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb3
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            r2.append(r1)     // Catch: java.lang.Exception -> Lb3
            r2.append(r3)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb3
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb3
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb3
            return
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.hom.pre.ECShopTopBarSearchPresenterV2"
            java.lang.String r2 = "com_bytedance_android_shopping_store_home_presenter_ECShopTopBarSearchPresenterV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC600080NYt.M0(X.0NYt, android.view.View):void");
    }
}
