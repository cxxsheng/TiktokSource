package com.bytedance.android.live.liveinteract.enlarge.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiEnlargeSelectView extends ConstraintLayout {
    public Map<Integer, View> a;
    public ILinkPlayerInfoBridge b;
    public boolean c;

    public final boolean getSelectState() {
        return this.c;
    }

    public final long getSelectUserPosition() {
        if (this.b != null) {
            return r0.getUserPosition();
        }
        return 0L;
    }

    public final void H1(boolean z) {
        this.c = z;
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(D1(R.id.xp8));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(D1(R.id.xp8));
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.enlarge.w.MultiEnlargeSelectView", "com_bytedance_android_live_liveinteract_enlarge_widget_MultiEnlargeSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(ILinkPlayerInfoBridge info) {
        IImageModel avatarMedium;
        Intrinsics.checkNotNullParameter(info, "info");
        this.b = info;
        ImageView imageView = (ImageView) D1(R.id.hqs);
        IBaseUser user = info.getUser();
        String nickName = null;
        if (user != null) {
            avatarMedium = user.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        ImageUtil.LJIIL(imageView, avatarMedium);
        TextView textView = (TextView) D1(R.id.hqw);
        IBaseUser user2 = info.getUser();
        if (user2 != null) {
            nickName = user2.getNickName();
        }
        textView.setText(nickName);
        UtilityKotlinExtentionsKt.LJIJI(D1(R.id.xp8));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiEnlargeSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiEnlargeSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3a34, this);
    }
}
