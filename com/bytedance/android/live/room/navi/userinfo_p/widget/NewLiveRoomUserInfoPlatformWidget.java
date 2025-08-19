package com.bytedance.android.live.room.navi.userinfo_p.widget;

import X.C01KG;
import X.C1408300mdt;
import X.C1539405td;
import X.C1593260rSD;
import X.C1613730rzE;
import X.C1613760rzH;
import X.C1613790rzK;
import X.C1613800rzL;
import X.C1621630sBy;
import X.C1625106Hu;
import X.C1689206ch;
import X.C1GQ6;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593270rSE;
import X.InterfaceC1613830rzO;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.navi.userinfo_p.utils.RoomUserInfoUtil;
import com.bytedance.android.live.room.navi.userinfo_p.widget.NewLiveRoomUserInfoPlatformWidget;
import com.bytedance.android.live.room.navi.userinfo_p.widget.UserInfoElementManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class NewLiveRoomUserInfoPlatformWidget extends MiddlewareRoomRecyclableWidget implements Observer<KVData>, InterfaceC1593270rSE {
    public UserInfoElementManager a;
    public Boolean b = Boolean.FALSE;
    public final CompositeDisposable c = new CompositeDisposable();
    public ViewGroup d;
    public View e;
    public ValueAnimator f;

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a126";
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "LiveRoomUserInfoPlatformWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 26;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.b;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (RoomUserInfoUtil.LIZLLL(this.dataCenter)) {
            return R.layout.__res_0x7f0d3f8e;
        }
        return R.layout.__res_0x7f0d3f92;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (!isInitialized()) {
            UserInfoElementManager userInfoElementManager = this.a;
            if (userInfoElementManager != null) {
                userInfoElementManager.LIZ();
            }
            this.a = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (LiveAccessibilityHelper.LJIIIZ(this.context)) {
            LiveAccessibilityHelper.LJIILIIL(this.e);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c.clear();
        this.b = Boolean.FALSE;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        UserInfoElementManager userInfoElementManager = this.a;
        if (userInfoElementManager != null) {
            userInfoElementManager.LJII();
        }
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (C1613800rzL.LIZ.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(200L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            duration.start();
            return duration;
        }
        return null;
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.b = bool;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        View view2 = this.contentView;
        if (view2 != null && (i == 8 || i == 16)) {
            view2.setVisibility(8);
        }
        C1613760rzH c1613760rzH = C1613790rzK.LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LIZJ && (view = this.contentView) != null && i == 2 && 2 != view.getLayerType()) {
            this.contentView.setLayerType(2, null);
            ALogger.i("ttlive_widget", "LiveRoomUserInfoWidget Set LAYER_TYPE_HARDWARE");
        }
    }

    public final void onEvent(C1625106Hu c1625106Hu) {
        if (!isScreenPortrait() && this.contentView != null) {
            this.containerView.setClipChildren(false);
            this.containerView.setClipToPadding(false);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                Boolean bool = Boolean.FALSE;
                if (!Intrinsics.areEqual(dataCenter.get("data_longer_video_within_live_type", (String) bool), bool)) {
                    return;
                }
            }
            UIUtils.updateLayoutMargin(this.contentView, C1621630sBy.LIZJ(2.0f), -3, -3, -3);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        View view2 = this.contentView;
        if (view2 != null && (i == 8 || i == 16)) {
            view2.setVisibility(0);
        }
        C1613760rzH c1613760rzH = C1613790rzK.LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LIZJ && (view = this.contentView) != null && i == 2 && 2 == view.getLayerType()) {
            this.contentView.setLayerType(0, null);
            ALogger.i("ttlive_widget", "LiveRoomUserInfoWidget Set LAYER_TYPE_NONE");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup;
        UserInfoElementManager userInfoElementManager = new UserInfoElementManager(this);
        userInfoElementManager.LJFF();
        this.a = userInfoElementManager;
        View view = this.contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_5_res_0x7f0a2cdc);
        } else {
            viewGroup = null;
        }
        this.d = viewGroup;
        View view2 = this.contentView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kjk);
        }
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.amf);
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 294674590) {
                if (iHashCode != 1060055221 || !key.equals("data_keyboard_status")) {
                    return;
                }
            } else if (!key.equals("data_keyboard_status_douyin")) {
                return;
            }
            Boolean bool = (Boolean) kVData.getData();
            if (bool == null) {
                return;
            }
            boolean zBooleanValue = bool.booleanValue();
            ViewGroup viewGroup = this.containerView;
            if (zBooleanValue) {
                i = 8;
            } else {
                i = 0;
            }
            UIUtils.setViewVisibility(viewGroup, i);
        }
    }

    public final void onEvent(C01KG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.contentView;
        if (view != null && this.d != null) {
            int width = view.getWidth();
            ViewGroup viewGroup = this.d;
            Intrinsics.checkNotNull(viewGroup);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, width - viewGroup.getWidth());
            this.f = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(300L);
            }
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.addUpdateListener(new AUListenerS191S0100000_3(this, 7));
            }
            ValueAnimator valueAnimator2 = this.f;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.06Mu
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = this.a.contentView;
                        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                            layoutParams.width = -2;
                        }
                        View view3 = this.a.contentView;
                        if (view3 != null) {
                            view3.requestLayout();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = this.a.contentView;
                        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                            layoutParams.width = -2;
                        }
                        View view3 = this.a.contentView;
                        if (view3 != null) {
                            view3.requestLayout();
                        }
                    }
                });
            }
            ValueAnimator valueAnimator3 = this.f;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
        }
    }

    public final void onEvent(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        View view;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, this.dataCenter);
        int i = 0;
        if ((interfaceC1613830rzOLIZJ == null || interfaceC1613830rzOLIZJ.isInVrLandscape(this.dataCenter)) && (view = this.contentView) != null) {
            if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View view;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epLb;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF;
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtOb;
        UserInfoElementManager userInfoElementManager = this.a;
        if (userInfoElementManager != null) {
            userInfoElementManager.LJI();
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observeForever("data_keyboard_status", this);
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        if ((!isScreenPortrait()) && (interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.dataCenter)) != null && (interfaceC1162204ZtOb = interfaceC1591810rPsLJFF.Ob()) != null) {
            onEvent(interfaceC1162204ZtOb.getValue());
            ((InterfaceC918970Zue) interfaceC1162204ZtOb.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new NewLiveRoomUserInfoPlatformWidget$initEvents$1$1(this), 92));
        }
        if (C1408300mdt.LIZ.getValue().booleanValue()) {
            Ig(C01KG.class, new NewLiveRoomUserInfoPlatformWidget$initEvents$2(this));
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, this.dataCenter);
        int i = 0;
        if (interfaceC1613830rzOLIZJ != null && interfaceC1613830rzOLIZJ.isInVrLandscape(this.dataCenter)) {
            Ig(VrLandscapeEnterImmersedMode.class, new NewLiveRoomUserInfoPlatformWidget$initEvents$3(this));
        }
        if (C1539405td.LIZ.getValue().booleanValue()) {
            C1GQ6 c1gq6 = new C1GQ6() { // from class: X.0rzC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NewLiveRoomUserInfoPlatformWidget newLiveRoomUserInfoPlatformWidget = this.c;
                    UserInfoElementManager userInfoElementManager2 = newLiveRoomUserInfoPlatformWidget.a;
                    if (userInfoElementManager2 != null) {
                        userInfoElementManager2.LJIIIIZZ();
                    }
                    newLiveRoomUserInfoPlatformWidget.runWithRoomEntered(new C1613730rzE(newLiveRoomUserInfoPlatformWidget));
                    LIZIZ(true);
                }

                {
                    super("live_room_user_info_widget");
                }
            };
            InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, this.dataCenter);
            if (interfaceC1591810rPsLJFF2 != null && (interfaceC1702406epLb = interfaceC1591810rPsLJFF2.Lb()) != null) {
                interfaceC1702406epLb.LIZ(new ALambdaS505S0200000_32(c1gq6, this, 22));
            }
        } else {
            UserInfoElementManager userInfoElementManager2 = this.a;
            if (userInfoElementManager2 != null) {
                userInfoElementManager2.LJIIIIZZ();
            }
            runWithRoomEntered(new C1613730rzE(this));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomUserInfoPlatformWidget = ");
        sb.append(System.currentTimeMillis());
        ALogger.d("NewLiveRoomUserInfoPlatformWidget", StringBuilderCache.release(sb));
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ2 = C1689206ch.LIZJ(0L, this.dataCenter);
        if (interfaceC1613830rzOLIZJ2 != null && interfaceC1613830rzOLIZJ2.isInVrLandscape(this.dataCenter) && (view = this.contentView) != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJFF3 = C1689206ch.LJFF(0L, this.dataCenter);
            if (interfaceC1591810rPsLJFF3 != null && (interfaceC1162204ZtI5 = interfaceC1591810rPsLJFF3.i5()) != null && interfaceC1162204ZtI5.getValue().booleanValue()) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public final <T> void Ig(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) function1, 92)), this.c);
    }
}
