package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1364305Fm extends FrameLayout {
    public final FrameLayout a;
    public final DuxImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public final void setActionButtonClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, onClickListener);
    }

    public final void setActionButtonTextColor(int i) {
        this.e.setTextColor(i);
    }

    public final void setImageResource(Drawable drawable) {
        this.b.setImageDrawable(drawable);
    }

    public final void setPrimaryTextColor(int i) {
        this.c.setTextColor(i);
    }

    public final void setSecondaryTextColor(int i) {
        this.d.setTextColor(i);
    }

    public final void setActionButtonText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.e.setText(text);
    }

    public final void setActionButtonVisible(boolean z) {
        int i;
        TextView textView = this.e;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final void setImageResource(int i) {
        this.b.setImageResource(i);
    }

    public final void setImageVisible(boolean z) {
        int i;
        DuxImageView duxImageView = this.b;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        duxImageView.setVisibility(i);
    }

    public final void setPrimaryText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.c.setText(text);
    }

    public final void setSecondaryText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.d.setText(text);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.InspireDefaultView", "com_ss_android_ugc_gamora_recorder_inspire_InspireDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1364305Fm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1fd1, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.a = frameLayout;
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.nkt);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._3ap_res_0x7f0abe75);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._3aq_res_0x7f0abe76);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.tv_action_btn);
    }
}
