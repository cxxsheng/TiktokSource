package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressDisplay;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0CfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323410CfI extends LinearLayout {
    public final LongContentLabelComponentView a;
    public final TextElementView b;
    public final TextElementView c;
    public final C337460D4r d;
    public AnchorV4CarAddressDisplay e;
    public boolean f;
    public boolean g;
    public AnchorV4VM h;
    public boolean i;
    public final Lazy j;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
    }

    public final LinearLayout getCurrentRootView() {
        return (LinearLayout) this.j.getValue();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d.LJ(canvas);
        super.draw(canvas);
        this.d.LIZLLL(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.car24.AnchorV4CarAddressView", "com_bytedance_android_shopping_anchorv4_voavhs_car_AnchorV4CarAddressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C323410CfI(Context context) throws Throwable {
        super(context, null, 0);
        C337460D4r c337460D4r = new C337460D4r(this);
        this.d = c337460D4r;
        this.g = true;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 428));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0d4f, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LongContentLabelComponentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ar0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
    }

    public final void LIZ(String str, final String str2) {
        Boolean boolValueOf;
        TextElement carAddress;
        TextElement carAddress2;
        final String strSubstring = str;
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0CfJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.b.getWidth() == 0) {
                    C323410CfI c323410CfI = this.a;
                    if (c323410CfI.f) {
                        c323410CfI.LIZ(strSubstring, str2);
                    }
                }
            }
        });
        StringBuilder sb = new StringBuilder();
        TextElement textElementCopy = null;
        if (strSubstring != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "已选：", false, 2, (Object) null));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && !this.g && C337620D5h.LIZJ(strSubstring) && !StringUtilsKt.equal(strSubstring, C333640Cvn.LIZJ(R.string.__res_0x7f118239))) {
            sb.append("已选： ");
        }
        sb.append(strSubstring);
        sb.append(" ");
        sb.append(str2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        float fMeasureText = this.b.getPaint().measureText(string);
        float f = SharedUtils.SCREEN_WIDTH_WITH_PADDING_40;
        if (fMeasureText < f) {
            TextElementView textElementView = this.b;
            AnchorV4CarAddressDisplay anchorV4CarAddressDisplay = this.e;
            if (anchorV4CarAddressDisplay != null && (carAddress2 = anchorV4CarAddressDisplay.getCarAddress()) != null) {
                textElementCopy = carAddress2.copy(carAddress2.action, carAddress2.fontStyle, string, carAddress2.link, carAddress2.highlights, carAddress2.statusId, carAddress2.states, carAddress2.tag, carAddress2.textGravity, carAddress2.truncate);
            }
            textElementView.LJIJJ(textElementCopy);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("已选： ");
        sb2.append(strSubstring);
        sb2.append(" ");
        sb2.append(str2);
        while (this.b.getPaint().measureText(sb2.toString()) > f) {
            StringsKt.clear(sb2);
            sb2.append("已选： ");
            if (strSubstring != null) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            sb2.append(strSubstring);
            sb2.append("...");
            sb2.append(str2);
        }
        TextElementView textElementView2 = this.b;
        AnchorV4CarAddressDisplay anchorV4CarAddressDisplay2 = this.e;
        if (anchorV4CarAddressDisplay2 != null && (carAddress = anchorV4CarAddressDisplay2.getCarAddress()) != null) {
            textElementCopy = carAddress.copy(carAddress.action, carAddress.fontStyle, sb2.toString(), carAddress.link, carAddress.highlights, carAddress.statusId, carAddress.states, carAddress.tag, carAddress.textGravity, carAddress.truncate);
        }
        textElementView2.LJIJJ(textElementCopy);
    }

    public final void LIZIZ(AnchorV4CarAddressDisplay anchorV4CarAddressDisplay, AnchorV4VM viewModel, boolean z) {
        String text;
        String text2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String text3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (anchorV4CarAddressDisplay == null) {
            return;
        }
        if (viewModel.v1 && !z) {
            return;
        }
        this.h = viewModel;
        final CommonMeta commonMetaBl1 = viewModel.bl1();
        boolean z2 = true;
        if (commonMetaBl1 != null && Intrinsics.areEqual(commonMetaBl1.getNeedEnlarged(), Boolean.TRUE) && !this.i) {
            LinearLayout currentRootView = getCurrentRootView();
            Intrinsics.checkNotNullExpressionValue(currentRootView, "<get-currentRootView>(...)");
            ViewGroup.LayoutParams layoutParams = currentRootView.getLayoutParams();
            layoutParams.width = DimensUtilKt.getDp(Float.valueOf(C328180Cmz.LJFF(commonMetaBl1))) - DimensUtilKt.getDp(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(currentRootView, layoutParams);
            this.i = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getCurrentRootView().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0CiL
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    float screenWidth = ScreenUtils.getScreenWidth(this.a.getContext()) / com.bytedance.android.ec.core.utils.DimensUtilKt.getDpFloat(Float.valueOf(C328180Cmz.LJFF(commonMetaBl1)));
                    this.a.getCurrentRootView().setPivotX(0.0f);
                    this.a.getCurrentRootView().setPivotY(0.0f);
                    this.a.getCurrentRootView().setScaleX(screenWidth);
                    this.a.getCurrentRootView().setScaleY(screenWidth);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getCurrentRootView().getViewTreeObserver(), this);
                }
            });
        }
        this.e = anchorV4CarAddressDisplay;
        this.a.bind(anchorV4CarAddressDisplay.getCarTitle());
        TextElement carAddress = anchorV4CarAddressDisplay.getCarAddress();
        Boolean boolValueOf = null;
        if (carAddress != null) {
            text = carAddress.getText();
        } else {
            text = null;
        }
        TextElement carDistance = anchorV4CarAddressDisplay.getCarDistance();
        if (carDistance != null) {
            text2 = carDistance.getText();
        } else {
            text2 = null;
        }
        LIZ(text, text2);
        this.c.LJIJJ(anchorV4CarAddressDisplay.getCarAddressDetail());
        TextElementView textElementView = this.c;
        TextElement carAddressDetail = anchorV4CarAddressDisplay.getCarAddressDetail();
        if (carAddressDetail == null || (text3 = carAddressDetail.getText()) == null || !C337620D5h.LIZJ(text3)) {
            z2 = false;
        }
        C0DU9.LJII(textElementView, z2);
        CommonMeta commonMetaBl12 = viewModel.bl1();
        if (commonMetaBl12 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl12.getEnablePDPOptimize());
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            TextElementView textElementView2 = this.c;
            ViewGroup.LayoutParams layoutParams2 = textElementView2.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = DimensUtilKt.getDp(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textElementView2, marginLayoutParams2);
            }
            TextElementView textElementView3 = this.b;
            ViewGroup.LayoutParams layoutParams3 = textElementView3.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = DimensUtilKt.getDp(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textElementView3, marginLayoutParams);
            }
            this.d.LJFF(new Radius(12, 12, 12, 12));
        }
        this.g = false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d.LIZJ(i, i2);
    }
}
