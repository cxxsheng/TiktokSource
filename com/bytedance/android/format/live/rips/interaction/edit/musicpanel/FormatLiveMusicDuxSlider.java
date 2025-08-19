package com.bytedance.android.format.live.rips.interaction.edit.musicpanel;

import X.C0XNL;
import X.InterfaceC827440WRf;
import android.content.Context;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicDuxSlider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.slider.SeekBarFloatCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FormatLiveMusicDuxSlider extends ConstraintLayout {
    public final SeekBarFloatCompat a;
    public final TextView b;
    public final TextView c;
    public float d;
    public float e;
    public float f;
    public InterfaceC827440WRf g;
    public final boolean h;
    public Float i;
    public boolean j;
    public boolean k;

    public final float getDefaultValue() {
        return E1(this.a.getDefaultValue());
    }

    public final float getMaxValue() {
        return E1(this.a.getMaxValue());
    }

    public final float getMinValue() {
        return E1(this.a.getMinValue());
    }

    public final void setAdsorptionPercent(float f) {
        this.d = f;
    }

    public final void setOnSeekBarChangeListenerExt(InterfaceC827440WRf interfaceC827440WRf) {
        this.g = interfaceC827440WRf;
    }

    public final void setMaxValue(float f) {
        this.f = f;
        this.a.setMinValue(0.0f);
        this.a.setMaxValue(100.0f);
    }

    public final void setMinValue(float f) {
        this.e = f;
        this.a.setMinValue(0.0f);
        this.a.setMaxValue(100.0f);
    }

    public final void setDefaultValue(float f) {
        SeekBarFloatCompat seekBarFloatCompat = this.a;
        float f2 = this.e;
        seekBarFloatCompat.setDefaultProgress((((f - f2) / (this.f - f2)) * 100.0f) + 0.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        this.a.setEnabled(z);
        this.b.setEnabled(z);
        this.c.setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }

    public final void setProgress(float f) {
        SeekBarFloatCompat seekBarFloatCompat = this.a;
        float f2 = this.e;
        seekBarFloatCompat.setProgress((((f - f2) / (this.f - f2)) * 100.0f) + 0.0f);
    }

    public final float E1(float f) {
        float f2 = this.e;
        float f3 = f2 + (((f - 0.0f) / 100.0f) * (this.f - f2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(2);
        sb.append('f');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Float.parseFloat(str);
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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.edi.mus65.FormatLiveMusicDuxSlider", "com_bytedance_android_format_live_rips_interaction_edit_musicpanel_FormatLiveMusicDuxSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(float f) {
        String strValueOf;
        String str;
        float fE1 = E1(f);
        if (this.j) {
            strValueOf = String.valueOf(fE1);
        } else {
            strValueOf = String.valueOf((int) fE1);
        }
        if (this.k) {
            str = "%";
        } else {
            str = "";
        }
        TextView textView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append(str);
        textView.setText(StringBuilderCache.release(sb));
        float x = ((this.a.getX() + (this.a.getThumb().getIntrinsicWidth() / 2)) + this.a.getThumb().getBounds().left) - (this.b.getPaint().measureText(strValueOf) / 2);
        if (x > 0.0f) {
            this.b.setX(x);
        }
    }

    public final void setIsAlwaysLight(boolean z) {
        if (z) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
        } else {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        this.a.setIsAlwaysLight(z);
    }

    public final void setIsAlwaysNight(boolean z) {
        if (z) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        } else {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        this.a.setIsAlwaysNight(z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormatLiveMusicDuxSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMusicDuxSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 0.05f;
        this.f = 100.0f;
        this.h = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c27, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tav);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SeekBarFloatCompat seekBarFloatCompat = (SeekBarFloatCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = seekBarFloatCompat;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qm_res_0x7f0abaaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1kf_res_0x7f0ab364);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = textView;
        seekBarFloatCompat.setOnSeekBarChangeListenerExt(new InterfaceC827440WRf() { // from class: X.0WRe
            @Override // X.InterfaceC827440WRf
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.LIZ.getClass();
                InterfaceC827440WRf interfaceC827440WRf = this.LIZ.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.onStartTrackingTouch(seekBar);
                }
            }

            @Override // X.InterfaceC827440WRf
            public final void onStopTrackingTouch(SeekBar seekBar) {
                this.LIZ.getClass();
                InterfaceC827440WRf interfaceC827440WRf = this.LIZ.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.onStopTrackingTouch(seekBar);
                }
            }

            @Override // X.InterfaceC827440WRf
            public final void LIZ(SeekBar seekBar, float f, boolean z) {
                this.LIZ.D1(f);
                float fE1 = this.LIZ.E1(f);
                if (this.LIZ.getDefaultValue() >= this.LIZ.getMinValue() && this.LIZ.getDefaultValue() <= this.LIZ.getMaxValue()) {
                    float fAbs = Math.abs(fE1 - this.LIZ.getDefaultValue()) / (this.LIZ.getMaxValue() - this.LIZ.getMinValue());
                    FormatLiveMusicDuxSlider formatLiveMusicDuxSlider = this.LIZ;
                    if (fAbs <= formatLiveMusicDuxSlider.d) {
                        if (z) {
                            formatLiveMusicDuxSlider.setProgress(formatLiveMusicDuxSlider.getDefaultValue());
                        }
                        Float f2 = this.LIZ.i;
                        if (f2 != null) {
                            Intrinsics.checkNotNull(f2);
                            float fAbs2 = Math.abs(f2.floatValue() - fE1) / (this.LIZ.getMaxValue() - this.LIZ.getMinValue());
                            FormatLiveMusicDuxSlider formatLiveMusicDuxSlider2 = this.LIZ;
                            if (fAbs2 >= formatLiveMusicDuxSlider2.d && formatLiveMusicDuxSlider2.h) {
                                try {
                                    Object systemService = formatLiveMusicDuxSlider2.getContext().getSystemService("vibrator");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                    ((Vibrator) systemService).vibrate(10L);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.edi.mus65.FormatLiveMusicDuxSlider", "vib", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                this.LIZ.i = Float.valueOf(fE1);
                FormatLiveMusicDuxSlider formatLiveMusicDuxSlider3 = this.LIZ;
                InterfaceC827440WRf interfaceC827440WRf = formatLiveMusicDuxSlider3.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.LIZ(seekBar, formatLiveMusicDuxSlider3.E1(f), z);
                }
            }
        });
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0) {
            this.d = TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / i;
        }
    }
}
