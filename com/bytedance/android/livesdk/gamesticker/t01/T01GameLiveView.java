package com.bytedance.android.livesdk.gamesticker.t01;

import X.C0XNL;
import X.C1830400xch;
import X.C1830410xci;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class T01GameLiveView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public C1830410xci f;

    public View getView() {
        return this;
    }

    public final C1830410xci getLiveInfo() {
        return this.f;
    }

    private final TextView getLeftTagView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getLeftTextView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final View getMidDividerView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getRightTagView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getRightTextView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.t01.T01GameLiveView", "com_bytedance_android_livesdk_gamesticker_t01_T01GameLiveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLiveInfo(C1830410xci c1830410xci) {
        List<C1830400xch> listLIZJ;
        List<C1830400xch> listLIZJ2;
        List<C1830400xch> listLIZJ3;
        List<C1830400xch> listLIZJ4;
        this.f = c1830410xci;
        if (c1830410xci != null) {
            listLIZJ = c1830410xci.LIZJ();
        } else {
            listLIZJ = null;
        }
        int i = 0;
        if ((listLIZJ != null && !listLIZJ.isEmpty() && c1830410xci != null && (listLIZJ4 = c1830410xci.LIZJ()) != null && listLIZJ4.size() > 0) || 0 != 0) {
            if (c1830410xci != null && (listLIZJ3 = c1830410xci.LIZJ()) != null) {
                if (listLIZJ3.size() == 1) {
                    LIZ(getRightTextView(), listLIZJ3.get(0).LIZJ());
                    LIZ(getRightTagView(), listLIZJ3.get(0).LIZIZ());
                    LIZ(getLeftTextView(), "");
                    LIZ(getLeftTagView(), "");
                } else if (listLIZJ3.size() == 2) {
                    for (C1830400xch c1830400xch : listLIZJ3) {
                        Integer numLIZ = c1830400xch.LIZ();
                        if (numLIZ != null && numLIZ.intValue() == 1) {
                            LIZ(getRightTextView(), c1830400xch.LIZJ());
                            LIZ(getRightTagView(), c1830400xch.LIZIZ());
                        } else {
                            Integer numLIZ2 = c1830400xch.LIZ();
                            if (numLIZ2 != null && numLIZ2.intValue() == 2) {
                                LIZ(getLeftTextView(), c1830400xch.LIZJ());
                                LIZ(getLeftTagView(), c1830400xch.LIZIZ());
                            }
                        }
                    }
                }
            }
            setVisibility(0);
            View midDividerView = getMidDividerView();
            if (c1830410xci == null || (listLIZJ2 = c1830410xci.LIZJ()) == null || listLIZJ2.size() < 2) {
                i = 8;
            }
            midDividerView.setVisibility(i);
            return;
        }
        setVisibility(8);
    }

    public static void LIZ(TextView textView, String str) {
        if (str != null && str.length() != 0) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
            textView.setText("");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T01GameLiveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 36));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 35));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 37));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 39));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 38));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c1a, this);
    }
}
