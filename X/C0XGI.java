package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS407S0100000_20;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.component.weather.WeatherSideBarPrefetchExperiment;
import com.ss.android.ugc.aweme.sidebar.component.weather.WeatherSidebarHotspotExp;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XGI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGI extends FrameLayout implements InterfaceC828980WXd<C829490WZc> {
    public static final /* synthetic */ int k = 0;
    public final C849860XFl a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public View e;
    public TextView f;
    public TextView g;
    public TextView h;
    public String i;
    public View j;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return C829780Wa5.LIZ;
    }

    public final C849860XFl getSCellContext() {
        return this.a;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    private final ConstraintLayout getWeatherDefaultRoot() {
        return (ConstraintLayout) this.c.getValue();
    }

    private final ImageView getWeatherDefaultSearchArrow() {
        return (ImageView) this.d.getValue();
    }

    public final InterfaceC829820Wa9 getSideBarAbility() {
        return (InterfaceC829820Wa9) this.b.getValue();
    }

    public final void LIZ() {
        View view;
        int i;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._493_res_0x7f0aca5b);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._496_res_0x7f0aca5e);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._495_res_0x7f0aca5d);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._49x_res_0x7f0aca54);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._49v_res_0x7f0aca52);
        int i2 = R.drawable.__res_0x7f0824a8;
        if (imageView != null) {
            if (this.a.LIZIZ) {
                i = R.drawable.__res_0x7f0824a8;
            } else {
                i = R.drawable.__res_0x7f0824a9;
            }
            imageView.setImageResource(i);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3998);
        if (((Boolean) WeatherSidebarHotspotExp.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._494_res_0x7f0aca5c);
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aCListenerS40S0100000_2);
            }
        }
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, aCListenerS40S0100000_2);
        }
        if (((Boolean) WeatherSideBarPrefetchExperiment.LIZ.getValue()).booleanValue() && (view = this.e) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0XGM
                public String a;

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View v, MotionEvent event) {
                    String str;
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int action = event.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 3 && (str = this.a) != null) {
                                C21579419Qn.LIZ(str, "slide");
                                this.a = null;
                                return false;
                            }
                            return false;
                        }
                        this.a = null;
                        return false;
                    }
                    String strLIZJ = C21579419Qn.LIZJ();
                    this.a = strLIZJ;
                    this.b.LIZIZ(strLIZJ);
                    return false;
                }
            });
        }
        this.i = "天气";
        ConstraintLayout weatherDefaultRoot = getWeatherDefaultRoot();
        if (weatherDefaultRoot != null) {
            weatherDefaultRoot.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(weatherDefaultRoot, new ACListenerS40S0100000_2(this, 3999));
        }
        ImageView weatherDefaultSearchArrow = getWeatherDefaultSearchArrow();
        if (weatherDefaultSearchArrow != null) {
            if (!this.a.LIZIZ) {
                i2 = R.drawable.__res_0x7f0824a9;
            }
            weatherDefaultSearchArrow.setImageResource(i2);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XGI(C849860XFl sCellContext) {
        super(sCellContext.LIZ.requireContext(), null, 0);
        Intrinsics.checkNotNullParameter(sCellContext, "sCellContext");
        this.a = sCellContext;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(630));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 779));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 780));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.wea5.wea6", "com_ss_android_ugc_aweme_sidebar_component_weather_WeatherSideBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        Aweme selectedAwemeInCurTab;
        String enterFrom;
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        String aid = null;
        if (mainPageAbility != null) {
            selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab();
        } else {
            selectedAwemeInCurTab = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
        if (sideBarAbility != null) {
            enterFrom = sideBarAbility.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (selectedAwemeInCurTab != null) {
            aid = selectedAwemeInCurTab.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", aid);
        eventMapBuilderNewBuilder.appendParam("words_source", "side_weather");
        eventMapBuilderNewBuilder.appendParam("words_content", this.i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.weather.WeatherSideBarView", "com.ss.android.ugc.aweme.sidebar.component.weather.WeatherSideBarView", "sendTrendingWordsMob", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZIZ(String str) {
        ConstraintLayout weatherDefaultRoot;
        String enterFrom;
        Aweme selectedAwemeInCurTab;
        String aid;
        View view = this.e;
        if ((view != null && view.getVisibility() == 0) || ((weatherDefaultRoot = getWeatherDefaultRoot()) != null && weatherDefaultRoot.getVisibility() == 0)) {
            InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
            String authorUid = null;
            if (sideBarAbility != null) {
                enterFrom = sideBarAbility.getEnterFrom();
            } else {
                enterFrom = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getRootView().getContext(), "//search");
            InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
            if (mainPageAbility != null) {
                selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab();
            } else {
                selectedAwemeInCurTab = null;
            }
            Lazy lazy = WeatherSideBarPrefetchExperiment.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue() && str != null) {
                smartRouteBuildRoute.withParam("is_predict", true);
                smartRouteBuildRoute.withParam("predict_id", str);
                smartRouteBuildRoute.withParam("predict_type", "press");
            }
            smartRouteBuildRoute.withParam("keyword", this.i);
            smartRouteBuildRoute.withParam("search_from", "side_weather");
            smartRouteBuildRoute.withParam("needBack2Origin", 1);
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            if (selectedAwemeInCurTab != null) {
                aid = selectedAwemeInCurTab.getAid();
            } else {
                aid = null;
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            if (selectedAwemeInCurTab != null) {
                authorUid = selectedAwemeInCurTab.getAuthorUid();
            }
            smartRouteBuildRoute.withParam("author_id", authorUid);
            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            smartRouteBuildRoute.withParam("comment_panel_is_opened", "0");
            smartRouteBuildRoute.open();
            if (str == null || !((Boolean) lazy.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS407S0100000_20(this, 28));
            }
        }
    }

    public final void LIZLLL(String str) {
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        TextView textView;
        TextView textView2;
        TextView textView3;
        View view;
        try {
            C0XGJ c0xgj = (C0XGJ) GsonProvider.CC.get().getGson().fromJson(str, new TypeToken<C0XGJ>() { // from class: X.0XGK
            }.getType());
            if (c0xgj == null || (strLIZ = c0xgj.LIZ()) == null || strLIZ.length() == 0 || (strLIZLLL = c0xgj.LIZLLL()) == null || strLIZLLL.length() == 0 || Double.isNaN(c0xgj.LIZJ()) || (strLIZIZ = c0xgj.LIZIZ()) == null || strLIZIZ.length() == 0 || (textView = this.g) == null || (textView2 = this.f) == null || (textView3 = this.h) == null) {
                return;
            }
            ConstraintLayout weatherDefaultRoot = getWeatherDefaultRoot();
            if (weatherDefaultRoot != null) {
                weatherDefaultRoot.setVisibility(8);
            }
            View view2 = this.e;
            if (view2 != null) {
                ViewExKt.LJ(0, view2);
                IMExtKt.setHeight(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            textView3.setTextSize(1, 10.0f);
            View view3 = this.e;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            if (((Boolean) WeatherSidebarHotspotExp.LIZ.getValue()).booleanValue() && (view = this.j) != null) {
                view.setVisibility(0);
            }
            this.i = c0xgj.LIZIZ();
            textView2.setText(c0xgj.LIZLLL());
            textView3.setText(c0xgj.LIZ());
            double dLIZJ = c0xgj.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) dLIZJ);
            sb.append((char) 176);
            String strRelease = StringBuilderCache.release(sb);
            SpannableString spannableString = new SpannableString(strRelease);
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(textView.getCurrentTextColor());
            shapeDrawable.getPaint().setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
            shapeDrawable.setIntrinsicHeight(iRoundToInt);
            shapeDrawable.setIntrinsicWidth(iRoundToInt);
            shapeDrawable.setBounds(0, 0, iRoundToInt, iRoundToInt);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(shapeDrawable) { // from class: X.08bG
                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    return super.getSize(paint, charSequence, i, i2, fontMetricsInt) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt2;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    float f2 = ((i4 + paint.getFontMetrics().ascent) + iRoundToInt) - iRoundToInt3;
                    canvas.save();
                    canvas.translate(f + iRoundToInt2, f2);
                    getDrawable().draw(canvas);
                    canvas.restore();
                }
            }, strRelease.length() - 1, strRelease.length(), 33);
            textView.setText(spannableString);
            ViewExKt.LJFF(iRoundToInt3, textView);
            Task.callInBackground(new ACallableS407S0100000_20(this, 29));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.wea5.wea6", "pad", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        LIZIZ(null);
    }
}
