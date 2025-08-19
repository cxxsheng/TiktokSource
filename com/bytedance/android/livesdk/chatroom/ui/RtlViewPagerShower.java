package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes45.dex */
public class RtlViewPagerShower extends LinearLayout {
    public final ArrayList<ImageView> a;
    public int b;
    public Drawable c;
    public Drawable d;
    public final LinearLayout.LayoutParams e;
    public int f;

    public void setMargin(int i) {
        this.f = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.RtlViewPagerShower", "com_bytedance_android_livesdk_chatroom_ui_RtlViewPagerShower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        ArrayList<ImageView> arrayList = this.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = this.b;
            if (i2 >= 0 && i2 < this.a.size()) {
                if (this.c != null) {
                    this.a.get(this.b).setImageDrawable(this.c);
                } else {
                    this.a.get(this.b).setImageResource(R.drawable.__res_0x7f0866ea);
                }
            }
            if (i >= 0 && i < this.a.size()) {
                if (this.d != null) {
                    this.a.get(i).setImageDrawable(this.d);
                } else {
                    this.a.get(i).setImageResource(R.drawable.__res_0x7f0866e9);
                }
                this.b = i;
            }
        }
    }

    public RtlViewPagerShower(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList<>();
        this.b = -1;
        this.e = new LinearLayout.LayoutParams(-2, -2);
        this.f = -1;
    }

    public final void LIZ(int i, int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a.clear();
        for (int i3 = 0; i3 < i; i3++) {
            ImageView imageView = new ImageView(getContext());
            Drawable drawable = this.c;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f0866ea);
            }
            if (i3 < i - 1) {
                int dimension = this.f;
                if (dimension == -1) {
                    dimension = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070bdf);
                }
                this.e.setMargins(0, 0, dimension, 0);
                this.e.setMarginStart(0);
                this.e.setMarginEnd(dimension);
                addView(imageView, this.e);
            } else {
                addView(imageView);
            }
            this.a.add(imageView);
        }
        LIZIZ(i2);
    }
}
