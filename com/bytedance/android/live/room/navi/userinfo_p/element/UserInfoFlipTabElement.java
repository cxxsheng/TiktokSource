package com.bytedance.android.live.room.navi.userinfo_p.element;

import X.AbstractC1612000rwR;
import X.AbstractC1612110rwc;
import X.C1485210odw;
import X.C1612020rwT;
import X.C1612100rwb;
import X.C1612510rxG;
import X.C1613070ryA;
import X.C1617406Ev;
import X.C1624606Hp;
import X.C1624806Hr;
import X.InterfaceC1612240rwp;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS119S0100000_32;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoFlipTabElement;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class UserInfoFlipTabElement extends AbstractC1612110rwc {
    public final ViewGroup d;
    public final ViewGroup e;
    public C1612510rxG f;
    public TextView g;
    public TextView h;
    public IMiddlewareUserCenter i;
    public ValueAnimator j;
    public final CompositeDisposable k;
    public C1613070ryA l;

    /* renamed from: m, reason: collision with root package name */
    public LivePopupWindow f6164m;
    public final int n;

    @Override // X.AbstractC1612110rwc
    public final void LJ() {
        this.l = null;
    }

    @Override // X.AbstractC1612110rwc
    public final String LJFF() {
        return "UserInfoFlipTabElement";
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIZ() {
        super.LJIIIZ();
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        LivePopupWindow livePopupWindow = this.f6164m;
        if (livePopupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(livePopupWindow);
        }
        this.k.clear();
        C1613070ryA c1613070ryA = this.l;
        if (c1613070ryA != null) {
            c1613070ryA.LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0rxG] */
    @Override // X.AbstractC1612110rwc
    public final void LJII() {
        C1612510rxG c1612510rxG;
        IRoom iRoomLIZIZ;
        IBaseUser owner;
        IFollowInfo followInfo;
        super.LJII();
        final InterfaceC1612240rwp interfaceC1612240rwp = this.a;
        this.f = new AbstractC1612000rwR(interfaceC1612240rwp) { // from class: X.0rxG
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1612240rwp);
                Intrinsics.checkNotNullParameter(interfaceC1612240rwp, "userInfoAbility");
            }
        };
        this.i = (IMiddlewareUserCenter) getDataCenter().get("data_user_center", (String) null);
        C1612510rxG c1612510rxG2 = this.f;
        if (c1612510rxG2 != null && (iRoomLIZIZ = c1612510rxG2.LIZIZ()) != null && (owner = iRoomLIZIZ.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            followInfo.getFollowerCount();
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            InterfaceC1612240rwp interfaceC1612240rwp2 = this.a;
            this.l = new C1613070ryA(interfaceC1612240rwp2.getContext(), interfaceC1612240rwp2.getDataCenter(), interfaceC1612240rwp2.getRoomContext(), viewGroup);
        }
        IRoom room = getRoom();
        if (room != null && (c1612510rxG = this.f) != null) {
            int iLIZ = C1612100rwb.LIZ(room.getAnchorTabType(), c1612510rxG.a.getDataCenter());
            C1613070ryA c1613070ryA = this.l;
            if (c1613070ryA != null) {
                c1613070ryA.LJ(iLIZ);
            }
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJI() {
        TextView textView;
        IMiddlewareUserCenter iMiddlewareUserCenter;
        String ownerUserIdString;
        Observable<C1485210odw> observableSubscribeOn;
        Observable<C1485210odw> observableObserveOn;
        Disposable disposableSubscribe;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.e;
        TextView textView2 = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._6t_res_0x7f0a0574);
        } else {
            textView = null;
        }
        this.g = textView;
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._6s_res_0x7f0a0573);
        }
        this.h = textView2;
        if (C1617406Ev.LIZ.getValue().booleanValue() && this.a.isAnchor() && !DataCenterMiddlewareExKt.LIZ(this.a.getDataCenter())) {
            ViewGroup viewGroup3 = this.d;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new ViewOnClickListenerC1274604s1(AFLambdaS355S0000000_3.get$arr$(56), 1000L));
            }
            C1624606Hp value = C1624806Hr.LIZ.getValue();
            if (value != null && !value.LIZ() && value.LIZJ()) {
                final SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.a.getContext());
                if (!sharedPrefHelperLIZIZ.LJ("live.pred.PREF_ANCHOR_BIZ_PABEL_POPUP", false) && this.a.isViewValid()) {
                    ViewGroup viewGroup4 = this.d;
                    if (viewGroup4 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup4, new Runnable() { // from class: X.0rwf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                if (this.a.a.getContext() == null) {
                                    return;
                                }
                                SharedPrefHelper sharedPrefHelper = sharedPrefHelperLIZIZ;
                                sharedPrefHelper.LJIIIZ(Boolean.TRUE, "live.pred.PREF_ANCHOR_BIZ_PABEL_POPUP");
                                sharedPrefHelper.LIZ();
                                this.a.f6164m = new LivePopupWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.a.getContext()), R.layout.__res_0x7f0d37a6, null, false), C1621630sBy.LIZJ(141.0f), C1621630sBy.LIZJ(42.0f), true);
                                UserInfoFlipTabElement userInfoFlipTabElement = this.a;
                                LivePopupWindow livePopupWindow = userInfoFlipTabElement.f6164m;
                                if (livePopupWindow != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(livePopupWindow, userInfoFlipTabElement.d, -((int) (userInfoFlipTabElement.n * 0.5d)), 0, 3);
                                }
                                UserInfoFlipTabElement userInfoFlipTabElement2 = this.a;
                                String ownerUserIdString2 = DataCenterMiddlewareExKt.middlewareRoom(userInfoFlipTabElement2.getDataCenter()).getOwnerUserIdString();
                                ownerUserIdString2.toString();
                                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_live_realtime_widget_guidance_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", DataCenterMiddlewareExKt.middlewareRoom(userInfoFlipTabElement2.getDataCenter()).getIdStr()), TuplesKt.to("anchor_id", ownerUserIdString2)), new Object[0]);
                            }
                        }, 15000L);
                    }
                    ViewGroup viewGroup5 = this.d;
                    if (viewGroup5 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup5, new Runnable() { // from class: X.0rwu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePopupWindow livePopupWindow;
                                if (this.a.a.isViewValid() && (livePopupWindow = this.a.f6164m) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(livePopupWindow);
                                }
                            }
                        }, 22000L);
                    }
                }
            }
        }
        ViewGroup viewGroup6 = this.d;
        if (viewGroup6 != null && (layoutParams = viewGroup6.getLayoutParams()) != null) {
            layoutParams.width = this.n;
            ViewGroup viewGroup7 = this.d;
            if (viewGroup7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, layoutParams);
            }
        }
        if (!isAnchor() && (iMiddlewareUserCenter = this.i) != null) {
            IRoom room = getRoom();
            if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            Observable<C1485210odw> observableFollowStateChanged = iMiddlewareUserCenter.followStateChanged(ownerUserIdString);
            if (observableFollowStateChanged != null && (observableSubscribeOn = observableFollowStateChanged.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32(this, 78), RxUtil.LIZIZ)) != null) {
                this.k.add(disposableSubscribe);
            }
        }
        LJIIJJI(LIZ().ng0().Zk1().onEvent(), new ALambdaS916S0100000_32(this, 81));
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIJ(IRoom iRoom) {
        super.LJIIJ(iRoom);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoFlipTabElement(C1612020rwT userInfoAbility, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        this.d = viewGroup;
        this.e = viewGroup2;
        this.k = new CompositeDisposable();
        this.n = UtilityKotlinExtentionsKt.LJIIJ(66);
    }
}
