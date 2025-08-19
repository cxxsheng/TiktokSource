package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelNavModuleOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0eKO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088690eKO extends ConstraintLayout {
    public static final /* synthetic */ int h = 0;
    public final LongPressPanelParams.Companion.StyleMode a;
    public Function0<Boolean> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;

    public final LongPressPanelParams.Companion.StyleMode getStyleMode() {
        return this.a;
    }

    private final ImageView getCheckIcon() {
        return (ImageView) this.f.getValue();
    }

    private final C0L2Z getIconCheckTransform() {
        return (C0L2Z) this.e.getValue();
    }

    private final SmartCircleImageView getIconView() {
        return (SmartCircleImageView) this.c.getValue();
    }

    private final TextView getTitleView() {
        return (TextView) this.d.getValue();
    }

    public final void setOnClickInterceptor(Function0<Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.b = interceptor;
    }

    public final void E1(Function1<? super SmartCircleImageView, Unit> attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        SmartCircleImageView iconView = getIconView();
        if (iconView != null) {
            attrs.invoke(iconView);
        }
    }

    public final void I1(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(title);
        }
    }

    public final void H1(int i) {
        SmartCircleImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setImageResource(R.drawable.__res_0x7f082e48);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f082e48);
        lightenImageRequestBuilderLoad.intoImageView(getIconView());
        lightenImageRequestBuilderLoad.transform(getIconCheckTransform());
        lightenImageRequestBuilderLoad.display();
        if (true != this.g) {
            this.g = true;
            ImageView checkIcon = getCheckIcon();
            if (checkIcon != null) {
                ViewExtensionsKt.LJIIIIZZ(checkIcon);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelNavItemView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelNavItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, onClickListener, 532);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS16S0200000_2 = new C0E4J(this, aCListenerS16S0200000_2);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS16S0200000_2 = new OnClickListenerDelegate(this, aCListenerS16S0200000_2);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS16S0200000_2);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public final void D1(int i, boolean z) {
        SmartCircleImageView iconView;
        if (z && (iconView = getIconView()) != null) {
            iconView.clearColorFilter();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.into(getIconView());
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1088690eKO(Context context, LongPressPanelParams.Companion.StyleMode styleMode) {
        float fApplyDimension;
        String str;
        int i;
        int i2;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        this.a = styleMode;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 509));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(151));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 508));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d093e, this);
        if (LongPressPanelNavModuleOpt.LIZ()) {
            SmartCircleImageView iconView = getIconView();
            if (iconView != null) {
                float f = 20;
                UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iconView);
            }
            fApplyDimension = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        float f2 = fApplyDimension / 2.0f;
        SmartCircleImageView iconView2 = getIconView();
        if (iconView2 != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(f2);
            iconView2.setCircleOptions(builderNewBuilder.build());
        }
        LongPressPanelParams.Companion.StyleMode.DarkMode darkMode = styleMode.LIZIZ;
        LongPressPanelParams.Companion.StyleMode.DarkMode darkMode2 = LongPressPanelParams.Companion.StyleMode.DarkMode.DARK;
        if (darkMode == darkMode2) {
            str = "PingFangSC-Medium";
            i = LivePhotoEditExperiments.DEFAULT;
            i2 = R.color.__res_0x7f0608d1;
        } else {
            str = "PingFangSC-Regular";
            i = 400;
            i2 = R.color.__res_0x7f0608d5;
        }
        TextView titleView = getTitleView();
        if (titleView != null) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            titleView.setTypeface(Build.VERSION.SDK_INT >= 28 ? Typeface.create(typefaceCreate, i, false) : typefaceCreate);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(C1090930eO0.LJIIIIZZ(i2, context2)), null, null, Float.valueOf(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
        if (styleMode.LIZIZ == darkMode2) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d4, context3);
            TextView titleView2 = getTitleView();
            if (titleView2 != null) {
                titleView2.setTextColor(iLJIIIIZZ);
            }
            SmartCircleImageView iconView3 = getIconView();
            if (iconView3 != null) {
                iconView3.setColorFilter(iLJIIIIZZ);
                return;
            }
            return;
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iLJIIIIZZ2 = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d8, context4);
        TextView titleView3 = getTitleView();
        if (titleView3 != null) {
            titleView3.setTextColor(iLJIIIIZZ2);
        }
        SmartCircleImageView iconView4 = getIconView();
        if (iconView4 == null) {
            return;
        }
        iconView4.setColorFilter(iLJIIIIZZ2);
    }
}
