package com.bytedance.android.live.liveinteract.voicechat.subtitle;

import X.C0XJH;
import X.C0XJI;
import X.C0XJJ;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class SubtitleTextView extends AppCompatTextView {
    public static final C0XJJ d = new SparseIntArray() { // from class: X.0XJJ
        {
            put(26, 34);
            put(24, 32);
            put(20, 28);
            put(17, 24);
            put(16, 22);
            put(14, 20);
            put(13, 18);
            put(11, 15);
            put(10, 14);
        }
    };
    public C0XJI a;
    public float b;
    public TextView.BufferType c;

    @Override // android.widget.TextView
    public int getLineHeight() {
        return (int) this.b;
    }

    private C0XJI getBuilder() {
        if (this.a == null) {
            this.a = new C0XJI();
        }
        return this.a;
    }

    public void setUXLineHeight(float f) {
        this.b = f;
        setText(getText(), this.c);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.sub9.SubtitleTextView", "com_bytedance_android_live_liveinteract_voicechat_subtitle_SubtitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SubtitleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.c = bufferType;
        if (this.b <= 1.0f) {
            super.setText(charSequence, bufferType);
            return;
        }
        C0XJI builder = getBuilder();
        float f = this.b;
        builder.clear();
        builder.clearSpans();
        C0XJH c0xjh = builder.a;
        if (c0xjh == null) {
            builder.a = new C0XJH(f);
        } else {
            c0xjh.a = (int) Math.ceil(f);
        }
        builder.append(charSequence);
        builder.setSpan(builder.a, 0, charSequence.length(), 17);
        super.setText(builder, bufferType);
    }

    public SubtitleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.b = -1.0f;
        this.c = TextView.BufferType.NORMAL;
        Context context2 = getContext();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ee3});
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            if (dimensionPixelSize < 0) {
                dimensionPixelSize = (int) (d.get((int) (getTextSize() / r2), -1) * getResources().getDisplayMetrics().density);
            }
            setUXLineHeight(dimensionPixelSize);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
