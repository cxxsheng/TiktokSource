package X;

import Y.ACListenerS62S0100000_25;
import Y.ACListenerS63S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.TopSearchParam;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.CommonSearchLongBarView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0htN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225700htN extends CommonSearchLongBarView {

    /* renamed from: m, reason: collision with root package name */
    public final String f3088m;
    public final Lazy n;
    public final View o;
    public final View p;
    public final View q;
    public final ImageView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f3089t;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView, android.view.View
    public String getTag() {
        return this.f3088m;
    }

    private final C2207261BKf getNitaView() {
        return (C2207261BKf) this.n.getValue();
    }

    public final Map<String, String> getSearchParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("search_from", "topview");
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJ();
        C1553800qQZ c1553800qQZ = C1553800qQZ.LIZ;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c1553800qQZ.onAdEvent(awemeRawAdLIZIZ, "othershow", null);
    }

    public final String getTopSearchKeyword() {
        AwemeRawAd awemeRawAdLIZIZ;
        TopSearchParam searchBarParam;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && (searchBarParam = awemeRawAdLIZIZ.getSearchBarParam()) != null) {
            return searchBarParam.getText();
        }
        return null;
    }

    private final View getRoot() {
        View viewInflate;
        if (getNitaView() != null) {
            C2207261BKf nitaView = getNitaView();
            Intrinsics.checkNotNull(nitaView);
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewInflate = AbsGlobalNitaView.getReuseViewWithActvity$default(nitaView, R.layout.__res_0x7f0d116f, (Activity) context, false, 4, null);
        } else {
            viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d116f, null);
        }
        addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LIZLLL() {
        super.LIZLLL();
        TextView textView = this.f3089t;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS63S0100000_26(this, 16));
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS63S0100000_26(this, 17));
        }
        ImageView imageView = this.r;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS62S0100000_25(this, 15));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS63S0100000_26(this, 18));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 16;
            layoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getStatusBarHeight() + getTitleBarHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
    }

    public final void LJIILLIIL() {
        float fFloatValue;
        AwemeRawAd awemeRawAdLIZIZ;
        TopSearchParam searchBarParam;
        Float bgAlpha;
        View view = this.p;
        if (view != null) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && (searchBarParam = awemeRawAdLIZIZ.getSearchBarParam()) != null && (bgAlpha = searchBarParam.getBgAlpha()) != null) {
                fFloatValue = bgAlpha.floatValue();
            } else {
                fFloatValue = 0.4f;
            }
            view.setAlpha(fFloatValue);
        }
        TextView textView = this.s;
        if (textView != null) {
            String topSearchKeyword = getTopSearchKeyword();
            if (topSearchKeyword == null) {
                topSearchKeyword = C1217810hge.LIZIZ.LIZ();
            }
            textView.setText(topSearchKeyword);
        }
        View view2 = this.q;
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        TextView textView2 = this.f3089t;
        if (textView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(textView2);
        }
    }

    public final void LJIIZILJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        long jLongValue;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null) {
            return;
        }
        try {
            ISendTrackService.LIZ.getClass();
            ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
            UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
            Long l = splashInfo.creativeId;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            iSendTrackServiceLIZ.LIZ("click", clickTrackUrlList, Long.valueOf(jLongValue), splashInfo.logExtra);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.top38", "sencltraur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.CommonSearchLongBarView, com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.top38", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_topsearch_TopSearchSuperellipseBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1225700htN(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3088m = "TopSearchSuperellipseBarView";
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(344));
        View root = getRoot();
        this.o = root;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._35e_res_0x7f0ac34f);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3_r_res_0x7f0ac426);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.m51);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.m50);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3ch_res_0x7f0abebd);
        this.f3089t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x9v);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.CommonSearchLongBarView, com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LJIILIIL(C2139408Jp event) {
        float fFloatValue;
        AwemeRawAd awemeRawAdLIZIZ;
        TopSearchParam searchBarParam;
        Float bgAlpha;
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJIILIIL(event);
        if (!event.LIZIZ) {
            TextView textView = this.s;
            if (textView != null) {
                String topSearchKeyword = getTopSearchKeyword();
                if (topSearchKeyword == null) {
                    topSearchKeyword = C1217810hge.LIZIZ.LIZ();
                }
                textView.setText(topSearchKeyword);
            }
            View view = this.p;
            if (view != null) {
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && (searchBarParam = awemeRawAdLIZIZ.getSearchBarParam()) != null && (bgAlpha = searchBarParam.getBgAlpha()) != null) {
                    fFloatValue = bgAlpha.floatValue();
                } else {
                    fFloatValue = 0.4f;
                }
                view.setAlpha(fFloatValue);
            }
        }
    }
}
