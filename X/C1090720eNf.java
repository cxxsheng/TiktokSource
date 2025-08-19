package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090720eNf extends ConstraintLayout {
    public static final /* synthetic */ int j = 0;
    public final LongPressPanelParams.Companion.StyleMode a;
    public Function0<Boolean> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;

    public final LongPressPanelParams.Companion.StyleMode getStyleMode() {
        return this.a;
    }

    private final ImageView getCheckIcon() {
        return (ImageView) this.h.getValue();
    }

    private final C0L2Z getIconCheckTransform() {
        return (C0L2Z) this.g.getValue();
    }

    private final ImageView getIconView() {
        return (ImageView) this.c.getValue();
    }

    private final View getRightDivider() {
        return (View) this.f.getValue();
    }

    private final TextView getTextIconView() {
        return (TextView) this.d.getValue();
    }

    private final TextView getTitleView() {
        return (TextView) this.e.getValue();
    }

    public final void setOnClickInterceptor(Function0<Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.b = interceptor;
    }

    public final void L1(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(title);
        }
    }

    public final void D1(boolean z) {
        if (z == this.i) {
            return;
        }
        this.i = z;
        if (z) {
            ImageView checkIcon = getCheckIcon();
            if (checkIcon != null) {
                ViewExtensionsKt.LJIIIIZZ(checkIcon);
                return;
            }
            return;
        }
        ImageView checkIcon2 = getCheckIcon();
        if (checkIcon2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(checkIcon2);
    }

    public final void E1(int i) {
        ImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setImageResource(i);
        }
        TextView textIconView = getTextIconView();
        if (textIconView != null) {
            textIconView.setVisibility(8);
        }
        D1(false);
    }

    public final void I1(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setVisibility(8);
        }
        TextView textIconView = getTextIconView();
        if (textIconView != null) {
            textIconView.setText(text);
        }
        D1(false);
    }

    public final void setDividerVisibility(int i) {
        View rightDivider = getRightDivider();
        if (rightDivider != null && rightDivider.getVisibility() != i) {
            rightDivider.setVisibility(i);
        }
    }

    public final void H1(int i) {
        ImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setImageResource(i);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.intoImageView(getIconView());
        lightenImageRequestBuilderLoad.transform(getIconCheckTransform());
        lightenImageRequestBuilderLoad.display();
        D1(true);
        TextView textIconView = getTextIconView();
        if (textIconView != null) {
            textIconView.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelNavMiniItemView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelNavMiniItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, onClickListener, 533);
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

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup viewGroup;
        super.onMeasure(i, i2);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            int childCount = viewGroup.getChildCount();
            if (childCount > 1 && !Intrinsics.areEqual(this, ViewGroupKt.get(viewGroup, childCount - 1))) {
                setDividerVisibility(0);
            } else {
                setDividerVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1090720eNf(Context context, LongPressPanelParams.Companion.StyleMode styleMode) {
        String str;
        int i;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        this.a = styleMode;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 512));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 515));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(152));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d093f, this);
        TextView titleView = getTitleView();
        if (titleView != null) {
            if (styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                str = "PingFangSC-Medium";
                i = LivePhotoEditExperiments.DEFAULT;
            } else {
                str = "PingFangSC-Regular";
                i = 400;
            }
            Typeface typefaceCreate = Typeface.create(str, 0);
            titleView.setTypeface(Build.VERSION.SDK_INT >= 28 ? Typeface.create(typefaceCreate, i, false) : typefaceCreate);
        }
        if (styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            int iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d4, context);
            TextView titleView2 = getTitleView();
            if (titleView2 != null) {
                titleView2.setTextColor(iLJIIIIZZ);
            }
            ImageView iconView = getIconView();
            if (iconView != null) {
                iconView.setColorFilter(iLJIIIIZZ);
            }
            TextView textIconView = getTextIconView();
            if (textIconView != null) {
                textIconView.setTextColor(iLJIIIIZZ);
            }
            View rightDivider = getRightDivider();
            if (rightDivider != null) {
                rightDivider.setBackground(new ColorDrawable(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d2, context)));
                return;
            }
            return;
        }
        int iLJIIIIZZ2 = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d8, context);
        TextView titleView3 = getTitleView();
        if (titleView3 != null) {
            titleView3.setTextColor(iLJIIIIZZ2);
        }
        ImageView iconView2 = getIconView();
        if (iconView2 != null) {
            iconView2.setColorFilter(iLJIIIIZZ2);
        }
        TextView textIconView2 = getTextIconView();
        if (textIconView2 != null) {
            textIconView2.setTextColor(iLJIIIIZZ2);
        }
        View rightDivider2 = getRightDivider();
        if (rightDivider2 == null) {
            return;
        }
        rightDivider2.setBackground(new ColorDrawable(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d6, context)));
    }
}
