package X;

import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.settings.SearchDiggAccessibilityFixSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS468S0000000_1;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C866430Xs6 extends SearchCardBasePresenter {
    public final boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public CheckableImageView f2472m;
    public TextView n;
    public View o;
    public C872770Y5o p;

    public boolean e0() {
        return false;
    }

    public boolean d0() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
    }

    public final void c0() {
        String string;
        Context context;
        int i;
        long diggCount;
        Aweme aweme;
        AwemeStatistics statistics;
        View view = this.o;
        if (view != null && (context = view.getContext()) != null) {
            C872770Y5o c872770Y5o = this.p;
            if (c872770Y5o != null && c872770Y5o.LJIILIIL) {
                i = R.string.__res_0x7f110dc7;
            } else {
                i = R.string.__res_0x7f110dc9;
            }
            Object[] objArr = new Object[1];
            SearchCardStaggerModel searchCardStaggerModel = this.i;
            if (searchCardStaggerModel != null && (aweme = searchCardStaggerModel.f8617m) != null && (statistics = aweme.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            objArr[0] = C865630Xqo.LIZ(diggCount);
            string = context.getString(i, objArr);
        } else {
            string = null;
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setContentDescription(string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.view.View r0 = r4.getView()
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L10
            return
        L10:
            int r1 = r5.LIZ
            r0 = 13
            if (r1 != r0) goto L7d
            java.lang.Object r1 = r5.LIZIZ
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            r3 = 0
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f8617m
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.getAid()
        L25:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f8617m
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.getAid()
        L3b:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r1.getAwemeById(r0)
            if (r2 == 0) goto L7d
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.f8617m
            if (r1 == 0) goto L50
            int r0 = r2.getUserDigg()
            r1.setUserDigg(r0)
        L50:
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.f8617m
            if (r1 == 0) goto L5f
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r2.getStatistics()
            r1.setStatistics(r0)
        L5f:
            X.0Y5o r1 = r4.p
            if (r1 == 0) goto L6c
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel r0 = r4.i
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.f8617m
        L69:
            r1.LIZIZ(r3)
        L6c:
            r4.c0()
            android.view.View r2 = r4.o
            X.0Y5o r0 = r4.p
            if (r0 == 0) goto L7e
            boolean r1 = r0.LJIILIIL
            r0 = 1
            if (r1 != r0) goto L7e
        L7a:
            X.C1009430cGY.LIZ(r2, r0)
        L7d:
            return
        L7e:
            r0 = 0
            goto L7a
        L80:
            r0 = r3
            goto L3b
        L82:
            r0 = r3
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C866430Xs6.onVideoEvent(X.19e5):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public void Y(SearchCardStaggerModel model) {
        Float fValueOf;
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.f8617m != null) {
            this.f2472m = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.or3);
            this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.oa__res_0x7f0a5ff4);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.oa8);
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Aweme aweme = model.f8617m;
            InterfaceC872790Y5q interfaceC872790Y5q = model.b1;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (DoubleColumnExperienceOptimize.LIZIZ()) {
                    i = R.drawable.__res_0x7f08558a;
                } else if (SearchIterationCodeSettings.LIZ()) {
                    i = -1;
                } else {
                    i = R.drawable.__res_0x7f085589;
                }
                C872770Y5o c872770Y5o = new C872770Y5o(getView().getContext(), this.f2472m, this.n, interfaceC872790Y5q, 16, i, false);
                this.p = c872770Y5o;
                c872770Y5o.LIZIZ(aweme);
                C872770Y5o c872770Y5o2 = this.p;
                if (c872770Y5o2 != null) {
                    c872770Y5o2.LJIJ = false;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS34S0200000_21(this, aweme, 35));
            }
            if (SearchIterationCodeSettings.LIZ()) {
                C1181120gjT.LIZ("SearchCardDiggPresenter", "fixMultiColumnUiDisable");
            } else {
                TextView textView = this.n;
                if (textView != null) {
                    textView.setTextSize(0, DuxUnitExtensionKt.dp2px(12.0f));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[bind] setup textSize:");
                TextView textView2 = this.n;
                if (textView2 != null) {
                    fValueOf = Float.valueOf(textView2.getTextSize());
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                C1181120gjT.LIZ("SearchCardDiggPresenter", StringBuilderCache.release(sb));
            }
            EventBusWrapper.register(this);
            if (SearchDiggAccessibilityFixSettings.LIZ()) {
                c0();
            }
            if (!SearchIterationCodeSettings.LIZIZ("fix_digg_presenter_leak")) {
                getQContext().lifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.08jO
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        C866430Xs6 c866430Xs6 = this.a;
                        c866430Xs6.getClass();
                        EventBusWrapper.unregister(c866430Xs6);
                    }
                });
            }
            if (d0()) {
                TextView textView3 = this.n;
                if (textView3 != null) {
                    if (SearchLargeFontModelAB.LIZ()) {
                        Float fValueOf2 = Float.valueOf(textView3.getTextSize());
                        Intrinsics.checkNotNullParameter(fValueOf2, "<this>");
                        textView3.setTextSize(fValueOf2.floatValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
                    } else {
                        Lazy lazy = DualColumnCoverStyleUi.LIZ;
                        DualColumnCoverStyleUi.LIZJ(textView3, AFLambdaS356S0000000_4.get$arr$(229), AFLambdaS468S0000000_1.get$arr$(0));
                    }
                }
                CheckableImageView checkableImageView = this.f2472m;
                if (checkableImageView != null) {
                    if (SearchLargeFontModelAB.LIZ()) {
                        int i2 = C2218808fv.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                        if (i2 != 1 && i2 != 2) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = checkableImageView.getLayoutParams();
                        layoutParams.width = DuxUnitExtensionKt.dp2px(18);
                        layoutParams.height = DuxUnitExtensionKt.dp2px(18);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(checkableImageView, layoutParams);
                        return;
                    }
                    AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(228);
                    Lazy lazy2 = DualColumnCoverStyleUi.LIZ;
                    DualColumnCoverStyleUi.LIZJ(checkableImageView, aFLambdaS356S0000000_4, AFLambdaS469S0000000_4.get$arr$(9));
                    if (!e0() || SearchTools.LJI() < 1.15f) {
                        return;
                    }
                    checkableImageView.setScaleX(1.15f);
                    checkableImageView.setScaleY(1.15f);
                }
            }
        }
    }
}
