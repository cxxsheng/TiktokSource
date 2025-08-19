package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1467305i0 extends DuxTextView implements InterfaceC1467805i5, InterfaceC1468505iC {
    public InterfaceC1467405i1 i;
    public InterfaceC1467505i2 j;
    public TagDesc k;

    public abstract float getDefaultFontSize();

    public abstract String getDefaultTextColorArgb();

    @Override // X.InterfaceC1468505iC
    public final void onFinish() {
        InterfaceC1467505i2 interfaceC1467505i2 = this.j;
        if (interfaceC1467505i2 != null) {
            interfaceC1467505i2.LIZ(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1467405i1 interfaceC1467405i1 = this.i;
        if (interfaceC1467405i1 != null) {
            interfaceC1467405i1.LIZ(this);
        }
    }

    @Override // X.InterfaceC1468505iC
    public final void LIZ() {
        TagDesc tagDesc = this.k;
        if (tagDesc != null) {
            long timestamp = (tagDesc.getTimestamp() * 1000) - System.currentTimeMillis();
            if (timestamp <= 0) {
                InterfaceC1467405i1 interfaceC1467405i1 = this.i;
                if (interfaceC1467405i1 != null) {
                    interfaceC1467405i1.LIZ(this);
                }
                InterfaceC1467505i2 interfaceC1467505i2 = this.j;
                if (interfaceC1467505i2 != null) {
                    interfaceC1467505i2.LIZ(this);
                    return;
                }
                return;
            }
            long j = timestamp / 1000;
            long j2 = 60;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 3600), Long.valueOf((j / j2) % j2), Long.valueOf(j % j2)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            setText(str);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TagDesc tagDesc = this.k;
        if (tagDesc != null) {
            long timestamp = (tagDesc.getTimestamp() * 1000) - System.currentTimeMillis();
            if (timestamp <= 0) {
                InterfaceC1467505i2 interfaceC1467505i2 = this.j;
                if (interfaceC1467505i2 != null) {
                    interfaceC1467505i2.LIZ(this);
                }
                String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{0, 0, 0}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                setText(str);
                return;
            }
            long j = timestamp / 1000;
            long j2 = 60;
            String str2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / 3600), Long.valueOf((j / j2) % j2), Long.valueOf(j % j2)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            setText(str2);
            InterfaceC1467405i1 interfaceC1467405i1 = this.i;
            if (interfaceC1467405i1 == null) {
                return;
            }
            interfaceC1467405i1.LIZIZ(tagDesc.getTimestamp() * 1000, this);
        }
    }

    @Override // X.InterfaceC1467805i5
    public void setCountDownProvider(InterfaceC1467405i1 interfaceC1467405i1) {
        this.i = interfaceC1467405i1;
    }

    @Override // X.InterfaceC1467805i5
    public void setTagViewCallback(InterfaceC1467505i2 interfaceC1467505i2) {
        this.j = interfaceC1467505i2;
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.v.tag12.BaseCountDownTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_view_tagview_BaseCountDownTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1467805i5
    public final void LJIJI(TagDesc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.k = data;
        setMaxLines(1);
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.END);
        Integer numLIZLLL = C1002920c63.LIZLLL(data.getColor(), getDefaultTextColorArgb());
        if (numLIZLLL != null) {
            setTextColor(numLIZLLL.intValue());
        }
        Integer numValueOf = Integer.valueOf(data.getFontSize());
        int iIntValue = numValueOf.intValue();
        Number numberValueOf = numValueOf;
        if (iIntValue <= 0) {
            numberValueOf = Float.valueOf(getDefaultFontSize());
        }
        setTextSize(numberValueOf.floatValue());
        String font = data.getFont();
        if (font != null) {
            setTypeface(Typeface.create(font, 0));
            int fontWeight = data.getFontWeight();
            if (fontWeight >= 1) {
                if (Build.VERSION.SDK_INT >= 28) {
                    setTypeface(Typeface.create(getTypeface(), fontWeight, false));
                } else if (fontWeight >= 500) {
                    setTypeface(Typeface.create(getTypeface(), 1));
                }
            }
        }
        Paint paint = new Paint();
        paint.setTextSize(getTextSize());
        setMinWidth(((int) paint.measureText("00:00:00")) + 1);
    }

    @Override // X.InterfaceC1467805i5
    public final void LJIIJ(ViewGroup container, TagDesc data) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(data, "data");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(data.getMarginLeft()));
        marginLayoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(data.getMarginRight()));
        container.addView(this, marginLayoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1467305i0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
