package Y;

import X.C941200aUV;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.profile.usecase.NewProfileEnterExitUseCase;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class AConsumerS143S0300000_22 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS143S0300000_22 aConsumerS143S0300000_22, Object obj) {
        View view = (View) aConsumerS143S0300000_22.l0;
        if (view != null) {
            final NewProfileEnterExitUseCase newProfileEnterExitUseCase = (NewProfileEnterExitUseCase) aConsumerS143S0300000_22.l1;
            final Function0 function0 = (Function0) aConsumerS143S0300000_22.l2;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ate
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final NewProfileEnterExitUseCase newProfileEnterExitUseCase2 = newProfileEnterExitUseCase;
                    final Function0<Unit> function02 = function0;
                    Animator animator = newProfileEnterExitUseCase2.LJI;
                    if (animator != null) {
                        animator.end();
                    }
                    ValueAnimator valueAnimatorLIZIZ = newProfileEnterExitUseCase2.LIZIZ(newProfileEnterExitUseCase2.LIZLLL, true);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZIZ, new AnimatorListenerAdapter() { // from class: X.0atY
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                            ProfileMonitor profileMonitorLJ = newProfileEnterExitUseCase2.LJ();
                            if (profileMonitorLJ != null) {
                                profileMonitorLJ.LJIIIIZZ(TimeType.EnterAnimEnd);
                            }
                            newProfileEnterExitUseCase2.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.ENTER_END));
                            ALogger.i("NewUserProfile", "EnterExitUseCase: ENTER_END");
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            View view2 = newProfileEnterExitUseCase2.LIZJ;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            ProfileMonitor profileMonitorLJ = newProfileEnterExitUseCase2.LJ();
                            if (profileMonitorLJ != null) {
                                profileMonitorLJ.LJIIIIZZ(TimeType.EnterAnimStart);
                            }
                            newProfileEnterExitUseCase2.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.ENTER_START));
                            ALogger.i("NewUserProfile", "EnterExitUseCase: ENTER_START");
                        }
                    });
                    valueAnimatorLIZIZ.start();
                    newProfileEnterExitUseCase2.LJI = valueAnimatorLIZIZ;
                }
            });
        }
    }

    public static final void accept$1(AConsumerS143S0300000_22 aConsumerS143S0300000_22, Object obj) {
        User user;
        HostInfo hostInfo;
        IFollowPair iFollowPair = (IFollowPair) obj;
        RoomAuthStatus roomAuthStatus = ((Room) aConsumerS143S0300000_22.l0).getRoomAuthStatus();
        boolean z = false;
        if (roomAuthStatus == null || roomAuthStatus.useHostInfo != 1 ? iFollowPair.getFollowStatus() == 0 : !(iFollowPair.getFollowStatus() != 0 && (user = (User) aConsumerS143S0300000_22.l1) != null && (hostInfo = user.getHostInfo()) != null && hostInfo.isFollowing())) {
            z = true;
        }
        ((Function1) aConsumerS143S0300000_22.l2).invoke(Boolean.valueOf(!z));
    }

    public static final void accept$2(AConsumerS143S0300000_22 aConsumerS143S0300000_22, Object obj) {
        User user;
        HostInfo hostInfo;
        IFollowPair iFollowPair = (IFollowPair) obj;
        if (((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).isViewValid && iFollowPair != null) {
            RoomAuthStatus roomAuthStatus = ((Room) aConsumerS143S0300000_22.l1).getRoomAuthStatus();
            boolean z = true;
            if (roomAuthStatus == null || roomAuthStatus.useHostInfo != 1 ? iFollowPair.getFollowStatus() != 0 : iFollowPair.getFollowStatus() != 0 && (user = (User) aConsumerS143S0300000_22.l2) != null && (hostInfo = user.getHostInfo()) != null && hostInfo.isFollowing()) {
                z = false;
            }
            if (!z) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jbj).getVisibility() == 0 && !((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jbj)).isAnimating()) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jbj)).setVisibility(8);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jci)).setVisibility(8);
                    return;
                }
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jbj).getVisibility() != 8) {
                return;
            }
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jbj)).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((LiveEndTitleWidget) aConsumerS143S0300000_22.l0).contentView, R.id.jci)).setVisibility(0);
        }
    }

    public static final void accept$3(AConsumerS143S0300000_22 aConsumerS143S0300000_22, Object obj) {
        C941200aUV c941200aUV = (C941200aUV) aConsumerS143S0300000_22.l0;
        Consumer consumer = (Consumer) aConsumerS143S0300000_22.l1;
        List list = (List) aConsumerS143S0300000_22.l2;
        LiveStateResponse liveStateResponse = (LiveStateResponse) obj;
        c941200aUV.getClass();
        if (liveStateResponse != null && consumer != null) {
            Map map = liveStateResponse.b.LIZ;
            if (map == null) {
                map = new HashMap(0);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                Long l = (Long) map.get(Long.valueOf(jLongValue));
                if (l == null) {
                    l = 0L;
                }
                if (l.longValue() != 0) {
                    ((HashMap) c941200aUV.LIZ).put(Long.valueOf(jLongValue), l);
                    ((HashMap) c941200aUV.LIZIZ).put(Long.valueOf(jLongValue), Long.valueOf(System.currentTimeMillis()));
                }
                ((HashMap) c941200aUV.LJ).put(Long.valueOf(jLongValue), l);
                ((HashMap) c941200aUV.LIZLLL).put(Long.valueOf(jLongValue), Long.valueOf(System.currentTimeMillis()));
            }
            consumer.accept(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS143S0300000_22(Object obj, View view, NewProfileEnterExitUseCase newProfileEnterExitUseCase, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = view;
        this.l2 = newProfileEnterExitUseCase;
    }
}
