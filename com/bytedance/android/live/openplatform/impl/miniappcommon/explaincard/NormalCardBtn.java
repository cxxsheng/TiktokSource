package com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard;

import X.C0XNL;
import X.C1558205wf;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class NormalCardBtn extends FrameLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.exp17.nor24", "com_bytedance_android_live_openplatform_impl_miniappcommon_explaincard_NormalCardBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setDesText(String str) {
        TextView textView = new TextView(getContext());
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = C1621630sBy.LJJIII(R.string.__res_0x7f11a688);
        }
        textView.setText(str);
        textView.setGravity(17);
        if (C1558205wf.LIZ.getValue().LIZ() == 1) {
            textView.setTextSize(14.0f);
        } else {
            textView.setTextSize(12.0f);
        }
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060919));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(textView, new LinearLayout.LayoutParams(-1, -1));
    }

    public final void setInfo(String str) {
        try {
            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                float f = 2;
                float[] fArr = {UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f)};
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), fArr));
                shapeDrawable.getPaint().setColor(iIntValue);
                shapeDrawable.setBounds(new Rect(0, 0, getHeight(), getBottom()));
                setBackground(shapeDrawable);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min26.exp17.nor24", "sebtcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        setDesText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalCardBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
