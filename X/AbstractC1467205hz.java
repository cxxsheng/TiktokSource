package X;

import android.content.Context;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1467205hz extends DuxTextView implements InterfaceC1467805i5 {
    public abstract float getDefaultFontSize();

    public abstract String getDefaultTextColorArgb();

    @Override // X.InterfaceC1467805i5
    public void setCountDownProvider(InterfaceC1467405i1 interfaceC1467405i1) {
    }

    @Override // X.InterfaceC1467805i5
    public void setTagViewCallback(InterfaceC1467505i2 interfaceC1467505i2) {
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.v.tag12.BaseTextTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_view_tagview_BaseTextTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJIJI(TagDesc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setMaxLines(1);
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.END);
        setText(data.getText());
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
                } else {
                    if (fontWeight < 500) {
                        return;
                    }
                    setTypeface(Typeface.create(getTypeface(), 1));
                }
            }
        }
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
    public AbstractC1467205hz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
