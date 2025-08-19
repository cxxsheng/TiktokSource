package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline;

import X.AbstractC307930BvQ;
import X.C04NE;
import X.C078W;
import X.C0BST;
import X.C0BVB;
import X.C0C1Y;
import X.C0C5O;
import X.C0C7H;
import X.C0C8O;
import X.C0C8P;
import X.C0CAV;
import X.C0CAZ;
import X.C0CHZ;
import X.C0CKT;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C292530BRw;
import X.C297540Bef;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307420Bub;
import X.C307460Buf;
import X.C307490Bui;
import X.C308540BwP;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310010Bym;
import X.C311330C2e;
import X.C312410C6i;
import X.C312420C6j;
import X.C312430C6k;
import X.C312450C6m;
import X.C312460C6n;
import X.C312470C6o;
import X.C312800C7v;
import X.C313420CAf;
import X.C668970Q5s;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC1702506eq;
import X.InterfaceC300090Bim;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS145S0100000_5;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.SelfDisciplineApi;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.SelfDisciplinePunchInfoResponse;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog.SelfDisciplineManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog.SelfDisciplineManagerDialogV2;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ISelfDisciplinePunchMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS1S1201100_6;
import kotlin.jvm.internal.ALambdaS4S1101100_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class SelfDisciplineWidget extends AbstractC307930BvQ implements C0C1Y, OnMessageListener {
    public static final C312470C6o Companion = new Object() { // from class: X.0C6o
    };
    public C312430C6k dataMergeHandler;
    public boolean hasCallStartIfNeed;
    public SelfDisciplineContext mDataContext;
    public Disposable mLeaveDisposable;
    public IMessageManager mMessageManager;
    public boolean punching;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public SelfDisciplineWidget$videoFloatManagerListener$1 videoFloatManagerListener = new IVideoFloatManager.VideoFloatManagerListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget$videoFloatManagerListener$1
        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onClose(boolean z) {
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onMuteButtonClick(boolean z) {
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LJI() {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onClick() {
            C312460C6n.LIZ(" videoFloatManagerListener onClick");
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onReturnClick() {
            C312460C6n.LIZ(" videoFloatManagerListener onReturnClick");
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onShow() {
            IRoom value;
            SelfDisciplineContext.i.getClass();
            if (C311330C2e.LIZIZ() == 1) {
                SelfDisciplineWidget selfDisciplineWidget = this.a;
                DataCenter dataCenter = selfDisciplineWidget.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIL(selfDisciplineWidget, dataCenter).getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    long id = value.getId();
                    SelfDisciplineWidget selfDisciplineWidget2 = this.a;
                    Observable<C941030aUE<Object>> observableSendSelfSignal = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).sendSelfSignal(id, 3);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = observableSendSelfSignal.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(132), 193), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(133), 193));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    selfDisciplineWidget2.bind(disposableSubscribe);
                }
            }
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LIZIZ(int i, int i2, int i3, int i4) {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
        }
    };
    public final InterfaceC1698806eF<Integer> mLinkStateObserver = new InterfaceC1698806eF() { // from class: X.0C6l
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                if (num.intValue() == 0) {
                    SelfDisciplineContext.i.getClass();
                    if (C311330C2e.LJI()) {
                        C312410C6i.LIZLLL();
                        return;
                    }
                    return;
                }
                if (num.intValue() != 2) {
                    return;
                }
                SelfDisciplineContext.i.getClass();
                if (!C311330C2e.LJI()) {
                    return;
                }
                C312410C6i.LIZJ();
            }
        }
    };
    public final C312450C6m mUserCallback = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0C6m
        @Override // X.C0CAI
        public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
            if (list != null) {
                this.a.updateDurationHolder(list);
            }
        }
    };
    public final Observer<List<ILinkmicSetting>> settingObserver = new AObjectS145S0100000_5(this, 0);

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final boolean getMIsAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    private final void unRegisterSettingChanged() {
        IInteractService.linkMicSettings.removeObserver(this.settingObserver);
    }

    public String getSelfDisciplineModeName() {
        return getModeName();
    }

    @Override // X.C0C1Y
    public C078W getToolbarBehavior() {
        return new C078W() { // from class: X.0BeW
            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C297450BeW.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C297450BeW c297450BeW, View view) {
                String simpleName;
                c297450BeW.getClass();
                SelfDisciplineContext.i.getClass();
                C0C1Y c0c1yLJFF = C311330C2e.LJFF();
                if (c0c1yLJFF != null) {
                    c0c1yLJFF.showManagePanel("interaction_button");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c297450BeW.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.selfdiscipline.ToolbarSelfDisciplineBehavior", "com_bytedance_android_live_liveinteract_videotalk_selfdiscipline_ToolbarSelfDisciplineBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // X.InterfaceC307520Bul
    public boolean isOpen() {
        return isSelfDisciplineOn();
    }

    private final IRoom getMRoom() {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
    }

    private final String getModeName() {
        SelfDisciplineContext.i.getClass();
        return C311330C2e.LJ();
    }

    private final void registerSettingChanged() {
        IInteractService.linkMicSettings.observe(this, this.settingObserver, true);
    }

    @Override // X.C0C1Y
    public boolean isSelfDisciplineOn() {
        SelfDisciplineContext.i.getClass();
        return C311330C2e.LJI();
    }

    private final void attachDataMergeHandler() {
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null) {
            C312430C6k c312430C6k = new C312430C6k();
            this.dataMergeHandler = c312430C6k;
            Intrinsics.checkNotNull(c312430C6k);
            c0chzLIZIZ.LJIJJLI(c312430C6k);
        }
    }

    private final void detachDataMergeHandler() {
        C312430C6k c312430C6k = this.dataMergeHandler;
        if (c312430C6k != null) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null) {
                c0chzLIZIZ.LJJIIJ(c312430C6k);
            }
        }
    }

    private final void fetchPlayModeInfoIfNeeded() {
        List<Long> playModes;
        if (!getMIsAnchor()) {
            ILinkerDetail linkerDetail = getMRoom().getLinkerDetail();
            if (linkerDetail != null) {
                playModes = linkerDetail.getPlayModes();
            } else {
                playModes = null;
            }
            if (LinkMicPlayMode.hasSelfDisciplinePlayMode(playModes)) {
                fetchSelfDisciplineInfo();
            }
        }
    }

    private final void initObservers() {
        initCommonObserver();
        initGuestObserver();
        IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) ServiceManager.getService(IMiddlewareLiveVideoFloatWindowService.class);
        if (iMiddlewareLiveVideoFloatWindowService != null) {
            iMiddlewareLiveVideoFloatWindowService.addFloatManagerListenerForOuter(this.videoFloatManagerListener);
        }
    }

    private final boolean isEngineOn() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && interfaceC309940ByfLIZ.isEngineOn()) {
            return true;
        }
        return false;
    }

    @Override // X.C0C1Y
    public void fastStartSelfDiscipline() {
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        startIfNeededForAnchor(numLIZ.intValue(), "api_for_external");
    }

    @Override // X.InterfaceC307520Bul
    public C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeea);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(17, strLJJIII);
    }

    private final void initCommonObserver() {
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.mMessageManager = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.SELF_DISCIPLINE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.mMessageManager;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.SELF_DISCIPLINE_PUNCH_MESSAGE.getKey(), this);
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> mInfoCenter = getMInfoCenter();
        if (mInfoCenter != null) {
            mInfoCenter.K(this.mUserCallback);
        }
    }

    private final void initGuestObserver() {
        if (!getMIsAnchor()) {
            C0C7H.LJIIJ().LJI(this.mLinkStateObserver);
            SelfDisciplineContext selfDisciplineContext = this.mDataContext;
            if (selfDisciplineContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                selfDisciplineContext = null;
            }
            Disposable disposableSubscribe = selfDisciplineContext.cl1().onValueChanged().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 398), 193));
            if (disposableSubscribe != null) {
                bind(disposableSubscribe);
            }
        }
    }

    private final void showToastIfNeeded() {
        if (!getMIsAnchor()) {
            if (!getMIsAnchor()) {
                SelfDisciplineContext selfDisciplineContext = this.mDataContext;
                if (selfDisciplineContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    selfDisciplineContext = null;
                }
                if (selfDisciplineContext.bl1().getValue().intValue() != 1) {
                    return;
                }
            } else {
                return;
            }
        }
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aefd, getModeName()));
    }

    private final void start() throws JSONException {
        int i;
        SelfDisciplineContext.i.getClass();
        if (SelfDisciplineContext.k) {
            i = 4;
        } else {
            i = 1;
        }
        PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
        String currentTarget = pluginProperty.LIZ().getCurrentTarget();
        if (currentTarget != null) {
            if (C311330C2e.LIZIZ() == 1) {
                setSelfDisciplineStatus(i, currentTarget, Long.valueOf(pluginProperty.LIZ().getPunchDuration()));
            } else {
                setSelfDisciplineStatus(i, currentTarget, null);
            }
        }
    }

    @Override // X.C0C1Y
    public boolean canShowContributionPanelItem() {
        boolean z = C0BST.LIZ;
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LJI() && ((Boolean) this.dataCenter.get("data_big_party_support_send_gift_to_linker", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> getMInfoCenter() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ == null || (linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter()) == null) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                return interfaceC309940ByfLIZ.getLinkUserInfoCenter();
            }
            return null;
        }
        return linkUserInfoCenter;
    }

    public final C0CAV getMWindowManager() {
        C0CAV c0cavLJJIJIIJI;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null || (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) == null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                return interfaceC309910BycLIZ.LJJIJIIJI();
            }
            return null;
        }
        return c0cavLJJIJIIJI;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        List<Long> playModes;
        super.onCreate();
        attachDataMergeHandler();
        initDataContext();
        initObservers();
        autoStartStragyte();
        fetchPlayModeInfoIfNeeded();
        ILinkerDetail linkerDetail = getMRoom().getLinkerDetail();
        if (linkerDetail != null) {
            playModes = linkerDetail.getPlayModes();
        } else {
            playModes = null;
        }
        if (LinkMicPlayMode.hasSelfDisciplinePlayMode(playModes)) {
            fetchPunchInfo();
        }
    }

    private final void autoStartStragyte() {
        if (((Boolean) C668970Q5s.c1.getValue(null, C668970Q5s.LIZ[339])).booleanValue()) {
            registerSettingChanged();
            Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 56), 193)));
            return;
        }
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        startIfNeededForAnchor(numLIZ.intValue(), "start_when_on_create");
    }

    private final void fetchSelfDisciplineInfo() {
        Observable<C12M5<IPlayModeInfoResponse>> playModeInfo = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).getPlayModeInfo(getMRoom().getId(), true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = playModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 397), 193), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 58), 193));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bind(disposableSubscribe);
    }

    private final void initDataContext() {
        Pair pairLIZ = C183P.LIZ(SelfDisciplineWidget$initDataContext$pair$1.INSTANCE);
        SelfDisciplineContext selfDisciplineContext = (SelfDisciplineContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) selfDisciplineContext.b.LIZ(selfDisciplineContext, SelfDisciplineContext.j[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC300090Bim.class, selfDisciplineContext);
        this.mDataContext = selfDisciplineContext;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1 = selfDisciplineContext.al1();
        PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
        interfaceC1162204ZtAl1.setValue(Long.valueOf(pluginProperty.LIZ().getPunchDuration()));
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1 = selfDisciplineContext.Zk1();
        String currentTarget = pluginProperty.LIZ().getCurrentTarget();
        if (currentTarget == null) {
            currentTarget = "";
        }
        interfaceC1162204ZtZk1.setValue(currentTarget);
        this.compositeDisposable.add((Disposable) pairLIZ.getSecond());
    }

    private final boolean isFastStart() {
        ArrayList<Integer> value;
        ArrayList<Integer> value2;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ = C309360Bxj.LJII(this.dataContext).LIZIZ();
        boolean z = false;
        if (interfaceC1162704ZyLIZIZ != null && (value = interfaceC1162704ZyLIZIZ.getValue()) != null && value.contains(17)) {
            z = true;
            InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2 = C309360Bxj.LJII(this.dataContext).LIZIZ();
            if (interfaceC1162704ZyLIZIZ2 != null && (value2 = interfaceC1162704ZyLIZIZ2.getValue()) != null) {
                value2.remove((Object) 17);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFastStart ");
        sb.append(z);
        ALogger.d("SelfDisciplineWidget", StringBuilderCache.release(sb));
        return z;
    }

    private final void logPlayModeStart() {
        if (getMIsAnchor()) {
            SelfDisciplineContext selfDisciplineContext = this.mDataContext;
            SelfDisciplineContext selfDisciplineContext2 = null;
            if (selfDisciplineContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                selfDisciplineContext = null;
            }
            String value = selfDisciplineContext.Zk1().getValue();
            SelfDisciplineContext selfDisciplineContext3 = this.mDataContext;
            if (selfDisciplineContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
            } else {
                selfDisciplineContext2 = selfDisciplineContext3;
            }
            C312410C6i.LIZ(selfDisciplineContext2.al1().getValue().longValue(), value);
            return;
        }
        if (isEngineOn()) {
            C312410C6i.LIZJ();
        } else {
            C312410C6i.LJ();
        }
    }

    @Override // X.InterfaceC307520Bul
    public ArrayList<C307490Bui> getIncompatibleSourceList() {
        IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
        return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 5), new C307490Bui(incompatibleTag, 7, ""), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 11, ""), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 29, ""));
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LJI()) {
            logPlayModeEnd();
        }
        if (C311330C2e.LJI() && this.punching && !getMIsAnchor()) {
            this.punching = false;
            C312410C6i.LIZ.LJ = 0L;
        }
        unRegisterSettingChanged();
        C312420C6j c312420C6j = C312410C6i.LIZ;
        c312420C6j.getClass();
        c312420C6j.LIZIZ = "null";
        C0C7H.LJIIJ().LJIIIZ(this.mLinkStateObserver);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> mInfoCenter = getMInfoCenter();
        if (mInfoCenter != null) {
            mInfoCenter.B(this.mUserCallback);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) ServiceManager.getService(IMiddlewareLiveVideoFloatWindowService.class);
        if (iMiddlewareLiveVideoFloatWindowService != null) {
            iMiddlewareLiveVideoFloatWindowService.removeFloatManagerListenerForOuter(this.videoFloatManagerListener);
        }
        this.compositeDisposable.dispose();
        Disposable disposable = this.mLeaveDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        detachDataMergeHandler();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        IRoom value;
        super.onResume();
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZIZ() == 1 && this.punching) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIL(this, dataCenter).getRoom();
            if (room != null && (value = room.getValue()) != null) {
                Observable<C941030aUE<Object>> observableSendSelfSignal = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).sendSelfSignal(value.getId(), 2);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableSendSelfSignal.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(130), 193), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(131), 193));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                bind(disposableSubscribe);
            }
            C312410C6i.LIZ.LJ = System.currentTimeMillis();
        }
    }

    @Override // X.C0C1Y
    public boolean supportSelfDiscipline() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        boolean z = C0BST.LIZ;
        if (!C309430Bxq.LJJIJL()) {
            return false;
        }
        SelfDisciplineContext.i.getClass();
        if (!((Boolean) C0Q6W.E0.getValue(null, C0Q6W.LIZ[314])).booleanValue() || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        String strLIZ = C292530BRw.LIZ(value, "live_video_enable_self_discipline", "");
        if (!StringsKt__StringsKt.isBlank(strLIZ) && !Intrinsics.areEqual(strLIZ, "2")) {
            return false;
        }
        return true;
    }

    private final void logPlayModeEnd() {
        SelfDisciplineContext selfDisciplineContext = null;
        if (getMIsAnchor()) {
            SelfDisciplineContext selfDisciplineContext2 = this.mDataContext;
            if (selfDisciplineContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
            } else {
                selfDisciplineContext = selfDisciplineContext2;
            }
            C312410C6i.LIZIZ(selfDisciplineContext.Zk1().getValue());
            return;
        }
        if (isEngineOn()) {
            C312410C6i.LIZLLL();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "self_discipline");
        C312420C6j c312420C6j = C312410C6i.LIZ;
        c312420C6j.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c312420C6j.LIZLLL)));
        linkedHashMap.put("enter_from_merge", C312420C6j.LIZ());
        linkedHashMap.put("enter_method", C312420C6j.LIZIZ());
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class);
    }

    public final void fetchPunchInfo() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(currentUserIdStr);
        arrayList.add(currentUserIdStr);
        String element = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList);
        InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, this.dataCenter);
        if (interfaceC1591810rPsLJIILJJIL != null && (room = interfaceC1591810rPsLJIILJJIL.getRoom()) != null && (value = room.getValue()) != null) {
            long id = value.getId();
            SelfDisciplineApi selfDisciplineApi = (SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class);
            Intrinsics.checkNotNullExpressionValue(element, "element");
            Observable<C12M5<SelfDisciplinePunchInfoResponse>> punchInfo = selfDisciplineApi.getPunchInfo(id, element);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = punchInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 57), 193), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(NitaOptAB.OPEN_ALL), 193));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bind(disposableSubscribe);
        }
    }

    public final void onSelfLeave() {
        Collection onlineUserList;
        C312430C6k c312430C6k;
        Disposable disposable = this.mLeaveDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C0CAV mWindowManager = getMWindowManager();
        if (mWindowManager != null) {
            mWindowManager.p();
        }
        C0CAV mWindowManager2 = getMWindowManager();
        if (mWindowManager2 != null) {
            SelfDisciplineContext.i.getClass();
            C311330C2e.LJI();
            mWindowManager2.d(17);
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> mInfoCenter = getMInfoCenter();
        if (mInfoCenter != null && (onlineUserList = mInfoCenter.getOnlineUserList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : onlineUserList) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
                Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
                if (C309430Bxq.LJJ(iLinkPlayerInfoBridge)) {
                    arrayList.add(obj);
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (iLinkPlayerInfoBridge2 != null && (c312430C6k = this.dataMergeHandler) != null) {
                c312430C6k.LJFF(iLinkPlayerInfoBridge2, true);
            }
        }
        this.mLeaveDisposable = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 399), 193));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        boolean z;
        IRoom value;
        C04NE interactFloatWindowService;
        super.onPause();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null && ((C0CAZ) interactFloatWindowService).LIZ()) {
            z = true;
        } else {
            z = false;
        }
        C311330C2e c311330C2e = SelfDisciplineContext.i;
        c311330C2e.getClass();
        if (C311330C2e.LIZIZ() == 1 && this.punching && !z) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIL(this, dataCenter).getRoom();
            if (room != null && (value = room.getValue()) != null) {
                Observable<C941030aUE<Object>> observableSendSelfSignal = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).sendSelfSignal(value.getId(), 1);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableSendSelfSignal.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(128), 193), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(129), 193));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                bind(disposableSubscribe);
            }
            if (!getMIsAnchor()) {
                SelfDisciplineContext selfDisciplineContext = this.mDataContext;
                if (selfDisciplineContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    selfDisciplineContext = null;
                }
                String target = selfDisciplineContext.Zk1().getValue();
                SelfDisciplineContext selfDisciplineContext2 = this.mDataContext;
                if (selfDisciplineContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    selfDisciplineContext2 = null;
                }
                long jLongValue = selfDisciplineContext2.al1().getValue().longValue();
                Intrinsics.checkNotNullParameter(target, "target");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                TalkRoomLogUtils.LLFF(linkedHashMap);
                linkedHashMap.put("discipline_theme", target);
                linkedHashMap.put("discipline_time_target", String.valueOf(jLongValue / 60));
                C312420C6j c312420C6j = C312410C6i.LIZ;
                c312420C6j.getClass();
                c311330C2e.getClass();
                linkedHashMap.put("room_info", String.valueOf(SelfDisciplineContext.l));
                linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c312420C6j.LJ);
                linkedHashMap.put("duration", String.valueOf(seconds));
                if (seconds > 0) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_audience_discipline_in_progress_watch_duration", linkedHashMap, IRoom.class);
                }
            }
        }
    }

    public final boolean bind(Disposable disposable) {
        return this.compositeDisposable.add(disposable);
    }

    private final void onReceiveLike(ILinkMicSelfDisciplineLikeContent iLinkMicSelfDisciplineLikeContent) {
        C0CAV mWindowManager;
        if (iLinkMicSelfDisciplineLikeContent != null && (mWindowManager = getMWindowManager()) != null) {
            mWindowManager.I(iLinkMicSelfDisciplineLikeContent);
        }
    }

    @Override // X.InterfaceC307520Bul
    public void tryStopPlayMode(HashMap<String, Object> map) {
        Object obj;
        if (map != null) {
            obj = map.get("status");
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            setSelfDisciplineStatus(num.intValue(), "", null);
        }
    }

    @Override // X.C0C1Y
    public void addExtraLog(Map<String, String> logMap) {
        String str;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TalkRoomLogUtils.LJJZZI(logMap);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), logMap);
        String value = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, logMap);
        TalkRoomLogUtils.LLFF(logMap);
        if (C309430Bxq.LJJI()) {
            str = "anchor";
        } else if (C0C7H.LJIIJ().LJIIL()) {
            str = "link_user";
        } else {
            str = "audience";
        }
        logMap.put("user_type", str);
        logMap.put("play_mode", C297540Bef.LIZIZ());
        C311330C2e c311330C2e = SelfDisciplineContext.i;
        c311330C2e.getClass();
        SelfDisciplineContext selfDisciplineContextLIZLLL = C311330C2e.LIZLLL();
        if (selfDisciplineContextLIZLLL != null && (interfaceC1162204ZtZk1 = selfDisciplineContextLIZLLL.Zk1()) != null) {
            value = interfaceC1162204ZtZk1.getValue();
        }
        logMap.put("discipline_theme", String.valueOf(value));
        C312410C6i.LIZ.getClass();
        c311330C2e.getClass();
        logMap.put("room_info", String.valueOf(SelfDisciplineContext.l));
    }

    @Override // X.C0C1Y
    public void logUpdateRoomIntro(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("room_info", String.valueOf(str));
        C312410C6i.LIZ.getClass();
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LJI()) {
            str2 = "after_mode";
        } else {
            str2 = "before_mode";
        }
        linkedHashMap.put("edit_time", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_set_discipline_room_info_click", linkedHashMap, IRoom.class);
    }

    @Override // X.InterfaceC307520Bul
    public void tryStartPlayMode(HashMap<String, Object> map) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3 = null;
        if (map != null) {
            obj = map.get("status");
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (map != null) {
            obj2 = map.get("target");
        } else {
            obj2 = null;
        }
        String str = (String) obj2;
        if (map != null) {
            obj3 = map.get("punchDuration");
        }
        Long l = (Long) obj3;
        if (num != null && str != null) {
            SelfDisciplineContext.i.getClass();
            if (C311330C2e.LIZIZ() == 1) {
                setSelfDisciplineStatus(num.intValue(), str, l);
            } else {
                setSelfDisciplineStatus(num.intValue(), str, null);
            }
        }
    }

    private final void monitorUpdateSelfDisciplineStatusStack(int i) throws JSONException {
        if (((Boolean) C0Q6W.G0.getValue(null, C0Q6W.LIZ[316])).booleanValue()) {
            String stackTraceString = Log.getStackTraceString(new Throwable("call setSelfDisciplineStatus"));
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE;
            Integer numLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
            int iIntValue = numLIZ.intValue();
            C312420C6j c312420C6j = C312410C6i.LIZ;
            String sourceFrom = c312420C6j.LIZ;
            talkRoomBusinessFullLinkMonitor.getClass();
            Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target_status", TalkRoomBusinessFullLinkMonitor.LJJIJIL(i));
            jSONObject.put("setting_value", iIntValue);
            jSONObject.put("source_from", sourceFrom);
            jSONObject.put("code_stack", stackTraceString);
            C0CKT.LJIJJ(LinkMonitorData.SelfDisciplineConfigStartApiMonitorData, jSONObject, 0, null, false, 28);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SelfDisciplineWidget#monitorUpdateSelfDisciplineStatusStack, status = ");
            sb.append(i);
            sb.append(", setting_value = ");
            sb.append(pluginProperty.LIZ());
            sb.append(", openSource = ");
            sb.append(c312420C6j.LIZ);
            sb.append(", stackTrace = ");
            sb.append(stackTraceString);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0C1Y
    public void showManagePanel(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (C0BVB.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11af03);
            return;
        }
        C312420C6j c312420C6j = C312410C6i.LIZ;
        c312420C6j.getClass();
        c312420C6j.LIZ = source;
        if (Intrinsics.areEqual(source, "interaction_button")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            TalkRoomLogUtils.LLFF(linkedHashMap);
            linkedHashMap.put("playmode_type", "8");
            linkedHashMap.put("source", source);
            linkedHashMap.put("request_page", source);
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_function_interact_playmode_panel_item_click", linkedHashMap, IRoom.class);
        }
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_from", source);
        C0CKT.LJIJJ(LinkMonitorData.SelfDisciplineManagePanelOpenMonitorData, jSONObject, 0, null, false, 28);
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZIZ() == 1) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SelfDisciplineManagerDialogV2(context));
        } else {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SelfDisciplineManageDialog(context2));
        }
    }

    public final void updateDurationHolder(List<ILinkPlayerInfoBridge> list) {
        Object next;
        String idString;
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LJII()) {
            return;
        }
        SelfDisciplineContext selfDisciplineContext = this.mDataContext;
        if (selfDisciplineContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
            selfDisciplineContext = null;
        }
        Iterator it = ((ConcurrentHashMap) selfDisciplineContext.f.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, entry.getKey())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge == null) {
                it.remove();
            } else if (iLinkPlayerInfoBridge.getSelfDisciplineDuration() < 3) {
                entry.setValue(Long.valueOf(iLinkPlayerInfoBridge.getSelfDisciplineDuration()));
            } else if (((Number) entry.getValue()).longValue() - iLinkPlayerInfoBridge.getSelfDisciplineDuration() > 2) {
                entry.setValue(Long.valueOf(iLinkPlayerInfoBridge.getSelfDisciplineDuration()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onConfigChanged(com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent r11) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget.onConfigChanged(com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineConfigContent):void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) throws JSONException {
        String strRelease = "like";
        if (iMessage instanceof ILinkMicSelfDisciplineMessage) {
            ILinkMicSelfDisciplineMessage message = (ILinkMicSelfDisciplineMessage) iMessage;
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg_id", message.getMessageId());
            int msgType = message.getMsgType();
            if (msgType == 1) {
                strRelease = "config";
            } else if (msgType != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown: ");
                sb.append(message.getMsgType());
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("msg_type", strRelease);
            C0CKT.LJIJJ(LinkMonitorData.ReceiveSelfDisciplineMsgMonitorData, jSONObject, 0, null, false, 28);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMessage ");
            sb2.append(iMessage);
            ALogger.d("SelfDisciplineWidget", StringBuilderCache.release(sb2));
            int msgType2 = message.getMsgType();
            if (msgType2 != 1) {
                if (msgType2 == 2) {
                    onReceiveLike(message.getLikeContent());
                    return;
                }
                return;
            }
            onConfigChanged(message.getConfigContent());
            return;
        }
        if (!(iMessage instanceof ISelfDisciplinePunchMessage)) {
            return;
        }
        ISelfDisciplinePunchMessage message2 = (ISelfDisciplinePunchMessage) iMessage;
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msg_id", message2.messageId());
        int msgType3 = message2.getMsgType();
        if (msgType3 == 1) {
            strRelease = "config";
        } else if (msgType3 != 2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unknown: ");
            sb3.append(message2.getMsgType());
            strRelease = StringBuilderCache.release(sb3);
        }
        jSONObject2.put("msg_type", strRelease);
        C0CKT.LJIJJ(LinkMonitorData.ReceiveSelfDisciplineMsgMonitorData, jSONObject2, 0, null, false, 28);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onMessage ");
        sb4.append(iMessage);
        ALogger.d("SelfDisciplineWidget", StringBuilderCache.release(sb4));
        int msgType4 = message2.getMsgType();
        if (msgType4 != 1) {
            if (msgType4 != 2) {
                if (msgType4 != 3) {
                    return;
                }
                C312410C6i.LIZ.LJ = 0L;
                return;
            } else {
                String toastString = message2.getToastString();
                if (toastString == null || toastString.length() == 0) {
                    return;
                }
                ToastUtil.centerToast(message2.getToastString());
                return;
            }
        }
        String toastString2 = message2.getToastString();
        if (toastString2 != null && toastString2.length() != 0 && message2.getPunchStatus() == 1) {
            ToastUtil.centerToast(message2.getToastString());
        }
        C312410C6i.LIZ.LJ = System.currentTimeMillis();
        this.punching = true;
    }

    public final void onSetStatusSuccess(int i, String str) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11af00, getModeName()));
                LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().setCurrentTarget(str);
                return;
            }
        }
        LiveInfraPluginProperties.SELF_DISCIPLINE_INFO.LIZ().setCurrentTarget(str);
    }

    public final void startIfNeededForAnchor(int i, String source) {
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyLJIIZILJ;
        Integer value;
        if (getMIsAnchor()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("setting_value", i);
            jSONObject.put("source_from", source);
            C0CKT.LJIJJ(LinkMonitorData.SelfDisciplineStartIfMonitorData, jSONObject, 0, source, false, 20);
            SelfDisciplineContext.i.getClass();
            if (C311330C2e.LJI()) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aefd, getModeName()));
                return;
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && isFastStart()) {
                        start();
                        C312420C6j c312420C6j = C312410C6i.LIZ;
                        c312420C6j.getClass();
                        c312420C6j.LIZIZ = "convenient_discipline_page";
                        c312420C6j.LIZ = "convenient_discipline_page";
                        return;
                    }
                    return;
                }
                InterfaceC1162704Zy<Integer> interfaceC1162704ZyLJIIZILJ2 = C309360Bxj.LJI(this).LJIIZILJ();
                if (interfaceC1162704ZyLJIIZILJ2 == null || interfaceC1162704ZyLJIIZILJ2.getValue() == null || ((interfaceC1162704ZyLJIIZILJ = C309360Bxj.LJI(this).LJIIZILJ()) != null && (value = interfaceC1162704ZyLJIIZILJ.getValue()) != null && value.intValue() == 17)) {
                    if (isFastStart()) {
                        C312420C6j c312420C6j2 = C312410C6i.LIZ;
                        c312420C6j2.getClass();
                        c312420C6j2.LIZ = "convenient_discipline_page";
                        c312420C6j2.LIZIZ = "convenient_discipline_page";
                        start();
                        return;
                    }
                    if (!((Boolean) C0Q6W.H0.getValue(null, C0Q6W.LIZ[317])).booleanValue()) {
                        return;
                    }
                    C312420C6j c312420C6j3 = C312410C6i.LIZ;
                    c312420C6j3.getClass();
                    c312420C6j3.LIZ = "auto_start";
                    start();
                    return;
                }
                return;
            }
            if (!isFastStart() || (disposableSubscribe = Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 400), 193))) == null) {
                return;
            }
            bind(disposableSubscribe);
        }
    }

    public final void onSetStatusSuccessV2(int i, String str, long j) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
            } else {
                PluginProperty<ISelfDisciplineInfo> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
                pluginProperty.LIZ().setCurrentTarget(str);
                pluginProperty.LIZ().setPunchDuration(j);
                return;
            }
        }
        PluginProperty<ISelfDisciplineInfo> pluginProperty2 = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
        pluginProperty2.LIZ().setCurrentTarget(str);
        pluginProperty2.LIZ().setPunchDuration(j);
    }

    @Override // X.C0C1Y
    public void setSelfDisciplineStatus(int i, String target, Long l) throws JSONException {
        C307460Buf c307460BufLJIIJ;
        Intrinsics.checkNotNullParameter(target, "target");
        if (i == 1) {
            C306480Bt5.h.getClass();
            C0C5O c0c5oLJ = C306470Bt4.LJ();
            if (c0c5oLJ != null && (c307460BufLJIIJ = c0c5oLJ.LJIIJ(17, null)) != null && !c307460BufLJIIJ.LIZJ && c307460BufLJIIJ.LJ.length() > 0) {
                ToastUtil.centerToast(c307460BufLJIIJ.LJ);
                return;
            }
        }
        monitorUpdateSelfDisciplineStatusStack(i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (l != null) {
            Observable<C941030aUE<Object>> status = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).setStatus(getMRoom().getId(), i, target, l.longValue());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = status.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1201100_6(i, jCurrentTimeMillis, this, target, l, 1), 193), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(i, jCurrentTimeMillis, this, 13), 193));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bind(disposableSubscribe);
            return;
        }
        Observable<C941030aUE<Object>> status2 = ((SelfDisciplineApi) LiveClient.get().getService(SelfDisciplineApi.class)).setStatus(getMRoom().getId(), i, target);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Disposable disposableSubscribe2 = status2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(i, jCurrentTimeMillis, this, target, 4), 193), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(i, jCurrentTimeMillis, this, 14), 193));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        bind(disposableSubscribe2);
    }
}
