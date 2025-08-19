package com.bytedance.android.livesdk.interactivity.enteranim.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C1639130seC;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class UserEnterRankView extends LinearLayout {
    public View a;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        this.a = new View(context);
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams.gravity = 16;
        ImageView imageView = new ImageView(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(30.0f), C1621630sBy.LIZJ(14.0f));
        layoutParams.gravity = 16;
        imageView.setImageResource(R.drawable.__res_0x7f086bb4);
        if (C1639130seC.LIZ(context)) {
            addView(imageView, 0, layoutParams2);
            addView(this.a, layoutParams);
        } else {
            addView(this.a, 0, layoutParams);
            addView(imageView, layoutParams2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.UserEnterRankView", "com_bytedance_android_livesdk_interactivity_enteranim_view_UserEnterRankView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setupUI(BaseEnterUserMessage baseEnterUserMessage) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        int i = baseEnterUserMessage.LJIIIZ;
        if (i == 0) {
            setVisibility(8);
            return;
        }
        if (i == 1) {
            this.a.setBackgroundResource(R.drawable.__res_0x7f086c04);
            textView.setText(R.string.__res_0x7f11a0b1);
            return;
        }
        if (i == 2) {
            this.a.setBackgroundResource(R.drawable.__res_0x7f086c05);
            textView.setText(R.string.__res_0x7f11a0b3);
        } else if (i == 3) {
            this.a.setBackgroundResource(R.drawable.__res_0x7f086c06);
            textView.setText(R.string.__res_0x7f11a0b4);
        } else if (i == 4) {
            this.a.setVisibility(8);
            textView.setText(R.string.__res_0x7f11a0b2);
        } else {
            setVisibility(8);
        }
    }

    public UserEnterRankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
