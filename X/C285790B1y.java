package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import t.TimonTransmit;

/* renamed from: X.0B1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285790B1y extends LiveRecyclableWidget {
    public C285770B1w a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37f5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a157";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        long currentPlayTime;
        C285770B1w c285770B1w = this.a;
        if (c285770B1w != null) {
            DataCenter dataCenter = this.dataCenter;
            c285770B1w.getClass();
            long j = C278530Ap6.LIZ.getValue().LIZ * 1000;
            ObjectAnimator objectAnimator = c285770B1w.LJI;
            if (objectAnimator != null) {
                currentPlayTime = objectAnimator.getCurrentPlayTime() + (j - c285770B1w.LJI.getDuration());
                c285770B1w.LJI.cancel();
                c285770B1w.LJI.removeAllListeners();
            } else {
                currentPlayTime = 0;
            }
            if (c285770B1w.LJI != null) {
                j = currentPlayTime;
            }
            dataCenter.lambda$put$1("data_back_to_pre_room_fraction", Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int i;
        int i2;
        if (this.contentView != null) {
            Context context = this.context;
            Lifecycle lifecycle = getLifecycle();
            ViewGroup viewGroup = (ViewGroup) this.contentView;
            final C285770B1w c285770B1w = new C285770B1w(context, lifecycle, viewGroup);
            this.a = c285770B1w;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                Bundle bundle = (Bundle) dataCenter.get("data_room_back");
                c285770B1w.LJIIIIZZ = bundle;
                if (bundle != null && bundle.getLong("show_time", 0L) >= 0) {
                    Parcelable parcelable = c285770B1w.LJIIIIZZ.getParcelable("pre_room_user_avatar");
                    if (parcelable instanceof ImageModel) {
                        int i3 = c285770B1w.LIZ;
                        ImageLoader.LIZ(c285770B1w.LIZJ, (ImageModel) parcelable, i3, i3);
                    }
                    UIUtils.setViewVisibility(viewGroup, 0);
                    C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS43S0100000_6(c285770B1w, 236));
                    long jLongValue = ((Long) dataCenter.get("data_room_id", (String) 0L)).longValue();
                    if (c285770B1w.LJFF != jLongValue && (i2 = C278530Ap6.LIZ.getValue().LIZJ) != 1 && i2 != 3) {
                        ToastUtil.systemToast(viewGroup.getContext(), R.string.__res_0x7f1192e4);
                    }
                    c285770B1w.LJFF = jLongValue;
                    CircleProgressView circleProgressView = c285770B1w.LJ;
                    if (LiveFlavorUtils.isDouyin) {
                        i = -54187;
                    } else {
                        i = -45517;
                    }
                    circleProgressView.setBorderColor(i);
                    c285770B1w.LJ.setBorderWidth(C1621630sBy.LIZJ(1.5f));
                    c285770B1w.LJ.setCounterClockWise(false);
                    c285770B1w.LIZLLL.setText(R.string.__res_0x7f1190d1);
                    long jLongValue2 = ((Long) dataCenter.get("data_back_to_pre_room_fraction", (String) 0L)).longValue();
                    if (((Boolean) dataCenter.get("data_back_to_pre_room_countdown_dismiss", (String) Boolean.TRUE)).booleanValue()) {
                        long j = c285770B1w.LJIIIIZZ.getLong("show_time", 0L) * 1000;
                        long jMin = C278530Ap6.LIZ.getValue().LIZ * 1000;
                        if (j > 0) {
                            jMin = Math.min(j, jMin);
                        }
                        float f = 360.0f;
                        if (jLongValue2 > 0) {
                            f = 360.0f - ((jLongValue2 * 360.0f) / jMin);
                            jMin -= jLongValue2;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c285770B1w.LJ, "progress", f, 0.0f);
                        c285770B1w.LJI = objectAnimatorOfFloat;
                        if (objectAnimatorOfFloat != null) {
                            objectAnimatorOfFloat.setDuration(jMin);
                            TimonTransmit.android_animation_Animator_addListener(c285770B1w.LJI, new AnimatorListenerAdapter() { // from class: X.0B1x
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    c285770B1w.LIZIZ.setVisibility(8);
                                }
                            });
                            c285770B1w.LJI.start();
                        }
                    }
                    long j2 = C278530Ap6.LIZ.getValue().LIZIZ * 1000;
                    if (jLongValue2 < j2) {
                        j2 -= jLongValue2;
                    }
                    Observable observableDelay = Observable.just(c285770B1w).delay(j2, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LIZIZ(C1634400sWZ.LIZIZ(lifecycle, Lifecycle.Event.ON_DESTROY)))).LIZJ(new AConsumerS176S0000000_6(9), RxUtil.LIZIZ);
                    Bundle bundle2 = c285770B1w.LJIIIIZZ;
                    if (bundle2 != null) {
                        long j3 = bundle2.getLong("live.intent.extra.ROOM_ID", 0L);
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
                        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.put(filter, "room_id", "anchor_id");
                        extraObtain.put("to_room_id", String.valueOf(j3));
                        extraObtain.put("to_anchor_id", UserIdCompat.CC.readUidStrFromBundle(c285770B1w.LJIIIIZZ, "anchor_id"));
                        extraObtain.put("orientation", String.valueOf(c285770B1w.LJIIIIZZ.getInt("orientation", 0)));
                        extraObtain.put(filter2, "enter_from_merge", "enter_method", "action_type");
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        Map<String, String> map = extraObtain.map();
                        LiveDrawerLog liveDrawerLog = new LiveDrawerLog();
                        liveDrawerLog.setRoomId(jLongValue);
                        iLiveLoggerLIZLLL.sendLog("livesdk_return_show", map, liveDrawerLog);
                        return;
                    }
                    return;
                }
            }
            viewGroup.setVisibility(8);
            return;
        }
        UIUtils.setViewVisibility(this.containerView, 8);
    }
}
