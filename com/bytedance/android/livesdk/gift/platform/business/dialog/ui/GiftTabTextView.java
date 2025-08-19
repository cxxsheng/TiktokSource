package com.bytedance.android.livesdk.gift.platform.business.dialog.ui;

import X.C0XNL;
import X.C1644670sn8;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1649890svY;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* loaded from: classes27.dex */
public class GiftTabTextView extends RelativeLayout {
    public static final /* synthetic */ int h = 0;
    public TextView a;
    public ViewSwitcher b;
    public View c;
    public View d;
    public View e;
    public ObjectAnimator f;
    public Disposable g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZ();
    }

    public final void LIZ() {
        Disposable disposable = this.g;
        if (disposable != null) {
            if (!disposable.isDisposed()) {
                this.g.dispose();
            }
            this.g = null;
        }
    }

    public String getText() {
        TextView textView = this.a;
        if (textView != null) {
            return textView.getText().toString();
        }
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher != null && viewSwitcher.getChildCount() > 0 && (this.b.getChildAt(0) instanceof TextView)) {
            return ((TextView) this.b.getChildAt(0)).getText().toString();
        }
        return "";
    }

    public void setOrderView(int i) {
        this.d.setBackgroundResource(i);
    }

    public void setTopicLabelBackground(int i) {
        View view = this.e;
        if (view != null) {
            view.setBackgroundResource(i);
        }
    }

    public void setTopicViewRotation(float f) {
        View view = this.e;
        if (view != null) {
            view.setRotation(f);
        }
    }

    public void setIsNeedSort(Boolean bool) {
        if (bool.booleanValue()) {
            this.d.setVisibility(0);
        } else {
            this.d.setVisibility(8);
        }
    }

    public void setIsNeedTopicLabel(Boolean bool) {
        if (this.e != null) {
            if (bool.booleanValue()) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
    }

    public void setStatus(int i) {
        if (i == 0) {
            this.d.setBackgroundResource(R.drawable.__res_0x7f08683a);
        } else if (i == 1) {
            this.d.setBackgroundResource(R.drawable.__res_0x7f086829);
        } else {
            this.d.setBackgroundResource(R.drawable.__res_0x7f08683b);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.ui.GiftTabTextView", "com_bytedance_android_livesdk_gift_platform_business_dialog_ui_GiftTabTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout
    public void setGravity(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setGravity(i);
            return;
        }
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher == null || viewSwitcher.getChildCount() <= 0 || !(this.b.getChildAt(0) instanceof TextView)) {
            return;
        }
        ((TextView) this.b.getChildAt(0)).setGravity(i);
    }

    public void setText(String str) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(str);
            return;
        }
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher == null || viewSwitcher.getChildCount() <= 0 || !(this.b.getChildAt(0) instanceof TextView)) {
            return;
        }
        ((TextView) this.b.getChildAt(0)).setText(str);
    }

    public void setTextColor(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setTextColor(i);
            return;
        }
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher == null || viewSwitcher.getChildCount() <= 0 || !(this.b.getChildAt(0) instanceof TextView)) {
            return;
        }
        ((TextView) this.b.getChildAt(0)).setTextColor(i);
    }

    public void setTextSize(float f) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setTextSize(1, f);
            return;
        }
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher == null || viewSwitcher.getChildCount() <= 0 || !(this.b.getChildAt(0) instanceof TextView)) {
            return;
        }
        ((TextView) this.b.getChildAt(0)).setTextSize(1, f);
    }

    public void setTextColor(boolean z) {
        Object second;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (getText().equals("嘉年华")) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C1649890svY) C1646450sq0.LJJJJLI.getValue(null, C1646450sq0.LIZ[48])).LIZ());
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C1649890svY) C1646450sq0.LJJJJLI.getValue(null, C1646450sq0.LIZ[48])).LIZIZ());
            }
            setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return;
        }
        Pair pair = (Pair) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_TAB_TEXT_COLOR, new Pair(Integer.valueOf(R.color.__res_0x7f061f94), Integer.valueOf(R.color.__res_0x7f061f93)));
        Resources resources = getContext().getResources();
        if (z) {
            second = pair.getFirst();
        } else {
            second = pair.getSecond();
        }
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, ((Integer) second).intValue()));
    }

    public final void LIZIZ(Float f, Float f2) {
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f.cancel();
        }
        View view = this.e;
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", f.floatValue(), f2.floatValue());
        this.f = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f.start();
    }

    public GiftTabTextView(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (C1646760sqV.LIZJ()) {
            i = R.layout.__res_0x7f0d3c2f;
        } else {
            i = R.layout.__res_0x7f0d4075;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4q);
        this.b = (ViewSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zu__res_0x7f0aa86c);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4p);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ypc);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._02w_res_0x7f0ab004);
        ViewSwitcher viewSwitcher = this.b;
        if (viewSwitcher != null) {
            viewSwitcher.setAnimateFirstView(false);
        }
        View view = this.d;
        if (view != null && (view.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
            layoutParams.addRule(13, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
        }
    }
}
