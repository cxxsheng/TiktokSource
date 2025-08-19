package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1128204Mr;
import X.C06HH;
import X.C078W;
import X.C07NN;
import X.C0XNL;
import X.C1481430oXq;
import X.C1641006Nx;
import X.C1673506aA;
import X.C1713006gX;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1785106sA;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.CastOttPermission;
import com.bytedance.android.livesdkapi.depend.model.live.CastScreenData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ToolbarGameCastBehaviorForByteCast implements C078W, OnMessageListener {
    public final View.OnClickListener a;
    public DataCenter b;
    public final CompositeDisposable c = new CompositeDisposable();
    public IMessageManager d;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public ToolbarGameCastBehaviorForByteCast(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarGameCastBehaviorForByteCast.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        DataCenter dataCenter;
        if (iMessage != null && (iMessage instanceof C1481430oXq) && (dataCenter = this.b) != null) {
            dataCenter.lambda$put$1("live_cast_screen_remind_notice_type", Integer.valueOf(((C1481430oXq) iMessage).b));
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c.clear();
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        C1641006Nx c1641006NxLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = dataCenter;
        view.getContext();
        DataCenter dataCenter2 = this.b;
        IMessageManager iMessageManager = null;
        if (dataCenter2 != null) {
            iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null);
        }
        this.d = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        if (LiveByteCastUIHelper.LIZ(dataCenter)) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(0.6f);
        }
        Lazy lazy = LiveByteCastUIEventHelper.LIZ;
        LiveByteCastUIEventHelper.LJ("castsdk_mobile_screen_cast_show", dataCenter, new JSONObject());
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk12 = c1641006NxLIZIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk12.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(dataCenter, BuildConfig.VERSION_CODE), 92))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
        if (!LiveByteCastUIHelper.LJIIJJI(dataCenter) && (c1641006NxLIZ = C06HH.LIZ()) != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            C1673506aA.LIZLLL().LJ(ToolbarButton.GAME_CAST_SCREEN.extended());
        }
        LiveByteCastManager.LJ(dataCenter);
    }

    public static void LIZ(ToolbarGameCastBehaviorForByteCast toolbarGameCastBehaviorForByteCast, View view) throws JSONException {
        boolean z;
        LiveCastLiveScreenMode liveCastLiveScreenModeLIZJ;
        String str;
        DataCenter dataCenter;
        String tips;
        Room room;
        CastScreenData castScreenData;
        CastOttPermission permission;
        Room room2;
        Integer num;
        ListenLiveStatus listenLiveStatus;
        InterfaceC1785106sA interfaceC1785106sA;
        DataCenter dataCenter2 = toolbarGameCastBehaviorForByteCast.b;
        if (dataCenter2 == null) {
            z = false;
        } else {
            z = !C07NN.LIZLLL(dataCenter2).hg(PaidInteractEntry.CONTROL_ENTRY_CASTSCREEN);
        }
        String simpleName = null;
        if (!z) {
            WeakReference<InterfaceC1785106sA> weakReference = LiveByteCastUIManager.LJ;
            if (weakReference != null && (interfaceC1785106sA = weakReference.get()) != null) {
                liveCastLiveScreenModeLIZJ = interfaceC1785106sA.LIZJ();
            } else {
                liveCastLiveScreenModeLIZJ = null;
            }
            if (liveCastLiveScreenModeLIZJ == LiveCastLiveScreenMode.FULL_SCREEN) {
                str = "click_cast_landscape_control";
            } else {
                str = "click_cast_portrait_more";
            }
            LiveByteCastUIManager.LJIIIZ = str;
            LiveByteCastUIManager.LJ(toolbarGameCastBehaviorForByteCast.b);
            Lazy lazy = LiveByteCastUIEventHelper.LIZ;
            DataCenter dataCenter3 = toolbarGameCastBehaviorForByteCast.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_cast", LiveByteCastUIHelper.LIZ(dataCenter3) ? 1 : 0);
            LiveByteCastUIEventHelper.LJ("castsdk_mobile_screen_cast_click", dataCenter3, jSONObject);
            DataCenter dataCenter4 = toolbarGameCastBehaviorForByteCast.b;
            if (dataCenter4 != null && (listenLiveStatus = (ListenLiveStatus) dataCenter4.get("cmd_change_listen_live_status")) != null && listenLiveStatus.isOpen()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a06c);
            } else if (C1713006gX.LIZLLL().LJ().isRecording()) {
                ToastUtil.centerToast(R.string.__res_0x7f11acfd);
                LiveByteCastUIEventHelper.LIZLLL(toolbarGameCastBehaviorForByteCast.b, "recording");
            } else {
                DataCenter dataCenter5 = toolbarGameCastBehaviorForByteCast.b;
                if ((dataCenter5 != null && (num = (Integer) dataCenter5.get("live_cast_screen_remind_notice_type", (String) 0)) != null && num.intValue() == 2) || ((dataCenter = toolbarGameCastBehaviorForByteCast.b) != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && room2.getMosaicStatus() == 1)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a034);
                } else if (!LiveByteCastUIHelper.LIZ(toolbarGameCastBehaviorForByteCast.b)) {
                    DataCenter dataCenter6 = toolbarGameCastBehaviorForByteCast.b;
                    if (dataCenter6 == null || (room = DataCenterExtensionsKt.room(dataCenter6)) == null || (castScreenData = room.castScreen) == null || (permission = castScreenData.getPermission()) == null || (tips = permission.getTips()) == null) {
                        tips = "当前直播暂不支持投屏";
                    }
                    ToastUtil.centerToast(tips);
                    LiveByteCastUIEventHelper.LIZLLL(toolbarGameCastBehaviorForByteCast.b, "disable");
                } else {
                    View.OnClickListener onClickListener = toolbarGameCastBehaviorForByteCast.a;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    DataCenter dataCenter7 = toolbarGameCastBehaviorForByteCast.b;
                    if (dataCenter7 != null) {
                        dataCenter7.lambda$put$1("live_cast_screen_connecting_pannel_change", "toolbar_cast_click");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarGameCastBehaviorForByteCast.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.ToolbarGameCastBehaviorForByteCast", "com_bytedance_android_livesdk_castscreen_views_bytecast_ToolbarGameCastBehaviorForByteCast_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
