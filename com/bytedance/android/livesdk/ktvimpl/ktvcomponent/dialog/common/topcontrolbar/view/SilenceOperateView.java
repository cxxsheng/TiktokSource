package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view;

import X.C0CB2;
import X.C0PSA;
import X.C0PZH;
import X.C0XNL;
import X.C1608610rqy;
import X.C304530Bpw;
import X.C307660Buz;
import X.C309360Bxj;
import X.InterfaceC1702406ep;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S1100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SilenceOperateView extends C0PSA {
    public long f;
    public final long g;
    public final CompositeDisposable h;

    @Override // X.C0PSA, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.C0PSA, X.C0PSB
    public final void onRelease() {
        this.h.clear();
    }

    public static boolean LJIIJJI() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && iInteractService != null) {
            return iInteractService.isLinkerUserUnSilence(currentUser);
        }
        return false;
    }

    @Override // X.C0PSB
    public final void LIZLLL(MusicOperateType musicOperateType) {
        String str;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f < this.g) {
            return;
        }
        this.f = jCurrentTimeMillis;
        final boolean zLJIIJJI = LJIIJJI();
        if (zLJIIJJI) {
            str = "mute";
        } else {
            str = "cancel_mute";
        }
        C304530Bpw.LIZ(str);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSelfSilenceStatus(zLJIIJJI, new C0CB2() { // from class: X.0PRs
                @Override // X.C0CB2
                public final void onError(Throwable th) {
                }

                @Override // X.C0CB2
                public final void onSuccess() {
                    if (zLJIIJJI) {
                        HSImageView musicOperateIv = this.getMusicOperateIv();
                        if (musicOperateIv != null) {
                            musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f0871bb);
                            return;
                        }
                        return;
                    }
                    HSImageView musicOperateIv2 = this.getMusicOperateIv();
                    if (musicOperateIv2 == null) {
                        return;
                    }
                    musicOperateIv2.setBackgroundResource(R.drawable.__res_0x7f087237);
                }
            });
        }
    }

    @Override // X.C0PSA, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.SilenceOperateView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_SilenceOperateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0PSA
    public final void LJII(MusicOperateType musicOperateType) {
        C0PZH value;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<C1608610rqy<IRoomLinkMicSyncData>> observable;
        Observable<C1608610rqy<IRoomLinkMicSyncData>> observableDistinctUntilChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        UtilityKotlinExtentionsKt.LJI(this);
        if (LJIIJJI()) {
            HSImageView musicOperateIv = getMusicOperateIv();
            if (musicOperateIv != null) {
                musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f087237);
            }
        } else {
            HSImageView musicOperateIv2 = getMusicOperateIv();
            if (musicOperateIv2 != null) {
                musicOperateIv2.setBackgroundResource(R.drawable.__res_0x7f0871bb);
            }
        }
        String strLIZJ = C307660Buz.LIZJ();
        InterfaceC1702406ep<C0PZH> interfaceC1702406epLJIILL = C309360Bxj.LJFF().LJIILL();
        if (interfaceC1702406epLJIILL != null && (value = interfaceC1702406epLJIILL.getValue()) != null && (wRDSSettingItemAl1 = value.al1()) != null && (observable = wRDSSettingItemAl1.LJFF) != null && (observableDistinctUntilChanged = observable.distinctUntilChanged()) != null && (disposableSubscribe = observableDistinctUntilChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(strLIZJ, this, 6), 229))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SilenceOperateView(MusicOperateType musicOperateType, Context context) {
        super(musicOperateType, context);
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 2000L;
        this.h = new CompositeDisposable();
    }
}
