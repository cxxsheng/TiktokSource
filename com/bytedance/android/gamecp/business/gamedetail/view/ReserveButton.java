package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C19686611tV;
import X.C826900WPd;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ReserveButton extends ConstraintLayout {
    public ReverseBtnConfig a;
    public final TextView b;
    public final TextView c;
    public final ProcessView d;
    public int e;
    public C19686611tV f;
    public C19686611tV g;
    public C19686611tV h;
    public C19686611tV i;
    public float j;

    public final ReverseBtnConfig getConfig() {
        return this.a;
    }

    public final void hideLoading() {
        if (this.a != null) {
            ProcessView processView = this.d;
            if (processView != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(processView);
            }
            ProcessView processView2 = this.d;
            if (processView2 != null) {
                processView2.LIZIZ();
            }
            TextView textView = this.b;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIIJ(textView);
            }
            D1();
        }
    }

    public final void D1() {
        TextView textView = this.c;
        if (textView != null) {
            if (!TextUtils.isEmpty(textView.getText())) {
                TextView textView2 = this.c;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView3 = this.c;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
        }
    }

    public final void showLoading() {
        if (this.a != null) {
            ProcessView processView = this.d;
            if (processView != null) {
                UtilityKotlinExtentionsKt.LJIIJ(processView);
            }
            TextView textView = this.b;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ProcessView processView2 = this.d;
            if (processView2 != null) {
                processView2.LIZ();
            }
        }
    }

    public final void setSubTitleTextColor(int i) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public final void setTitleTextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public final void setSubTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(text);
        }
    }

    public final void setTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(text);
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.ReserveButton", "com_bytedance_android_gamecp_business_gamedetail_view_ReserveButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setConfig(ReverseBtnConfig reverseBtnConfig) {
        GradientDrawable gradientDrawable;
        TextView textView;
        TextView textView2;
        ProcessView processView;
        int iIntValue;
        TextView textView3;
        TextPaint paint;
        this.a = reverseBtnConfig;
        if (reverseBtnConfig != null) {
            TextView textView4 = this.b;
            if (textView4 != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView4.setText(reverseBtnConfig.LIZLLL(context));
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Integer subColor = reverseBtnConfig.getSubColor(context2);
            if (subColor != null) {
                int iIntValue2 = subColor.intValue();
                TextView textView5 = this.c;
                if (textView5 != null) {
                    textView5.setTextColor(iIntValue2);
                }
            }
            TextView textView6 = this.b;
            if (textView6 != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView6.setTextColor(reverseBtnConfig.LIZ(context3));
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            Integer numLJ = reverseBtnConfig.LJ(context4);
            if (numLJ != null) {
                int iIntValue3 = numLJ.intValue();
                TextView textView7 = this.b;
                if (textView7 != null) {
                    textView7.setTextSize(1, iIntValue3);
                }
            }
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            Integer numLIZJ = reverseBtnConfig.LIZJ(context5);
            if (numLIZJ != null && 500 <= (iIntValue = numLIZJ.intValue()) && iIntValue < 701 && (textView3 = this.b) != null && (paint = textView3.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
        }
        ReverseBtnConfig reverseBtnConfig2 = this.a;
        if (reverseBtnConfig2 != null) {
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            setBackground(reverseBtnConfig2.getBackground(context6));
        }
        ReverseBtnConfig reverseBtnConfig3 = this.a;
        if (reverseBtnConfig3 != null && (processView = this.d) != null) {
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            processView.setColor(reverseBtnConfig3.LIZ(context7));
        }
        ReverseBtnConfig reverseBtnConfig4 = this.a;
        Drawable drawableMutate = null;
        if (reverseBtnConfig4 != null && (textView2 = this.b) != null) {
            Context context8 = getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            textView2.setCompoundDrawablesWithIntrinsicBounds(reverseBtnConfig4.LJFF(context8), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        ReverseBtnConfig reverseBtnConfig5 = this.a;
        if (reverseBtnConfig5 != null && (textView = this.b) != null) {
            Context context9 = getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            textView.setTypeface(Typeface.defaultFromStyle(reverseBtnConfig5.LIZIZ(context9)));
        }
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        ReverseBtnConfig reverseBtnConfig6 = this.a;
        if (reverseBtnConfig6 != null) {
            Context context10 = getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            Pair<Integer, Integer> backgroundAnimColor = reverseBtnConfig6.getBackgroundAnimColor(context10);
            if (backgroundAnimColor != null) {
                this.f = new C19686611tV(backgroundAnimColor.getFirst().intValue(), backgroundAnimColor.getSecond().intValue());
            }
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            this.e = C826900WPd.LIZIZ(reverseBtnConfig6.getStrokeWidth(context11));
            Context context12 = getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            Pair<Integer, Integer> strokeAnimColor = reverseBtnConfig6.getStrokeAnimColor(context12);
            if (strokeAnimColor != null) {
                this.g = new C19686611tV(strokeAnimColor.getFirst().intValue(), strokeAnimColor.getSecond().intValue());
            }
            Context context13 = getContext();
            Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
            Pair<Integer, Integer> mainTextAnimColor = reverseBtnConfig6.getMainTextAnimColor(context13);
            if (mainTextAnimColor != null) {
                this.h = new C19686611tV(mainTextAnimColor.getFirst().intValue(), mainTextAnimColor.getSecond().intValue());
            }
            Context context14 = getContext();
            Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
            Pair<Integer, Integer> subTextAnimColor = reverseBtnConfig6.getSubTextAnimColor(context14);
            if (subTextAnimColor != null) {
                this.i = new C19686611tV(subTextAnimColor.getFirst().intValue(), subTextAnimColor.getSecond().intValue());
            }
        }
        float f = this.j;
        if (f != -1.0f) {
            this.j = f;
            Drawable background = getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                C19686611tV c19686611tV = this.f;
                if (c19686611tV != null) {
                    gradientDrawable.setColor(c19686611tV.LIZ(f));
                }
                C19686611tV c19686611tV2 = this.g;
                if (c19686611tV2 != null) {
                    gradientDrawable.setStroke(this.e, c19686611tV2.LIZ(f));
                }
            }
            C19686611tV c19686611tV3 = this.h;
            if (c19686611tV3 != null) {
                int iLIZ = c19686611tV3.LIZ(f);
                TextView textView8 = this.b;
                if (textView8 != null) {
                    textView8.setTextColor(iLIZ);
                }
            }
            C19686611tV c19686611tV4 = this.i;
            if (c19686611tV4 != null) {
                int iLIZ2 = c19686611tV4.LIZ(f);
                TextView textView9 = this.c;
                if (textView9 != null) {
                    textView9.setTextColor(iLIZ2);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReserveButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReserveButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d140f, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040889, R.attr.__res_0x7f040dd9});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.b = textView;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kx);
        ProcessView processView = (ProcessView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.urp);
        this.d = processView;
        if (textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimension(1, UtilityKotlinExtentionsKt.LIZIZ(15)));
        }
        if (processView != null) {
            processView.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(0, UtilityKotlinExtentionsKt.LIZIZ(4)));
        }
        this.j = -1.0f;
    }
}
