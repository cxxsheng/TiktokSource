package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use DuxToast.showDoubleBallLoadingToast() instead.", replaceWith = @ReplaceWith(expression = "DuxToast.showDoubleBallLoadingToast()", imports = {"com.bytedance.dux.toast.DuxToast"}))
/* renamed from: X.05CX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05CX extends FrameLayout implements IColorChangeListener, IScreenSizeView {
    public DoubleColorBallAnimationView a;
    public DmtTextView b;
    public LinearLayout c;
    public ImageView d;
    public ImageView e;
    public int f;
    public boolean g;
    public int h;

    public final void LIZ() {
        if (!this.g) {
            return;
        }
        LinearLayout linearLayout = this.c;
        Intrinsics.checkNotNull(linearLayout);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        LinearLayout linearLayout2 = this.c;
        Intrinsics.checkNotNull(linearLayout2);
        int screenHeight = (((ScreenUtils.getScreenHeight(getContext()) - this.h) - iArr[1]) / 2) - (linearLayout2.getMeasuredHeight() / 2);
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = screenHeight;
        LinearLayout linearLayout3 = this.c;
        Intrinsics.checkNotNull(linearLayout3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        if (this.f != i) {
            this.f = i;
        }
    }

    public final void setBottomText(String str) {
        DmtTextView dmtTextView;
        if (!TextUtils.isEmpty(str) && (dmtTextView = this.b) != null) {
            dmtTextView.setText(str);
        }
    }

    public final void setBoxViewBackground(Drawable drawable) {
        LinearLayout linearLayout = this.c;
        Intrinsics.checkNotNull(linearLayout);
        ViewCompat.setBackground(linearLayout, drawable);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.g = true;
        this.h = i;
        LIZ();
    }

    public final void setCancelBtnListener(Function0<Unit> clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        ImageView imageView = this.e;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(clickMethod, this, 205));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtTextFixedLoadingLayout", "com_bytedance_ies_dmt_ui_widget_DmtTextFixedLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView == null) {
            return;
        }
        if (i == 0) {
            Intrinsics.checkNotNull(doubleColorBallAnimationView);
            doubleColorBallAnimationView.LIZIZ();
            return;
        }
        Intrinsics.checkNotNull(doubleColorBallAnimationView);
        if (!doubleColorBallAnimationView.LIZ()) {
            return;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.a;
        Intrinsics.checkNotNull(doubleColorBallAnimationView2);
        doubleColorBallAnimationView2.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05CX(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = C1485805kz.LIZ.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f8b, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gb7);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1s3_res_0x7f0ab4c0);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pd6);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pyn);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f2l);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
