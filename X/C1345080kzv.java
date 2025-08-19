package X;

import Y.ACListenerS65S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0kzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345080kzv extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public static int z = -1;
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final RemoteImageView f;
    public final RemoteImageView g;
    public final ImageView h;
    public final LinearLayout i;
    public final ProgressBar j;
    public final TextView k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3245m;
    public final ImageView n;
    public final TextView o;
    public final ViewGroup p;
    public final ViewGroup q;
    public final TextView r;
    public final MusicPlayingAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f3246t;
    public final ImageView u;
    public final TextView v;
    public final InterfaceC1345100kzx w;
    public final Context x;
    public Music y;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        Music music = this.y;
        if (music != null) {
            this.w.GO(music);
        }
    }

    public final void i2(boolean z2, boolean z3) {
        int i;
        int i2;
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        RemoteImageView remoteImageView = this.f;
        Context context = this.x;
        if (z2) {
            i = R.string.__res_0x7f1115c6;
        } else {
            i = R.string.__res_0x7f1115c7;
        }
        remoteImageView.setContentDescription(context.getString(i));
        if (!this.w.Aw().booleanValue()) {
            if (z2) {
                if (this.f3245m.getVisibility() != 0) {
                    if (z3) {
                        this.l.setClickable(false);
                        int i3 = -z;
                        this.f3245m.setVisibility(0);
                        ((ViewGroup.MarginLayoutParams) this.l.getLayoutParams()).rightMargin = i3;
                        h2(0, 1, i3, 0, 100L, false);
                    } else {
                        this.f3245m.setVisibility(0);
                    }
                }
            } else if (this.f3245m.getVisibility() != 8) {
                if (z3) {
                    this.l.setClickable(false);
                    h2(1, 0, 0, -z, 0L, true);
                } else {
                    this.f3245m.setVisibility(8);
                }
            }
        }
        ImageView imageView = this.h;
        if (z2) {
            i2 = R.drawable.__res_0x7f085817;
        } else {
            i2 = R.drawable.__res_0x7f08581a;
        }
        imageView.setImageResource(i2);
        if (z2) {
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.x, R.color.__res_0x7f060156));
            this.s.setVisibility(0);
            this.s.LIZ();
            this.o.setBackground(ContextCompat.getDrawable(this.x, R.drawable.__res_0x7f08575e));
            this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.x, R.color.ConstTextInverse));
            return;
        }
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.x, R.color.TextPrimary));
        this.s.setVisibility(8);
        this.s.LIZIZ();
        this.o.setBackground(ContextCompat.getDrawable(this.x, R.drawable.__res_0x7f08575d));
        this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.x, R.color.TextPrimary));
    }

    public C1345080kzv(View view, InterfaceC1345100kzx interfaceC1345100kzx) {
        super(view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2a4_res_0x7f0ab835);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.m_5_res_0x7f0a597e);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2___res_0x7f0abe15);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2v8_res_0x7f0abb89);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wzp);
        this.f = remoteImageView;
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wzo);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nlg);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pua);
        this.j = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s9i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rs7);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d65);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wd__res_0x7f0a92c9);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3im_res_0x7f0abfb3);
        this.f3245m = textView;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rr5);
        this.n = imageView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._261_res_0x7f0abd3e);
        this.o = textView2;
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wcq);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dqm);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2rw_res_0x7f0abadc);
        this.s = (MusicPlayingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rp0);
        this.f3246t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2tx_res_0x7f0abb2e);
        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2tw_res_0x7f0abb2d);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2tv_res_0x7f0abb2c);
        this.x = view.getContext();
        this.w = interfaceC1345100kzx;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS65S0100000_28(this, 32));
        ProfileDarkBgExp.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS65S0100000_28(this, 33));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS65S0100000_28(this, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS65S0100000_28(this, 35));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS65S0100000_28(this, 36));
        if (z <= 0) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            z = textView.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
    }

    public final void h2(int i, int i2, int i3, int i4, long j, final boolean z2) {
        ValueAnimator duration = ValueAnimator.ofInt(i3, i4).setDuration(CameraPositionSearchWaitTime.DEFAULT);
        duration.addUpdateListener(new AUListenerS212S0100000_28(this, 10));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0kzw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.l.setClickable(true);
                if (z2) {
                    this.b.f3245m.setVisibility(8);
                    this.b.f3245m.clearAnimation();
                    ((ViewGroup.MarginLayoutParams) this.b.l.getLayoutParams()).rightMargin = 0;
                }
            }
        });
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(new AlphaAnimation(i, i2));
        animationSet.setFillAfter(true);
        animationSet.setDuration(100);
        animationSet.setStartOffset(j);
        this.f3245m.startAnimation(animationSet);
        duration.start();
    }
}
