package com.bytedance.android.livesdk.chatroom.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class AvatarIconView extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final ImageView c;
    public final int d;
    public final int e;
    public final int f;

    public void setAvatar(int i) {
        ImageUtil.LJIILL(this.a, i, -1, -1);
    }

    public void setAvatar(IImageModel iImageModel) {
        if (iImageModel != null) {
            LiveImageUtils.LJJ(this.a, iImageModel, this.d, this.d, R.drawable.__res_0x7f086d28);
        }
    }

    public void setAvatarBorder(IImageModel iImageModel) {
        if (iImageModel != null) {
            this.b.setVisibility(0);
            ImageView imageView = this.b;
            int i = this.e;
            LiveImageUtils.LJIIL(imageView, iImageModel, i, i);
            return;
        }
        this.b.setVisibility(8);
    }

    public void setIcon(IImageModel iImageModel) {
        if (iImageModel != null) {
            this.c.setVisibility(0);
            ImageView imageView = this.c;
            int i = this.f;
            ImageUtil.loadImage(imageView, iImageModel, i, i, -1, null);
            return;
        }
        this.c.setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.AvatarIconView", "com_bytedance_android_livesdk_chatroom_widget_AvatarIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AvatarIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int iDip2Px = (int) UIUtils.dip2Px(context, 100.0f);
        this.d = iDip2Px;
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 42.0f);
        this.f = iDip2Px2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e48, R.attr.__res_0x7f040e49, R.attr.__res_0x7f040e88});
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iDip2Px);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iDip2Px2);
            typedArrayObtainStyledAttributes.recycle();
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = this.d;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        int i2 = this.e;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        addView(imageView2);
        ImageView imageView3 = new ImageView(context);
        this.c = imageView3;
        int i3 = this.f;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i3, i3);
        layoutParams3.bottomMargin = (int) UIUtils.dip2Px(context, 3.0f);
        layoutParams3.rightMargin = (int) UIUtils.dip2Px(context, 2.0f);
        layoutParams3.gravity = 8388693;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams3);
        addView(imageView3);
        imageView3.setVisibility(4);
    }
}
