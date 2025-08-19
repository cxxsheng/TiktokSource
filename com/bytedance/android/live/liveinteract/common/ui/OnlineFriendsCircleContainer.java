package com.bytedance.android.live.liveinteract.common.ui;

import X.C0XNL;
import X.C1752906my;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;

/* loaded from: classes34.dex */
public class OnlineFriendsCircleContainer extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.com.ui.OnlineFriendsCircleContainer", "com_bytedance_android_live_liveinteract_common_ui_OnlineFriendsCircleContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List list) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int size = list.size();
        if (size >= 3) {
            size = 3;
        }
        for (int i = 0; i < size; i++) {
            ActiveUser activeUser = (ActiveUser) list.get(i);
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            int i2 = this.b;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
            layoutParams.leftMargin = this.c * i;
            addView(relativeLayout, layoutParams);
            HSImageView hSImageView = new HSImageView(getContext());
            int i3 = this.b;
            relativeLayout.addView(hSImageView, new RelativeLayout.LayoutParams(i3, i3));
            LiveImageUtils.LJJIFFI(hSImageView, activeUser.user.getAvatarThumb(), R.drawable.__res_0x7f086c48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white), C1752906my.LIZ(getContext(), 4.0f));
            if (activeUser.isActive) {
                HSImageView hSImageView2 = new HSImageView(getContext());
                int i4 = this.a;
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i4, i4);
                layoutParams2.addRule(12);
                layoutParams2.addRule(11);
                layoutParams2.rightMargin = this.d;
                hSImageView2.setImageResource(R.drawable.__res_0x7f0863ff);
                relativeLayout.addView(hSImageView2, layoutParams2);
            }
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            getChildAt(childCount).bringToFront();
        }
    }

    public OnlineFriendsCircleContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = (int) C1752906my.LIZ(getContext(), 64.0f);
        this.a = (int) C1752906my.LIZ(getContext(), 12.0f);
        this.c = (int) C1752906my.LIZ(getContext(), 40.0f);
        this.d = (int) C1752906my.LIZ(getContext(), 10.0f);
    }
}
