package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043Y, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C043Y extends RelativeLayout implements InterfaceC19372810jz {
    public final AvatarImageWithVerify a;

    @Override // X.InterfaceC19371610jn
    public final View asView() {
        return this;
    }

    @Override // X.InterfaceC19372810jz
    public final DuxImageView getActiveImageView() {
        return null;
    }

    @Override // X.InterfaceC19372810jz
    public final LiveCircleView getLiveBorder() {
        return null;
    }

    @Override // X.InterfaceC19372810jz
    public final DuxImageView getLiveTag() {
        return null;
    }

    @Override // X.InterfaceC19372810jz
    public final AvatarImageWithVerify getAvatarImageWithVerify() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C043Y(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c44, this, true);
        this.a = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.userlist.CustomUserAvatarView", "com_ss_android_ugc_aweme_feed_recommend_userlist_CustomUserAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
