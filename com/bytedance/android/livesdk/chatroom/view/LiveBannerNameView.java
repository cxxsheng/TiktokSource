package com.bytedance.android.livesdk.chatroom.view;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveBannerNameView extends LinearLayout {
    public TextView a;
    public TextView b;
    public TextView c;
    public View d;

    public void setTextColor(int i) {
        this.a.setTextColor(i);
        this.b.setTextColor(i);
        this.c.setTextColor(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.v.LiveBannerNameView", "com_bytedance_android_livesdk_chatroom_view_LiveBannerNameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            LIZ(0, 8, 8);
            this.a.setText("");
            return;
        }
        int length = str.length();
        if (length == 1) {
            LIZ(8, 0, 8);
            this.b.setText(str);
        }
        char[] charArray = str.toCharArray();
        if (length == 2) {
            LIZ(0, 4, 0);
            TextView textView = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(charArray[0]);
            textView.setText(StringBuilderCache.release(sb));
            TextView textView2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(charArray[1]);
            textView2.setText(StringBuilderCache.release(sb2));
            return;
        }
        if (length < 3) {
            return;
        }
        LIZ(0, 0, 0);
        TextView textView3 = this.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(charArray[0]);
        textView3.setText(StringBuilderCache.release(sb3));
        TextView textView4 = this.b;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(charArray[1]);
        textView4.setText(StringBuilderCache.release(sb4));
        TextView textView5 = this.c;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("");
        sb5.append(charArray[2]);
        textView5.setText(StringBuilderCache.release(sb5));
    }

    public LiveBannerNameView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3803, this, true);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.boc);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.boe);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.bod);
    }

    public final void LIZ(int i, int i2, int i3) {
        this.a.setVisibility(i);
        this.b.setVisibility(i2);
        this.c.setVisibility(i3);
    }
}
