package com.bytedance.android.live.room.navi.userinfo_p.element;

import X.AbstractC1609490rsO;
import X.AbstractC1612110rwc;
import X.AbstractC1612520rxH;
import X.C1485210odw;
import X.C1609510rsQ;
import X.C1612020rwT;
import X.C1612040rwV;
import X.C1617406Ev;
import X.C1621630sBy;
import X.C1624606Hp;
import X.C1624806Hr;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS119S0100000_32;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoMiddleElement;
import com.bytedance.android.live.room.navi.userinfo_p.presenter.UserInfoTabPresenter;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.EnterpriseVerifyTagHelper;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class UserInfoMiddleElement extends AbstractC1612110rwc implements Observer<KVData> {
    public final ViewGroup d;
    public final ViewGroup e;
    public final TextView f;
    public final String g;
    public boolean h;
    public IMiddlewareUserCenter i;
    public Disposable j;
    public C1612040rwV k;
    public UserInfoTabPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f6165m;
    public TextView n;
    public TextView o;
    public final CompositeDisposable p;
    public LivePopupWindow q;

    @Override // X.AbstractC1612110rwc
    public final void LJ() {
    }

    @Override // X.AbstractC1612110rwc
    public final String LJFF() {
        return this.g;
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        UserInfoTabPresenter userInfoTabPresenter = this.l;
        if (userInfoTabPresenter != null) {
            AbstractC1612520rxH<?> abstractC1612520rxH = userInfoTabPresenter.p;
            if (abstractC1612520rxH != null) {
                abstractC1612520rxH.LIZIZ();
            }
            userInfoTabPresenter.p = null;
        }
        UserInfoTabPresenter userInfoTabPresenter2 = this.l;
        if (userInfoTabPresenter2 != null) {
            AbstractC1609490rsO abstractC1609490rsO = userInfoTabPresenter2.o;
            if (abstractC1609490rsO != null) {
                abstractC1609490rsO.LIZJ();
            }
            userInfoTabPresenter2.o = null;
        }
        this.p.clear();
        ValueAnimator valueAnimator = this.f6165m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f6165m = null;
        this.d.setVisibility(0);
        this.d.setAlpha(1.0f);
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        C1612040rwV c1612040rwV = this.k;
        if (c1612040rwV != null) {
            c1612040rwV.LJ();
        }
        UserInfoTabPresenter userInfoTabPresenter3 = this.l;
        if (userInfoTabPresenter3 != null) {
            userInfoTabPresenter3.LJ();
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJI() {
        IMessageManager iMessageManager;
        TextView textView;
        super.LJI();
        C1612040rwV c1612040rwV = new C1612040rwV(this.a, this.d);
        if (c1612040rwV.LIZLLL() && EnterpriseVerifyTagHelper.INSTANCE.showTag()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1612040rwV.f, R.id.user_name);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1612040rwV.f, R.id._32q_res_0x7f0ac2e3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
            c1612040rwV.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1612040rwV.f, R.id._32m_res_0x7f0ac2df);
            c1612040rwV.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1612040rwV.f, R.id._33e_res_0x7f0ac2ff);
        } else {
            c1612040rwV.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1612040rwV.f, R.id.user_name);
        }
        if (UIUtils.getScreenWidth(c1612040rwV.a.getContext()) < c1612040rwV.j && (textView = c1612040rwV.g) != null) {
            textView.setMaxWidth(c1612040rwV.k);
        }
        if (EnterpriseVerifyTagHelper.INSTANCE.showTag()) {
            TextView textView2 = c1612040rwV.g;
            if (textView2 != null) {
                textView2.setMinWidth(C1621630sBy.LIZJ(26.0f));
            }
        } else {
            TextView textView3 = c1612040rwV.g;
            if (textView3 != null) {
                textView3.setMinWidth(c1612040rwV.l);
            }
        }
        this.k = c1612040rwV;
        UserInfoTabPresenter userInfoTabPresenter = new UserInfoTabPresenter(this.a, this.d, this.f);
        IMessageManager iMessageManager2 = userInfoTabPresenter.c;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.UPDATE_FAN_TICKET_MESSAGE.getIntType(), userInfoTabPresenter);
        }
        if (C1609510rsQ.LIZ.getValue().booleanValue() && (iMessageManager = userInfoTabPresenter.c) != null) {
            iMessageManager.addMessageListener(MessageType.LIKE_MESSAGE.getIntType(), userInfoTabPresenter);
        }
        userInfoTabPresenter.f6168m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id.i50);
        userInfoTabPresenter.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id._0il_res_0x7f0aacc1);
        userInfoTabPresenter.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id._0ik_res_0x7f0aacc0);
        userInfoTabPresenter.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id._0im_res_0x7f0aacc2);
        userInfoTabPresenter.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id._0ij_res_0x7f0aacbf);
        userInfoTabPresenter.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(userInfoTabPresenter.f, R.id.h_z_res_0x7f0a3987);
        this.l = userInfoTabPresenter;
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id._6t_res_0x7f0a0574);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id._6s_res_0x7f0a0573);
        if (C1617406Ev.LIZ.getValue().booleanValue() && this.a.isAnchor() && !DataCenterMiddlewareExKt.LIZ(this.a.getDataCenter())) {
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ViewOnClickListenerC1274604s1(AFLambdaS355S0000000_3.get$arr$(57), 1000L));
            }
            C1624606Hp value = C1624806Hr.LIZ.getValue();
            if (value != null && !value.LIZ() && value.LIZJ()) {
                final SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.a.getContext());
                if (!sharedPrefHelperLIZIZ.LJ("live.pred.PREF_ANCHOR_BIZ_PABEL_POPUP", false) && this.a.isViewValid()) {
                    ViewGroup viewGroup2 = this.d;
                    if (viewGroup2 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0rwe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                if (this.a.a.getContext() == null) {
                                    return;
                                }
                                SharedPrefHelper sharedPrefHelper = sharedPrefHelperLIZIZ;
                                sharedPrefHelper.LJIIIZ(Boolean.TRUE, "live.pred.PREF_ANCHOR_BIZ_PABEL_POPUP");
                                sharedPrefHelper.LIZ();
                                this.a.q = new LivePopupWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.a.getContext()), R.layout.__res_0x7f0d37a6, null, false), C1621630sBy.LIZJ(141.0f), C1621630sBy.LIZJ(42.0f), true);
                                UserInfoMiddleElement userInfoMiddleElement = this.a;
                                LivePopupWindow livePopupWindow = userInfoMiddleElement.q;
                                if (livePopupWindow != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(livePopupWindow, userInfoMiddleElement.d, -((int) (r6.getWidth() * 0.6d)), 0, 3);
                                }
                                UserInfoMiddleElement userInfoMiddleElement2 = this.a;
                                String ownerUserIdString = DataCenterMiddlewareExKt.middlewareRoom(userInfoMiddleElement2.getDataCenter()).getOwnerUserIdString();
                                ownerUserIdString.toString();
                                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_live_realtime_widget_guidance_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", DataCenterMiddlewareExKt.middlewareRoom(userInfoMiddleElement2.getDataCenter()).getIdStr()), TuplesKt.to("anchor_id", ownerUserIdString)), new Object[0]);
                            }
                        }, 15000L);
                    }
                    ViewGroup viewGroup3 = this.d;
                    if (viewGroup3 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup3, new Runnable() { // from class: X.0rwv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePopupWindow livePopupWindow;
                                if (this.a.a.isViewValid() && (livePopupWindow = this.a.q) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(livePopupWindow);
                                }
                            }
                        }, 22000L);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJII() {
        boolean z;
        IMiddlewareUserCenter iMiddlewareUserCenter;
        String ownerUserIdString;
        Observable<C1485210odw> observableSubscribeOn;
        Observable<C1485210odw> observableObserveOn;
        Disposable disposableSubscribe;
        super.LJII();
        if (!isAnchor() && isPortrait()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.i = (IMiddlewareUserCenter) getDataCenter().get("data_user_center");
        DataCenter dataCenter = this.a.getDataCenter();
        dataCenter.observe("data_xt_followed_change", this);
        dataCenter.observe("cmd_user_info_sub_title_anim", this);
        dataCenter.observe("data_top_left_label", this);
        if (!isAnchor() && (iMiddlewareUserCenter = this.i) != null) {
            IRoom room = getRoom();
            if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            Observable<C1485210odw> observableFollowStateChanged = iMiddlewareUserCenter.followStateChanged(ownerUserIdString);
            if (observableFollowStateChanged != null && (observableSubscribeOn = observableFollowStateChanged.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32(this, 79), RxUtil.LIZIZ)) != null) {
                this.p.add(disposableSubscribe);
            }
        }
        ElementMiddleVM elementMiddleVMNg0 = LIZ().ng0();
        LJIIJJI(elementMiddleVMNg0.bl1().onValueChanged(), new ALambdaS916S0100000_32(this, 82));
        LJIIJJI(elementMiddleVMNg0.al1().onValueChanged(), new ALambdaS916S0100000_32(this, 83));
        C951570alE c951570alE = elementMiddleVMNg0.c;
        KProperty<?>[] kPropertyArr = ElementMiddleVM.n;
        LJIIJJI(((InterfaceC1616790s4A) c951570alE.LIZ(elementMiddleVMNg0, kPropertyArr[1])).onEvent(), new ALambdaS916S0100000_32(this, 84));
        LJIIJJI(((InterfaceC1616790s4A) elementMiddleVMNg0.d.LIZ(elementMiddleVMNg0, kPropertyArr[2])).onEvent(), new ALambdaS916S0100000_32(this, 85));
        LJIIJJI(((InterfaceC1162704Zy) elementMiddleVMNg0.l.LIZ(elementMiddleVMNg0, kPropertyArr[10])).onValueChanged(), new ALambdaS916S0100000_32(this, 86));
        LJIIJJI(((InterfaceC1162204Zt) elementMiddleVMNg0.b.LIZ(elementMiddleVMNg0, kPropertyArr[0])).onValueChanged(), new ALambdaS916S0100000_32(this, 87));
        LJIIJJI(((InterfaceC1616790s4A) elementMiddleVMNg0.e.LIZ(elementMiddleVMNg0, kPropertyArr[3])).onEvent(), new ALambdaS916S0100000_32(this, 88));
        LJIIJJI(elementMiddleVMNg0.Zk1().onEvent(), new ALambdaS916S0100000_32(this, 89));
        Disposable disposableSubscribe2 = ((InterfaceC1162704Zy) elementMiddleVMNg0.j.LIZ(elementMiddleVMNg0, kPropertyArr[8])).onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 90), 77), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(93), 77));
        if (disposableSubscribe2 != null) {
            this.p.add(disposableSubscribe2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0181  */
    @Override // X.AbstractC1612110rwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoMiddleElement.LJIIIZ():void");
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIJ(IRoom iRoom) {
        super.LJIIJ(iRoom);
        C1612040rwV c1612040rwV = this.k;
        if (c1612040rwV != null) {
            c1612040rwV.LJIIIIZZ(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3 A[Catch: JSONException -> 0x0180, TryCatch #0 {JSONException -> 0x0180, blocks: (B:32:0x008a, B:34:0x00a1, B:36:0x00af, B:37:0x00b8, B:39:0x00c6, B:41:0x00cc, B:43:0x00d2, B:48:0x00e3, B:58:0x0124, B:60:0x0128, B:62:0x012c, B:63:0x012f, B:64:0x0131, B:66:0x0135, B:68:0x0139, B:69:0x013c, B:70:0x013e, B:72:0x0142, B:44:0x00d7, B:46:0x00dd, B:49:0x00ec, B:51:0x00f8, B:52:0x0104, B:54:0x010a, B:55:0x010d, B:57:0x0113), top: B:93:0x008a }] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoMiddleElement.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoMiddleElement(C1612020rwT userInfoAbility, ViewGroup mUserNameLayout, ViewGroup mAddTicketLayout, TextView mNameAreaTempAnimSubTitleView) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mUserNameLayout, "mUserNameLayout");
        Intrinsics.checkNotNullParameter(mAddTicketLayout, "mAddTicketLayout");
        Intrinsics.checkNotNullParameter(mNameAreaTempAnimSubTitleView, "mNameAreaTempAnimSubTitleView");
        this.d = mUserNameLayout;
        this.e = mAddTicketLayout;
        this.f = mNameAreaTempAnimSubTitleView;
        this.g = "UserInfoMiddleElement";
        this.p = new CompositeDisposable();
    }
}
