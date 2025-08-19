package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS94S0100000_6;
import Y.ARunnableS35S0101000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.event.BackRoomViewState;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import t.TimonTransmit;

/* renamed from: X.0B2A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B2A {
    public final int LIZ;
    public final ViewGroup LIZIZ;
    public HSImageView LIZJ;
    public TextView LIZLLL;
    public CircleProgressView LJ;
    public final Lifecycle LJFF;
    public ObjectAnimator LJI;
    public final Context LJII;
    public Long LJIIIIZZ;
    public Bundle LJIIIZ;
    public boolean LJIIJ;
    public InterfaceC18487075u LJIIJJI;
    public Map<String, String> LJIIL;
    public int LJIILIIL;
    public BackRoomViewState.ChangeType LJIILJJIL = BackRoomViewState.ChangeType.GONE;
    public Disposable LJIILL;
    public ValueAnimator LJIILLIIL;

    public static String LIZIZ(int i) {
        return i == 16 ? "record" : i == 15 ? "premiere" : i == 14 ? "live" : "";
    }

    public final void LIZJ(long j) {
        if (this.LIZLLL != null) {
            ValueAnimator valueAnimator = this.LJIILLIIL;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            UIUtils.updateLayout(this.LIZLLL, -2, -3);
        }
        LIZLLL(j);
    }

    public final void LJI(int i) {
        if (this.LIZIZ.getVisibility() == 0) {
            this.LJIILJJIL = BackRoomViewState.ChangeType.VISIBLE;
            this.LJIILIIL = this.LIZIZ.getRight();
            TimonTransmit.android_view_View_post(this.LIZIZ, new ARunnableS35S0101000_6(this, i, 1));
        } else {
            this.LJIILJJIL = BackRoomViewState.ChangeType.GONE;
            this.LJIILIIL = 0;
            LJII(i);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.Tn1() && (viewGroup = this.LIZIZ) != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()) != null) {
            if (z) {
                marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(98.0f);
            } else {
                marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(52.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams);
        }
    }

    public final void LJIIIZ(boolean z) {
        ObjectAnimator objectAnimator;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup == null) {
            return;
        }
        if (z) {
            viewGroup.setVisibility(8);
        } else if (this.LJIIIZ != null && (((objectAnimator = this.LJI) != null && objectAnimator.isRunning()) || C278500Ap3.LIZ.getValue().LIZJ == 4)) {
            this.LIZIZ.setVisibility(0);
        }
        LJI(0);
    }

    public final void LJII(int i) {
        RoomContext roomContextVo1;
        Long l = this.LJIIIIZZ;
        if (l != null && l.longValue() > 0 && C0B2D.LIZ.getValue().booleanValue()) {
            roomContextVo1 = RoomContext.wo1(this.LJIIIIZZ.longValue(), null);
        } else {
            roomContextVo1 = RoomContext.vo1();
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, roomContextVo1);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1583400rCJLIZ.We1().setValue(new BackRoomViewState(this.LJIILJJIL, this.LJIILIIL));
            interfaceC1583400rCJLIZ.xN().LIZ(new C0B2F(new BackRoomViewState(this.LJIILJJIL, this.LJIILIIL), i));
        }
    }

    public final void LIZLLL(long j) {
        int i;
        Lazy lazy = LiveBackRoomStackManager.LIZ;
        if (LiveBackRoomStackManager.LIZLLL(C1295704vQ.LIZ(this.LJII)).LIZIZ() != null) {
            this.LJIIIZ = LiveBackRoomStackManager.LIZLLL(C1295704vQ.LIZ(this.LJII)).LIZIZ();
        } else {
            this.LJIIIZ = null;
            UIUtils.setViewVisibility(this.LIZIZ, 8);
        }
        if (this.LJIIIZ == null) {
            UIUtils.setViewVisibility(this.LIZIZ, 8);
            if (C0B2D.LIZ.getValue().booleanValue()) {
                LJI(0);
                return;
            }
            return;
        }
        C278500Ap3 c278500Ap3 = C278500Ap3.LIZ;
        if (c278500Ap3.getValue().LIZJ == 3) {
            UIUtils.setViewVisibility(this.LIZIZ, 8);
            if (C0B2D.LIZ.getValue().booleanValue()) {
                LJI(0);
                return;
            }
            return;
        }
        Parcelable parcelable = this.LJIIIZ.getParcelable("pre_room_user_avatar");
        if (parcelable instanceof ImageModel) {
            int i2 = this.LIZ;
            ImageLoader.LIZ(this.LIZJ, (ImageModel) parcelable, i2, i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, new ACListenerS40S0100000_2(this, 657));
        CircleProgressView circleProgressView = this.LJ;
        if (LiveFlavorUtils.isDouyin) {
            i = -54187;
        } else {
            i = -45517;
        }
        circleProgressView.setBorderColor(i);
        this.LJ.setBorderWidth(C1621630sBy.LIZJ(1.5f));
        this.LJ.setCounterClockWise(false);
        long j2 = this.LJIIIZ.getInt("live.intent.extra.ITEM_TYPE");
        if (j2 != 16 && j2 != 15 && j2 != 14) {
            this.LIZIZ.setContentDescription(this.LJII.getString(R.string.__res_0x7f1190d1));
            this.LIZLLL.setText(R.string.__res_0x7f1190d1);
        } else {
            this.LIZIZ.setContentDescription(this.LJII.getString(R.string.__res_0x7f1190d0));
            this.LIZLLL.setText(R.string.__res_0x7f1190d0);
        }
        String string = this.LJIIIZ.getString("live.intent.extra.ROOM_BACK_ENTRY_TEXT");
        if (!TextUtils.isEmpty(string)) {
            this.LIZIZ.setContentDescription(string);
            this.LIZLLL.setText(string);
        }
        if (c278500Ap3.getValue().LIZJ != 4) {
            long j3 = c278500Ap3.getValue().LIZ * 1000;
            ObjectAnimator objectAnimator = this.LJI;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, "progress", 360.0f, 0.0f);
            this.LJI = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(j3);
                TimonTransmit.android_animation_Animator_addListener(this.LJI, new AnimatorListenerAdapter() { // from class: X.0B2C
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                        animator.removeAllListeners();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        this.a.LJIIIZ(true);
                    }
                });
                this.LJI.start();
            }
        }
        Context context = this.LJII;
        if (context instanceof Activity) {
            LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) context), null);
        }
        LJI(0);
        long j4 = c278500Ap3.getValue().LIZIZ * 1000;
        Disposable disposable = this.LJIILL;
        if (disposable != null && !disposable.isDisposed()) {
            this.LJIILL.dispose();
        }
        Observable observableDelay = Observable.just(this).delay(j4, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIILL = ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LIZIZ(C1634400sWZ.LIZIZ(this.LJFF, Lifecycle.Event.ON_DESTROY)))).LIZJ(new AConsumerS176S0000000_6(10), RxUtil.LIZIZ);
        this.LJIIIIZZ = Long.valueOf(j);
        this.LJIIJ = true;
        if (this.LJII instanceof FragmentActivity) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1571505yo.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.LJII))).LIZ(new AConsumerS94S0100000_6(this, 320));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0237, code lost:
    
        if ((r3 instanceof com.bytedance.android.livesdkapi.depend.model.live.episode.Episode) != false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2A.LIZ(java.lang.String):boolean");
    }

    public final void LJIIJ(int i, Configuration configuration) {
        ObjectAnimator objectAnimator;
        if (this.LJIIIZ != null && (((objectAnimator = this.LJI) != null && objectAnimator.isRunning()) || C278500Ap3.LIZ.getValue().LIZJ == 4)) {
            if (configuration == null && C1621630sBy.LJIJI() != null) {
                configuration = C1621630sBy.LJIJI().getConfiguration();
            }
            RoomContext roomContextVo1 = RoomContext.vo1();
            if (i == 1 || (configuration != null && configuration.orientation == 1)) {
                LJIIIZ(false);
                LJIIIIZZ(false);
            } else if (roomContextVo1 != null && roomContextVo1.Tn1() && VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableLandJump() && ((PadConfigUtils.LIZJ() && i == 13) || i == 0 || i == 8)) {
                LJIIIZ(false);
                LJIIIIZZ(true);
            }
            LJI(0);
            return;
        }
        LJIIIZ(true);
    }

    public final void LJ(String str, String str2) {
        long currentPlayTime;
        long j = this.LJIIIZ.getLong("live.intent.extra.ROOM_ID", 0L);
        int i = this.LJIIIZ.getInt("live.intent.extra.ITEM_TYPE", 1);
        Map<String, String> map = this.LJIIL;
        if (map == null) {
            map = new HashMap<>();
        }
        Mob.Extra extraObtain = Mob.Extra.obtain();
        extraObtain.put("return_type", str2);
        ObjectAnimator objectAnimator = this.LJI;
        if (objectAnimator == null) {
            currentPlayTime = 0;
        } else {
            currentPlayTime = objectAnimator.getCurrentPlayTime();
        }
        extraObtain.put("process_duration", String.valueOf(currentPlayTime));
        Lazy lazy = LiveBackRoomStackManager.LIZ;
        extraObtain.put("layer_level", String.valueOf(LiveBackRoomStackManager.LIZLLL(C1295704vQ.LIZ(this.LJII)).size()));
        extraObtain.put("orientation", String.valueOf(this.LJIIIZ.getInt("orientation", 0)));
        if (i != 15 && i != 16 && i != 14) {
            map.put("to_room_type", "normal_room");
        } else {
            map.put("to_vs_episode_id", String.valueOf(this.LJIIIZ.getLong("live.intent.extra.VS_EPISODE_ID", 0L)));
            map.put("to_vs_ep_group_id", this.LJIIIZ.getString("live.intent.extra.EPISODE_GROUP_ID", ""));
            map.put("to_room_type", "vs_room");
            map.put("to_vs_episode_stage", LIZIZ(i));
        }
        map.put("to_room_id", String.valueOf(j));
        map.put("to_anchor_id", UserIdCompat.CC.readUidStrFromBundle(this.LJIIIZ, "anchor_id"));
        map.putAll(extraObtain.map());
        C18490075x.LIZJ.LIZJ(str, map, new Object[0]);
    }

    public final void LJFF(String str, Map<String, String> map) {
        long j = this.LJIIIZ.getLong("live.intent.extra.ITEM_ID", 0L);
        int i = this.LJIIIZ.getInt("live.intent.extra.ITEM_TYPE", 1);
        if (map == null) {
            map = new HashMap<>();
        }
        Lazy lazy = LiveBackRoomStackManager.LIZ;
        map.put("layer_level", String.valueOf(LiveBackRoomStackManager.LIZLLL(C1295704vQ.LIZ(this.LJII)).size()));
        map.put("orientation", String.valueOf(this.LJIIIZ.getInt("orientation", 0)));
        if (i != 15 && i != 16 && i != 14) {
            map.put("to_room_type", "normal_room");
        } else {
            map.put("to_vs_episode_id", String.valueOf(this.LJIIIZ.getLong("live.intent.extra.VS_EPISODE_ID", 0L)));
            map.put("to_vs_ep_group_id", this.LJIIIZ.getString("live.intent.extra.EPISODE_GROUP_ID", ""));
            map.put("to_room_type", "vs_room");
            map.put("to_vs_episode_stage", LIZIZ(i));
        }
        if (i == 14 || i == 1 || i == 15) {
            map.put("to_room_id", String.valueOf(j));
            map.put("to_anchor_id", UserIdCompat.CC.readUidStrFromBundle(this.LJIIIZ, "anchor_id"));
        }
        C18490075x.LIZJ.LIZJ(str, map, new Object[0]);
    }

    public C0B2A(Context context, Lifecycle lifecycle, ViewGroup viewGroup) {
        this.LJFF = lifecycle;
        this.LIZIZ = viewGroup;
        this.LJII = context;
        if (context != null) {
            this.LIZJ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.user_avatar);
            this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bkp);
            this.LJ = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dmb);
            UIUtils.updateLayout(viewGroup, -3, C1621630sBy.LIZJ(26.0f));
        }
        this.LIZ = (int) UIUtils.dip2Px(context, 20.0f);
    }
}
