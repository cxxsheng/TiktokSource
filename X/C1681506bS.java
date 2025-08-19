package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06bS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1681506bS {
    public static final int LJIIJJI = C1621630sBy.LIZJ(17.0f);
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public final ImageView LIZJ;
    public final HSImageView LIZLLL;
    public final TextView LJ;
    public final TextView LJFF;
    public final HSImageView LJI;
    public AnimatorSet LJII;
    public final ImageView LJIIIIZZ;
    public final List<C2493709jA> LJIIIZ;
    public int LJIIJ;

    public final void LIZ(final C2493709jA message) {
        int width;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(message, "message");
        AnimatorSet animatorSet = this.LJII;
        if (animatorSet != null && animatorSet.isRunning()) {
            ((ArrayList) this.LJIIIZ).add(message);
            return;
        }
        IImageModel avatarThumb = null;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
            avatarThumb = owner.getAvatarThumb();
        }
        this.LJ.setText(message.b);
        this.LIZ.setAlpha(0.9f);
        this.LJFF.setText(C1596160rWt.LJII(message.a, "", false));
        if (this.LIZIZ.getWidth() < C1621630sBy.LIZJ(140.0f)) {
            width = C1621630sBy.LIZJ(140.0f);
        } else {
            width = this.LIZIZ.getWidth();
        }
        int i = LJIIJJI;
        this.LJIIJ = width - i;
        LiveImageUtils.LJIILIIL(this.LJI, message.c, new ImageLoadListenerAdapter() { // from class: X.06bT
            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadStarted(IImageModel iImageModel) {
                this.LIZ.LJI.setVisibility(0);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadFailed(IImageModel iImageModel, Exception exc) {
                this.LIZ.LJI.setVisibility(8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load light animation gift model failed,msg id = ");
                sb.append(message.getMessageId());
                ALogger.e("gift_exhibition", StringBuilderCache.release(sb));
            }
        });
        ImageUtil.LJIIL(this.LIZLLL, avatarThumb);
        UIUtils.updateLayoutMargin(this.LJI, this.LJIIJ - C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(2.0f), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(message, 4684));
        AnimatorSet animatorSet2 = this.LJII;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            return;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 57));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(this, 58));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.06Xc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                int iLIZJ;
                InterfaceC1162204Zt<IRoom> room2;
                IRoom value2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.setVisibility(0);
                if (this.a.LJ.getWidth() > 0) {
                    iLIZJ = this.a.LJ.getWidth();
                } else {
                    iLIZJ = C1621630sBy.LIZJ(12.0f) * this.a.LJ.getText().length();
                }
                UIUtils.updateLayoutMargin(this.a.LJIIIIZZ, C1621630sBy.LIZJ(38.0f) + iLIZJ, C1621630sBy.LIZJ(7.0f), 0, 0);
                this.a.getClass();
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Pair[] pairArr = new Pair[2];
                Long lValueOf = null;
                InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
                if (interfaceC1591810rPsLJFF2 != null && (room2 = interfaceC1591810rPsLJFF2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                    lValueOf = Long.valueOf(value2.getId());
                }
                pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
                pairArr[1] = TuplesKt.to("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                middlewareLiveLoggerInst.sendLog("livesdk_giftwall_animated_icon_show", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, new C274780Aj3(), LiveAdLog.inst());
            }
        });
        int i2 = this.LJIIJ;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i2 + i);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.setStartDelay(100L);
        valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(this, 59));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, "translationX", C1621630sBy.LIZJ(-128.0f), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 60));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJFF, "translationX", C1621630sBy.LIZJ(-128.0f), 0.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(this, 61));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJI, "translationX", C1621630sBy.LIZJ(-128.0f), 0.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJIIIIZZ, "translationX", C1621630sBy.LIZJ(-128.0f), 0.0f);
        objectAnimatorOfFloat4.setDuration(200L);
        objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        animatorSet3.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet4 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(150L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS191S0100000_3(this, 54));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.setDuration(150L);
        valueAnimatorOfFloat4.setStartDelay(50L);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS191S0100000_3(this, 55));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.06Xd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.setVisibility(8);
            }
        });
        int i3 = this.LJIIJ;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i + i3, i3);
        valueAnimatorOfInt2.setDuration(150L);
        valueAnimatorOfInt2.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS191S0100000_3(this, 56));
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LJ, "translationX", 0.0f, C1621630sBy.LIZJ(-20.0f));
        objectAnimatorOfFloat5.setDuration(150L);
        objectAnimatorOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LJFF, "translationX", 0.0f, C1621630sBy.LIZJ(-20.0f));
        objectAnimatorOfFloat6.setDuration(150L);
        objectAnimatorOfFloat6.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.LJIIIIZZ, "translationX", 0.0f, C1621630sBy.LIZJ(-20.0f));
        objectAnimatorOfFloat7.setDuration(150L);
        objectAnimatorOfFloat7.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.LJI, "translationX", 0.0f, C1621630sBy.LIZJ(-20.0f));
        objectAnimatorOfFloat8.setDuration(150L);
        objectAnimatorOfFloat8.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        animatorSet4.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfInt2, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8);
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet4.setStartDelay(PageSessionHandleDelay.DEFAULT);
        animatorSet5.playSequentially(animatorSet3, animatorSet4);
        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.06bU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJII = null;
                if (!r1.LJIIIZ.isEmpty()) {
                    C1681506bS c1681506bS = this.a;
                    c1681506bS.LIZ((C2493709jA) ((ArrayList) c1681506bS.LJIIIZ).remove(0));
                }
            }
        });
        animatorSet5.start();
        this.LJII = animatorSet5;
    }

    public C1681506bS(FrameLayout containerView, View contentView) {
        View view;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = containerView;
        this.LIZIZ = contentView;
        this.LJIIIZ = new ArrayList();
        Object parent = containerView.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            view.bringToFront();
        }
        containerView.getLayoutParams().width = contentView.getLayoutParams().width;
        containerView.setVisibility(8);
        ImageView imageView = new ImageView(containerView.getContext());
        imageView.setBackgroundResource(R.drawable.__res_0x7f086209);
        containerView.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        this.LIZJ = imageView;
        TextView textView = new TextView(containerView.getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.9f);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(8388613);
        textView.setEllipsize(null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = C1621630sBy.LIZJ(3.0f);
        layoutParams.leftMargin = C1621630sBy.LIZJ(38.0f);
        containerView.addView(textView, layoutParams);
        this.LJ = textView;
        TextView textView2 = new TextView(containerView.getContext());
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-1);
        textView2.setAlpha(0.7f);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(8388613);
        textView2.setEllipsize(null);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C1621630sBy.LIZJ(18.0f);
        layoutParams2.leftMargin = C1621630sBy.LIZJ(38.0f);
        containerView.addView(textView2, layoutParams2);
        this.LJFF = textView2;
        ImageView imageView2 = new ImageView(containerView.getContext());
        imageView2.setBackgroundResource(R.drawable.__res_0x7f0864f3);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = C1621630sBy.LIZJ(6.0f);
        layoutParams3.leftMargin = C1621630sBy.LIZJ(38.0f);
        containerView.addView(imageView2, layoutParams3);
        this.LJIIIIZZ = imageView2;
        HSImageView hSImageView = new HSImageView(containerView.getContext());
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f));
        layoutParams4.topMargin = C1621630sBy.LIZJ(1.0f);
        layoutParams4.leftMargin = contentView.getWidth() - C1621630sBy.LIZJ(20.0f);
        containerView.addView(hSImageView, layoutParams4);
        this.LJI = hSImageView;
        HSImageView hSImageView2 = new HSImageView(containerView.getContext());
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f));
        layoutParams5.topMargin = C1621630sBy.LIZJ(1.0f);
        layoutParams5.leftMargin = C1621630sBy.LIZJ(2.0f);
        containerView.addView(hSImageView2, layoutParams5);
        this.LIZLLL = hSImageView2;
    }
}
