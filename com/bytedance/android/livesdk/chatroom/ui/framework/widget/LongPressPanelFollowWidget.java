package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C1153904Wo;
import X.C1478810oTc;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1545505uc;
import X.C1572805z1;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1686006cB;
import X.C635910OqA;
import X.InterfaceC1485280oe3;
import X.InterfaceC1540405tn;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.LongPressPanelFollowWidget;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS35S0210000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LongPressPanelFollowWidget extends MiddlewareRoomWidget {
    public static final List<String> b = CollectionsKt__CollectionsKt.mutableListOf("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1545505uc.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 268));
    }

    public final void Ig() throws JSONException {
        ILiveDouPlusService iLiveDouPlusService;
        String idStr;
        long id;
        Room room;
        Room room2;
        User owner;
        JSONObject jSONObject = new JSONObject();
        try {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter == null || (room2 = DataCenterExtensionsKt.room(dataCenter)) == null || (owner = room2.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                idStr = "";
            }
            jSONObject.put("anchor_id", idStr);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            jSONObject.put("room_id", String.valueOf(id));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.LongPressPanelFollowWidget", "onFollowComplete", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
        if (DouPlusUtil.LIZLLL(this.dataCenter)) {
            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            if (iLiveDouPlusService2 != null) {
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll(DouPlusUtil.LJFF(this.dataCenter));
                iLiveDouPlusService2.logEvent(true, "live_ad", "follow", extraObtain.map());
            }
            LiveAdTrackUtil.trackAutoEnterAdClickEvent(this.dataCenter, jSONObject);
        }
        if (DouPlusUtil.LIZJ(this.dataCenter) && (iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)) != null) {
            Mob.Extra extraObtain2 = Mob.Extra.obtain();
            extraObtain2.putAdExtra(jSONObject);
            extraObtain2.putAll(DouPlusUtil.LJ(this.dataCenter));
            iLiveDouPlusService.logEvent(true, "live_ad", "follow", extraObtain2.map());
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a154);
    }

    public final void Jg(Throwable th) {
        if ((th instanceof ApiServerException) && C1621630sBy.LJI() != null) {
            C1478810oTc.LIZIZ(C1621630sBy.LJI(), ((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a152);
        }
    }

    public final void onEvent(final C1545505uc c1545505uc) {
        boolean z;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Fragment fragment;
        FragmentActivity activity;
        if (c1545505uc != null && c1545505uc.LIZIZ != null) {
            int i = c1545505uc.LIZ;
            if (i != 0 && i != 1) {
                return;
            }
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
                Context context = getContext();
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
                builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
                builder.setFromType(0);
                this.a.add(((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS35S0210000_3(this, c1545505uc, z, 0), 269), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(364), 269)));
                return;
            }
            if (c1545505uc.LJ && C635910OqA.LIZIZ()) {
                int i2 = c1545505uc.LIZ;
                if (i2 == 0) {
                    Lazy lazy = DispatchLogUtil.LIZ;
                    DispatchLogUtil.LIZLLL(1, DispatchLogUtil.InstanceType.FOLLOW);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1686006cB.LIZ(context2, new IBaseCallbackSchemaHandler.SchemaCallback<String>() { // from class: X.05ua
                        @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                        public final void onComplete() throws JSONException {
                            this.LIZ.Ig();
                        }

                        @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                        public final void onFailure(Throwable th) {
                            this.LIZ.Jg(th);
                        }

                        @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                        public final void onSuccess(Integer num, String msg) throws JSONException {
                            Room room;
                            boolean z2;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            DataCenter dataCenter = this.LIZ.dataCenter;
                            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && room.getOwner() != null && this.LIZ.dataCenter != null) {
                                User owner = room.getOwner();
                                Intrinsics.checkNotNull(num);
                                owner.setFollowStatus(num.intValue());
                                DataCenter dataCenter2 = this.LIZ.dataCenter;
                                if (num.intValue() != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                dataCenter2.lambda$put$1("data_is_followed", Boolean.valueOf(z2));
                                if (num.intValue() != 0) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("anchor_id", room.getOwner().getIdStr());
                                        jSONObject.put("room_id", String.valueOf(room.getId()));
                                        jSONObject.put("follow_status", num.intValue());
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.LongPressPanelFollowWidget$invokeUserSchema$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
                                    if (DouPlusUtil.LIZJ(this.LIZ.dataCenter)) {
                                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                        if (iLiveDouPlusService != null) {
                                            Mob.Extra extraObtain = Mob.Extra.obtain();
                                            extraObtain.putAdExtra(jSONObject);
                                            extraObtain.putAll(DouPlusUtil.LJ(this.LIZ.dataCenter));
                                            iLiveDouPlusService.logEvent(true, "live_ad", "follow_success", extraObtain.map());
                                            return;
                                        }
                                        return;
                                    }
                                    if (DouPlusUtil.LIZLLL(this.LIZ.dataCenter)) {
                                        ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                        if (iLiveDouPlusService2 != null) {
                                            Mob.Extra extraObtain2 = Mob.Extra.obtain();
                                            extraObtain2.putAdExtra(jSONObject);
                                            extraObtain2.putAll(DouPlusUtil.LJFF(this.LIZ.dataCenter));
                                            iLiveDouPlusService2.logEvent(true, "live_ad", "follow_success", extraObtain2.map());
                                        }
                                        LiveAdTrackUtil.trackAutoEnterAdClickEvent(this.LIZ.dataCenter, jSONObject);
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                if (i2 != 1 || (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext())) == null || (fragment = interfaceC1540405tnLIZIZ.getFragment()) == null || (activity = fragment.getActivity()) == null) {
                    return;
                }
                C1153904Wo.LIZ(activity, "LiveActivity");
                Lazy lazy2 = DispatchLogUtil.LIZ;
                DispatchLogUtil.LIZLLL(1, DispatchLogUtil.InstanceType.UNFOLLOW);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1686006cB.LIZIZ(context3, new IBaseCallbackSchemaHandler.SchemaCallback<String>() { // from class: X.05uZ
                    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                    public final void onComplete() {
                    }

                    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                    public final void onFailure(Throwable th) {
                    }

                    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
                    public final void onSuccess(Integer num, String response) throws JSONException {
                        Room room;
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(response, "response");
                        DataCenter dataCenter = this.LIZ.dataCenter;
                        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                            boolean z2 = true;
                            if (DouPlusUtil.LIZLLL(this.LIZ.dataCenter)) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("anchor_id", room.getOwner().getIdStr());
                                    jSONObject.put("room_id", String.valueOf(room.getId()));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.LongPressPanelFollowWidget$invokeUserSchema$2", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                if (iLiveDouPlusService != null) {
                                    Mob.Extra extraObtain = Mob.Extra.obtain();
                                    extraObtain.putAdExtra(jSONObject);
                                    extraObtain.putAll(DouPlusUtil.LJFF(this.LIZ.dataCenter));
                                    iLiveDouPlusService.logEvent(true, "live_ad", "follow_cancel", extraObtain.map());
                                }
                            }
                            if (CollectionsKt___CollectionsKt.contains(LongPressPanelFollowWidget.b, c1545505uc.LIZJ)) {
                                RxBus.LIZJ().LIZ(new LiveEvent(38, c1545505uc.LIZIZ));
                            }
                            if (room.getOwner() != null) {
                                User owner = room.getOwner();
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                owner.setFollowStatus(iIntValue);
                                DataCenter dataCenter2 = this.LIZ.dataCenter;
                                if (num != null && num.intValue() == 0) {
                                    z2 = false;
                                }
                                dataCenter2.lambda$put$1("data_is_followed", Boolean.valueOf(z2));
                            }
                        }
                    }
                });
                return;
            }
            Kg(c1545505uc, z);
        }
    }

    public final void Kg(final C1545505uc c1545505uc, boolean z) {
        final Room room;
        FragmentActivity fragmentActivityIi;
        int i;
        if (c1545505uc == null || (room = c1545505uc.LIZIZ) == null) {
            return;
        }
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null) {
            fragmentActivityIi = interfaceC1540405tnLIZIZ.ii();
        } else {
            fragmentActivityIi = null;
        }
        if (z) {
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            FollowWithVerifyParams.BuilderForKt builderForKt = new FollowWithVerifyParams.BuilderForKt();
            builderForKt.setUserId(room.getOwnerUserIdString());
            FollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
            builderForKt2.setRequestId(room.getRequestId());
            builderForKt2.setEnterLiveSource("live_detail");
            builderForKt2.setFromLabel("live");
            builderForKt2.setRoomId(room.getId());
            builderForKt2.setRoomLabels(room.getLabels());
            FollowWithVerifyParams.BuilderForKt builderForKt3 = builderForKt2;
            builderForKt3.setActivity(fragmentActivityIi);
            builderForKt3.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.LONG_PRESS));
            interfaceC1485280oe3LJIIIIZZ.followWithRobotVerify(builderForKt3.build()).subscribe(new LiveEmptyObserver<C1485210odw>() { // from class: X.05uX
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onComplete() throws JSONException {
                    this.a.Ig();
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.Jg(e);
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.a.add(d);
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onNext(Object obj) throws JSONException {
                    boolean z2;
                    C1485210odw followPair = (C1485210odw) obj;
                    Intrinsics.checkNotNullParameter(followPair, "followPair");
                    if (room.getOwner() != null && this.a.dataCenter != null) {
                        room.getOwner().setFollowStatus(followPair.getFollowStatus());
                        DataCenter dataCenter = this.a.dataCenter;
                        if (followPair.getFollowStatus() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(z2));
                        if (followPair.getFollowStatus() != 0) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("anchor_id", room.getOwner().getIdStr());
                                jSONObject.put("room_id", String.valueOf(room.getId()));
                                jSONObject.put("follow_status", followPair.getFollowStatus());
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.LongPressPanelFollowWidget$optionsMenuFollow$1", "onex", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
                            if (DouPlusUtil.LIZJ(this.a.dataCenter)) {
                                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                if (iLiveDouPlusService != null) {
                                    Mob.Extra extraObtain = Mob.Extra.obtain();
                                    extraObtain.putAdExtra(jSONObject);
                                    extraObtain.putAll(DouPlusUtil.LJ(this.a.dataCenter));
                                    iLiveDouPlusService.logEvent(true, "live_ad", "follow_success", extraObtain.map());
                                    return;
                                }
                                return;
                            }
                            if (DouPlusUtil.LIZLLL(this.a.dataCenter)) {
                                ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                if (iLiveDouPlusService2 != null) {
                                    Mob.Extra extraObtain2 = Mob.Extra.obtain();
                                    extraObtain2.putAdExtra(jSONObject);
                                    extraObtain2.putAll(DouPlusUtil.LJFF(this.a.dataCenter));
                                    iLiveDouPlusService2.logEvent(true, "live_ad", "follow_success", extraObtain2.map());
                                }
                                LiveAdTrackUtil.trackAutoEnterAdClickEvent(this.a.dataCenter, jSONObject);
                            }
                        }
                    }
                }
            });
            return;
        }
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        UnFollowWithVerifyParams.BuilderForKt builderForKt4 = new UnFollowWithVerifyParams.BuilderForKt();
        builderForKt4.setUserId(room.getOwnerUserIdString());
        UnFollowWithVerifyParams.BuilderForKt builderForKt5 = builderForKt4;
        builderForKt5.setFromLabel("live");
        FollowInfo followInfo = room.getOwner().getFollowInfo();
        if (followInfo != null) {
            i = (int) followInfo.followStatus;
        } else {
            i = 0;
        }
        builderForKt5.setFollowStatus(i);
        builderForKt5.setRoomId(room.getId());
        UnFollowWithVerifyParams.BuilderForKt builderForKt6 = builderForKt5;
        builderForKt6.setPage("live_detail");
        builderForKt6.setScene("unfollow");
        builderForKt6.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.LONG_PRESS));
        builderForKt6.setActivity(fragmentActivityIi);
        interfaceC1485280oe3LJIIIIZZ2.unFollowWithRobotVerify(builderForKt6.build()).subscribe(new LiveEmptyObserver<C1485210odw>() { // from class: X.05uY
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.a.add(d);
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onNext(Object obj) throws JSONException {
                C1485210odw followPair = (C1485210odw) obj;
                Intrinsics.checkNotNullParameter(followPair, "followPair");
                boolean z2 = true;
                if (DouPlusUtil.LIZLLL(this.a.dataCenter)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("anchor_id", room.getOwner().getIdStr());
                        jSONObject.put("room_id", String.valueOf(room.getId()));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.LongPressPanelFollowWidget$optionsMenuFollow$2", "onex", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    if (iLiveDouPlusService != null) {
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.putAdExtra(jSONObject);
                        extraObtain.putAll(DouPlusUtil.LJFF(this.a.dataCenter));
                        iLiveDouPlusService.logEvent(true, "live_ad", "follow_cancel", extraObtain.map());
                    }
                }
                if (CollectionsKt___CollectionsKt.contains(LongPressPanelFollowWidget.b, c1545505uc.LIZJ)) {
                    RxBus.LIZJ().LIZ(new LiveEvent(38, c1545505uc.LIZIZ));
                }
                if (room.getOwner() != null && this.a.dataCenter != null) {
                    room.getOwner().setFollowStatus(followPair.getFollowStatus());
                    DataCenter dataCenter = this.a.dataCenter;
                    if (followPair.getFollowStatus() == 0) {
                        z2 = false;
                    }
                    dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(z2));
                }
            }
        });
    }
}
