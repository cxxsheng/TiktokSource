package com.bytedance.android.livesdk.interactivity.publicscreen.ui;

import X.C0QQC;
import X.C0XNL;
import X.C1610470rty;
import X.C1963307fo;
import X.InterfaceC1605620rm9;
import Y.ACListenerS53S0100000_16;
import Y.ATListenerS638S0100000_32;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS121S0201000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS9S0200001_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class PublicScreenConfigSliderView extends FrameLayout {
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f6659m;
    public boolean a;
    public final ViewGroup b;
    public final TextView c;
    public InterfaceC1605620rm9 d;
    public C0QQC e;
    public int f;
    public final float[] g;
    public final String[] h;
    public boolean i;
    public float j;
    public float k;

    public final boolean getDisable() {
        return this.a;
    }

    static {
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(28);
        l = UtilityKotlinExtentionsKt.LJIIJ(153);
        f6659m = iLJIIJ;
    }

    public final int LIZ() {
        int i = 0;
        float fAbs = Math.abs(this.b.getY() - this.g[0]);
        int i2 = 1;
        do {
            float fAbs2 = Math.abs(this.b.getY() - this.g[i2]);
            if (fAbs2 < fAbs) {
                i = i2;
                fAbs = fAbs2;
            }
            i2++;
        } while (i2 < 3);
        return i;
    }

    public final void setCallback(InterfaceC1605620rm9 interfaceC1605620rm9) {
        this.d = interfaceC1605620rm9;
    }

    public final void setDisableSettingCallback(C0QQC c0qqc) {
        this.e = c0qqc;
    }

    public final void setDisable(boolean z) {
        float f;
        this.a = z;
        if (z) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        setAlpha(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.PublicScreenConfigSliderView", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_PublicScreenConfigSliderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final int i, boolean z) {
        if (i >= 0 && i < 3) {
            final float f = this.g[i];
            if (z) {
                Function1<ManyAnimator, Unit> function1 = new Function1<ManyAnimator, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView$setPos$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ManyAnimator manyAnimator) {
                        ManyAnimator quickAnimate = manyAnimator;
                        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
                        Ref.IntRef intRef = new Ref.IntRef();
                        quickAnimate.setOnStart(new ALambdaS863S0100000_32(this.this$0, 343));
                        quickAnimate.setOnEnd(new ALambdaS121S0201000_32(this.this$0, i, intRef, 1));
                        quickAnimate.setOnCancel(new ALambdaS863S0100000_32(this.this$0, 344));
                        quickAnimate.play(new ALambdaS9S0200001_32(this.this$0, f, intRef, 4));
                        return Unit.INSTANCE;
                    }
                };
                ManyAnimator.Companion.getClass();
                C1963307fo.LIZIZ(function1, C1610470rty.LIZ()).LIZJ();
            } else {
                this.f = i;
                this.c.setText(this.h[i]);
                this.b.setY(f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicScreenConfigSliderView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = -1;
        this.g = new float[3];
        String[] strArr = new String[3];
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            strArr[i] = "";
            i++;
        }
        this.h = strArr;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d408a, this, true);
        setClipChildren(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3gk_res_0x7f0abf60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2o2_res_0x7f0aba6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ynt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        float[] fArr = this.g;
        fArr[2] = 0.0f;
        float f = l - f6659m;
        fArr[1] = f / 2;
        fArr[0] = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402b7, R.attr.__res_0x7f04090e, R.attr.__res_0x7f040e12});
        String string = typedArrayObtainStyledAttributes.getString(0);
        strArr[0] = string == null ? "" : string;
        String string2 = typedArrayObtainStyledAttributes.getString(1);
        strArr[1] = string2 == null ? "" : string2;
        String string3 = typedArrayObtainStyledAttributes.getString(2);
        strArr[2] = string3 != null ? string3 : "";
        textView3.setText(strArr[0]);
        textView2.setText(strArr[1]);
        textView.setText(strArr[2]);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS53S0100000_16(this, 19));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS53S0100000_16(this, 20));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS53S0100000_16(this, 21));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS638S0100000_32(this, 8));
    }
}
