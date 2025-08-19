package X;

import X.C0PZH;
import Y.ACListenerS241S0200000_5;
import Y.ACListenerS242S0200000_6;
import Y.AConsumerS13S0200100_6;
import Y.AConsumerS3S0100100_6;
import Y.AConsumerS5S1100100_6;
import Y.AConsumerS6S0000100_6;
import Y.AConsumerS6S0101100_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS0S1141000_6;
import Y.AObjectS13S0000000_3;
import Y.AObjectS152S0300000_6;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.base.model.message.IInitLinkmicContent;
import com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.android.live.base.model.message.ISwitchSceneContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InteractGroupDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.LinkmicBePrepareInvitedDialog;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.ui.theme.VideoLiveThemeReporter;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.FastStartKtvVideoModel;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContentKt;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContentKt;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContentKt;
import com.bytedance.android.livesdk.chatroom.model.NoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVComponentContent;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
import com.bytedance.android.livesdk.message.model.ICreateGroupChatGuideContent;
import com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent;
import com.bytedance.android.livesdk.message.model.ILinkMicOfficialChannelNotifyMessage;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStartContent;
import com.bytedance.android.livesdk.message.model.ILinkmicGameBarrageStopContent;
import com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContent;
import com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContentKt;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.ResidentGuestMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0C57, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C57 extends WidgetPresenter<C0C5B> implements OnMessageListener, InterfaceC312190C5m {
    public IRoom f;
    public final boolean g;
    public boolean h;
    public final LiveMode i;
    public boolean j;
    public final C0C62 k;
    public final InterfaceC312250C5s l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1432m;
    public boolean n;
    public FastStartKtvVideoModel o;
    public Pair<Integer, Integer> p;
    public int q;
    public final InterfaceC1591810rPs v;
    public final C0C8C w;
    public final C06S5 c = new C078W() { // from class: X.06S5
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
        public final boolean showRedDot() {
            return !LivePluginProperties.LJ.LIZ().booleanValue();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, C06S5.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(C06S5 c06s5, View view) {
            c06s5.getClass();
            Uri uri = Uri.parse(new SSettingKey<String>() { // from class: X.06S6
            }.getValue());
            if (ServiceManager.getService(IBaseBrowserService.class) != null) {
                ActivityUtil.LIZ.getClass();
                Activity activityLIZLLL = ActivityUtil.LIZLLL();
                if (activityLIZLLL != null) {
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                    Intrinsics.checkNotNull(uri);
                    iBaseBrowserService.showHybridDialog(activityLIZLLL, uri, null);
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJ;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("icon_name", "permanent_guest");
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            TalkRoomLogUtils.LJJZZI(linkedHashMap);
            String simpleName = null;
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_more_permanent_guest_icon_click", linkedHashMap, IRoom.class, C274780Aj3.class, C1465640o8N.class);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c06s5.toString());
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.im.uti.ToolbarPermanentGuestBehavior", "com_bytedance_android_live_multilink_impl_util_ToolbarPermanentGuestBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };
    public final C06S3 d = new C078W() { // from class: X.06S3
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
        public final boolean showRedDot() {
            return !LivePluginProperties.LIZLLL.LIZ().booleanValue();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, C06S3.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(C06S3 c06s3, View view) {
            c06s3.getClass();
            Uri uri = Uri.parse(new SSettingKey<String>() { // from class: X.06S4
            }.getValue());
            if (ServiceManager.getService(IBaseBrowserService.class) != null) {
                ActivityUtil.LIZ.getClass();
                Activity activityLIZLLL = ActivityUtil.LIZLLL();
                if (activityLIZLLL != null) {
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                    Intrinsics.checkNotNull(uri);
                    iBaseBrowserService.showHybridDialog(activityLIZLLL, uri, null);
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIZLLL;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("icon_name", "permanent_chatroom");
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            TalkRoomLogUtils.LJJZZI(linkedHashMap);
            String simpleName = null;
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_more_permanent_guest_icon_click", linkedHashMap, IRoom.class, C274780Aj3.class, C1465640o8N.class);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c06s3.toString());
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.im.uti.ToolbarPermanentChatRoomBehavior", "com_bytedance_android_live_multilink_impl_util_ToolbarPermanentChatRoomBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };
    public final CompositeDisposable e = new CompositeDisposable();
    public boolean r = false;
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1433t = false;
    public boolean u = false;
    public long x = -1;
    public final C0C59 y = new InterfaceC1698806eF<Integer>() { // from class: X.0C59
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) throws JSONException {
            int iIntValue;
            if (num.intValue() == 0) {
                ALogger.e("ttlive_link", "close video interact and open video talk");
                this.a.mDataCenter.lambda$put$1("data_need_restore_video_interact", Boolean.TRUE);
                C0C7H.LJIIJ().LJIIIZ(this.a.y);
                C0C57 c0c57 = this.a;
                FastStartKtvVideoModel fastStartKtvVideoModel = c0c57.o;
                if (fastStartKtvVideoModel != null) {
                    int iIntValue2 = -1;
                    if (fastStartKtvVideoModel.getScene() != null) {
                        iIntValue = this.a.o.getScene().intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (this.a.o.getUiLayout() != null) {
                        iIntValue2 = this.a.o.getUiLayout().intValue();
                    }
                    if (!C0Q6W.LJLJI() && C07P4.LJFF(this.a.mDataCenter)) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a98e);
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_paid_live");
                        return;
                    }
                    this.a.LJJJJL(-1, iIntValue2, iIntValue, 0, "", false, false, false, true);
                    return;
                }
                c0c57.LJJJJLI(false, 3, false, false, "", true);
            }
        }
    };
    public final C0C52 z = new InterfaceC1698806eF<Integer>() { // from class: X.0C52
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) {
            if (num.intValue() == 0) {
                ALogger.e("ttlive_link", "close video interact and open video ktv");
                this.a.mDataCenter.lambda$put$1("data_need_restore_video_interact", Boolean.TRUE);
                C0C7H.LJIIJ().LJIIIZ(this.a.z);
                this.a.LJJJJLI(false, 4, false, false, "", false);
            }
        }
    };
    public boolean A = false;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        boolean z;
        IKtvService iKtvService;
        IKtvService iKtvService2;
        if (getViewInterface() == 0) {
            return;
        }
        String strValueOf = "";
        if (iMessage instanceof ILinkMicMessageBridge) {
            ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
            int type = (int) iLinkMicMessageBridge.getType();
            if (type == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TYPE_TURN_ON layout=");
                sb.append(iLinkMicMessageBridge.getLayout());
                sb.append(" sceneInfo=");
                sb.append(iLinkMicMessageBridge.getSceneLayoutInfo());
                ALogger.i("ttlive_link", StringBuilderCache.release(sb));
                C312360C6d.LJI(iLinkMicMessageBridge);
                if (!this.g && ServiceManager.getService(IInteractService.class) != null) {
                    ((IInteractService) ServiceManager.getService(IInteractService.class)).updateVideoTalkRoomOpenSource(iLinkMicMessageBridge.getFunctionType2());
                    if ("pre_apply_chat_room".equals(iLinkMicMessageBridge.getOpenSource())) {
                        VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(true);
                    } else {
                        VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(false);
                    }
                }
                this.j = true;
                if (this.v.getRoom() != null && this.v.getRoom().getValue() != null && this.v.getRoom().getValue().getLinkerDetail() != null && iLinkMicMessageBridge.getPlayModes() != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = iLinkMicMessageBridge.getPlayModes().iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(it.next().intValue()));
                    }
                    this.v.getRoom().getValue().getLinkerDetail().setPlayModes(arrayList);
                }
                if (iLinkMicMessageBridge.getLinkerBaseInfo() != null) {
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    TalkRoomLogUtils.LLILIL(iLinkMicMessageBridge.getLinkerBaseInfo().getAnchorManualOpenUiLayout(), false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("turnOnMessage, currentManualUiLayout=");
                    sb2.append(iLinkMicMessageBridge.getLinkerBaseInfo().getAnchorManualOpenUiLayout());
                    sb2.append(", lastManualUiLayout=");
                    sb2.append(TalkRoomLogUtils.LJIILLIIL().LIZIZ());
                    ALogger.i("AnchorManualUiLayout", StringBuilderCache.release(sb2));
                }
                if (C309430Bxq.LJJIL(iLinkMicMessageBridge)) {
                    if (this.g) {
                        LJJLIIIIJ();
                        return;
                    }
                    C0C62 c0c62 = this.k;
                    if (c0c62 != null) {
                        if (c0c62.Ka() != null) {
                            if (iLinkMicMessageBridge.getScene() == 9) {
                                this.k.Ka().setValue(Boolean.TRUE);
                            } else {
                                this.k.Ka().setValue(Boolean.FALSE);
                            }
                        }
                        if (this.k.LJJ() != null && this.k.LJJ().getValue() != null) {
                            LLD();
                            this.k.LJJ().getValue().LJ(new C312290C5w(iLinkMicMessageBridge.getValidScene(), iLinkMicMessageBridge.getUiLayout(), iLinkMicMessageBridge.getPlayModes(), false, false, iLinkMicMessageBridge.getClientUIInfo()));
                        }
                    }
                    ((C0C5B) getViewInterface()).DE(8, "message");
                } else if (iLinkMicMessageBridge.getValidScene() == 4 || iLinkMicMessageBridge.getLayout() == 1) {
                    ((C0C5B) getViewInterface()).DE(2, "message");
                    if (iLinkMicMessageBridge.getInitSource() == 1 && !this.g) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a212);
                    }
                } else if (C309430Bxq.LJJIJIIJI(iLinkMicMessageBridge) && !this.g) {
                    C0C58.LJIIL().LJIIZILJ(iLinkMicMessageBridge.isSupportCamera());
                    if (this.k.LLIIZ() != null && this.k.LLIIZ().getValue() != null) {
                        this.k.LLIIZ().getValue().gj(new C0C5M(iLinkMicMessageBridge.getValidScene(), iLinkMicMessageBridge.getPlayModes(), iLinkMicMessageBridge.getUiLayout(), false, iLinkMicMessageBridge.getClientUIInfo()));
                    }
                    ((C0C5B) getViewInterface()).Ou0(iLinkMicMessageBridge.getValidScene(), iLinkMicMessageBridge.getUiLayout(), iLinkMicMessageBridge.getPlayModes());
                    ((C0C5B) getViewInterface()).DE(32, "message");
                    if (!this.g) {
                        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).dynamicFromAudience()) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a212);
                        } else if (iLinkMicMessageBridge.getUiLayout() == 63) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a080);
                        } else if (iLinkMicMessageBridge.getPlayModes().contains(39)) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a07d);
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11a214);
                        }
                    }
                }
                if (!this.g && C0Q6W.LJJLL()) {
                    LJJLIIIJ();
                } else {
                    LJJLIIIIJ();
                }
                if (!this.g) {
                    LL("apply_success", "");
                }
                HashMap map = new HashMap();
                map.put("room_id", this.f.getIdStr());
                map.put("event", "LinkControlPresenter LinkMicMessageExtra.TYPE_TURN_ON");
                map.put("anchor_id", String.valueOf(this.f.getOwnerUserIdString()));
                LiveTraceLogger.inst().LJIIJJI("ttlive_pk", map);
                C314530CEm.LJIIIIZZ(iLinkMicMessageBridge.getValidScene());
                return;
            }
            if (type == 4) {
                if (C292570BSa.LIZ() != null) {
                    C292570BSa.LIZ().kh();
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long messageId = iLinkMicMessageBridge.getMessageId();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJLIL(messageId);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("TYPE_TURN_FINISH layout=");
                sb3.append(iLinkMicMessageBridge.getLayout());
                sb3.append(" scene=");
                sb3.append(iLinkMicMessageBridge.getScene());
                ALogger.i("ttlive_link", StringBuilderCache.release(sb3));
                if (C0C7H.LJIIJ().LJII().intValue() == 2 && this.k.LJIIJJI() != null) {
                    this.k.LJIIJJI().setValue(Boolean.TRUE);
                }
                ((C0C5B) getViewInterface()).f71(iLinkMicMessageBridge);
                RxBus.LIZJ().LIZ(new C312220C5p());
                C314530CEm.LJIIIIZZ(iLinkMicMessageBridge.getValidScene());
                return;
            }
            switch (type) {
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("TYPE_SWITCH_SCENE layout=");
                    sb4.append(iLinkMicMessageBridge.getLayout());
                    sb4.append(" sceneInfo=");
                    sb4.append(iLinkMicMessageBridge.getSceneLayoutInfo());
                    ALogger.e("ttlive_link", StringBuilderCache.release(sb4));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                    ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) iLinkMicMessageBridge.castToOrNull(ILinkMicMessage.class);
                    talkRoomBusinessFullLinkMonitor2.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJLIIIL(iLinkMicMessage);
                    if (!new SettingKey<Boolean>() { // from class: X.0811
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() || iLinkMicMessageBridge.getVersion() >= this.x) {
                        this.x = iLinkMicMessageBridge.getVersion();
                        if (!this.g && ServiceManager.getService(IInteractService.class) != null) {
                            ((IInteractService) ServiceManager.getService(IInteractService.class)).updateVideoTalkRoomOpenSource(iLinkMicMessageBridge.getFunctionType2());
                            if ("pre_apply_chat_room".equals(iLinkMicMessageBridge.getOpenSource())) {
                                VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(true);
                            } else {
                                VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(false);
                            }
                        }
                        String rtcExtInfo = iLinkMicMessageBridge.getRtcExtInfo();
                        C0C58.LJIIL().LIZJ(rtcExtInfo);
                        C2566809ux chorusCDNInfo = iLinkMicMessageBridge.getChorusCDNInfo();
                        if (chorusCDNInfo != null) {
                            C0C58.LJIIL().LJIILL(chorusCDNInfo);
                        }
                        C0C58.LJIIL().LIZJ(rtcExtInfo);
                        Map<Long, String> rtcInfoMap = (iLinkMicMessageBridge.getMultiRtcInfo() == null || iLinkMicMessageBridge.getMultiRtcInfo().getCrossRoomLinkmicRtcInfo() == null) ? null : iLinkMicMessageBridge.getMultiRtcInfo().getCrossRoomLinkmicRtcInfo().getRtcInfoMap();
                        Map<Long, IRoomLinkerContentBridge> linkerContentMap = iLinkMicMessageBridge.getLinkerContentMap();
                        C0C58.LJIIL().LJIILLIIL(linkerContentMap);
                        IMCUContent mcuContent = iLinkMicMessageBridge.getMcuContent();
                        C0C58.LJIIL().LJIJ = mcuContent;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("msgid: ");
                        sb5.append(iLinkMicMessageBridge.getMessageId());
                        sb5.append(" type switch scene ");
                        sb5.append(iLinkMicMessageBridge.getScene());
                        sb5.append(" layout ");
                        sb5.append(iLinkMicMessageBridge.getLayout());
                        ALogger.d("link_room_fight", StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("rtcExtInfo ");
                        sb6.append(rtcExtInfo);
                        ALogger.d("link_room_fight", StringBuilderCache.release(sb6));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("multiRtcInfo ");
                        sb7.append(rtcInfoMap);
                        ALogger.d("link_room_fight", StringBuilderCache.release(sb7));
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("roomLinkerInfo ");
                        sb8.append(linkerContentMap);
                        ALogger.d("link_room_fight", StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("mcuContent ");
                        sb9.append(mcuContent);
                        ALogger.d("link_room_fight", StringBuilderCache.release(sb9));
                        if (iLinkMicMessageBridge.getLinkerBaseInfo() != null) {
                            TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
                            if (TalkRoomLogUtils.LJIILLIIL().LIZ() != iLinkMicMessageBridge.getLinkerBaseInfo().getAnchorManualOpenUiLayout()) {
                                TalkRoomLogUtils.LLILIL(iLinkMicMessageBridge.getLinkerBaseInfo().getAnchorManualOpenUiLayout(), false);
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("switchSceneMessage currentManualUiLayout = ");
                                sb10.append(iLinkMicMessageBridge.getLinkerBaseInfo().getAnchorManualOpenUiLayout());
                                sb10.append(", lastManualUiLayout=");
                                sb10.append(TalkRoomLogUtils.LJIILLIIL().LIZIZ());
                                ALogger.i("AnchorManualUiLayout", StringBuilderCache.release(sb10));
                            }
                        }
                        if (iLinkMicMessageBridge.getScene() == 16) {
                            C0CFN c0cfnLIZIZ = C0CFL.LIZIZ();
                            LiveNtpUtil.currentTimeMillis();
                            c0cfnLIZIZ.getClass();
                            C0CFL.LIZLLL(iLinkMicMessageBridge);
                        }
                        if (C309430Bxq.LJJIL(iLinkMicMessageBridge) && this.k != null) {
                            if (C0Q6X.LJIIJJI()) {
                                if (!this.g && this.k.Ka() != null) {
                                    if (iLinkMicMessageBridge.getScene() == 9) {
                                        this.k.Ka().setValue(Boolean.TRUE);
                                    } else {
                                        this.k.Ka().setValue(Boolean.FALSE);
                                    }
                                }
                            } else if (this.k.Ka() != null) {
                                if (iLinkMicMessageBridge.getScene() == 9) {
                                    this.k.Ka().setValue(Boolean.TRUE);
                                } else {
                                    this.k.Ka().setValue(Boolean.FALSE);
                                }
                            }
                            if (C0Q6X.LJIILIIL() && !this.g && this.k.LJJ() != null && this.k.LJJ().getValue() != null) {
                                LLD();
                            }
                            ((C0C5B) getViewInterface()).l1(iLinkMicMessageBridge);
                        }
                        if (C309430Bxq.LJJIJIIJI(iLinkMicMessageBridge)) {
                            if (this.g) {
                                InterfaceC309910Byc.n2.getClass();
                                if (C313420CAf.LIZ() != null) {
                                    C313420CAf.LIZ().onSwitchSceneMessage(iLinkMicMessageBridge);
                                    break;
                                }
                            } else {
                                C0C58.LJIIL().LJIIZILJ(iLinkMicMessageBridge.isSupportCamera());
                                InterfaceC309940Byf.o2.getClass();
                                if (C312800C7v.LIZ() != null) {
                                    C312800C7v.LIZ().L3(iLinkMicMessageBridge);
                                    break;
                                }
                            }
                        }
                    } else {
                        ALogger.e("ttlive_link", "TYPE_SWITCH_SCENE return, cause: invalid version");
                        break;
                    }
                    break;
                case 18:
                case 19:
                    LJLLLLLL(iLinkMicMessageBridge);
                    break;
            }
            return;
        }
        if (iMessage instanceof ILinkSettingNotifyMessage) {
            ILinkSettingNotifyMessage iLinkSettingNotifyMessage = (ILinkSettingNotifyMessage) iMessage;
            C0CB7.LJJIJL(iLinkSettingNotifyMessage.toString());
            LJLLLL(iLinkSettingNotifyMessage.getSettings());
            C0C5A.LIZIZ(iLinkSettingNotifyMessage);
            if (iLinkSettingNotifyMessage.getSettings() != null && ServiceManager.getService(IInteractService.class) != null) {
                ServiceManager.getService(IInteractService.class);
                List<? extends ILinkmicSetting> value = IInteractService.linkMicSettings.getValue();
                ArrayList arrayList2 = new ArrayList();
                if (value != null) {
                    for (ILinkmicSetting iLinkmicSetting : value) {
                        if (!LJJL(iLinkSettingNotifyMessage.getSettings(), iLinkmicSetting).booleanValue()) {
                            arrayList2.add(iLinkmicSetting);
                        }
                    }
                }
                arrayList2.addAll(iLinkSettingNotifyMessage.getSettings());
                ServiceManager.getService(IInteractService.class);
                IInteractService.linkMicSettings.postValue(arrayList2);
                ((IKtvService) ServiceManager.getService(IKtvService.class)).handleSettingUpdate(KotlinTypeUtilsKt.LIZ(arrayList2));
            }
            for (ILinkmicSetting iLinkmicSetting2 : iLinkSettingNotifyMessage.getSettings()) {
                if (iLinkmicSetting2 != null) {
                    int key = iLinkmicSetting2.getKey();
                    if (key == 4) {
                        C0C07.LLIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                    } else {
                        if (key != 7) {
                            if (key == 33) {
                                LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                if (!this.g) {
                                    ToastUtil.centerToast(iLinkmicSetting2.isOpen() ? R.string.__res_0x7f119aae : R.string.__res_0x7f119aa3);
                                    C311320C2d.q.getClass();
                                    if (C310650Bzo.LIZ() != null) {
                                        C310650Bzo.LIZ().al1();
                                    }
                                }
                            } else if (key == 34) {
                                PluginProperty<Boolean> pluginProperty = C0C07.LLIIIILZ;
                                pluginProperty.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                if (!this.g) {
                                    ToastUtil.centerToast(iLinkmicSetting2.isOpen() ? R.string.__res_0x7f119b6f : R.string.__res_0x7f119b6e);
                                    pluginProperty.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                    RxBus.LIZJ().LIZ(new C312210C5o(iLinkmicSetting2.isOpen() ? 2 : 3));
                                } else {
                                    C311320C2d.q.getClass();
                                    if (C310650Bzo.LIZ() != null) {
                                        C310650Bzo.LIZ().Zk1();
                                    }
                                }
                            } else if (key == 61) {
                                VideoTalkIntegrationUtils.INSTANCE.updateAnchorEnableIntegrationLink(this.f, this.mDataCenter, iLinkmicSetting2.getValue());
                            } else if (key == 62) {
                                LLFZ(iLinkmicSetting2.isOpen());
                            } else if (key == 72) {
                                LJJLIIIJLLLLLLLZ(iLinkmicSetting2, "IM");
                            } else if (key == 73) {
                                LJLIIL(iLinkmicSetting2);
                            } else if (key == 76) {
                                SelfDisciplineContext.i.getClass();
                                C311330C2e.LJIIIZ(iLinkmicSetting2);
                            } else if (key != 77) {
                                switch (key) {
                                    case 7:
                                        break;
                                    case 24:
                                        C0C07.LLJJJIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        LLF(iLinkmicSetting2.isOpen());
                                        LLFII(iLinkmicSetting2.isOpen());
                                        LJJJLZIJ(iLinkmicSetting2.isOpen());
                                        continue;
                                    case 40:
                                        C0C07.LLJJIJIIJIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        continue;
                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                        C0C07.LJLLILLLL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        ((C0C5B) getViewInterface()).Ps0("data_voice_chat_pre_online_on", iLinkmicSetting2.isOpen());
                                        continue;
                                    case 69:
                                        if (C0Q6X.LJIIJ()) {
                                            LJLIIIL(iLinkmicSetting2);
                                            break;
                                        } else {
                                            continue;
                                        }
                                    case 82:
                                        C0C07.LLJJI.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        continue;
                                    case 93:
                                        C0C07.LLJJIJI.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        if (C0C7H.LJIIJ().LJIIL()) {
                                            ToastUtil.centerToast(iLinkmicSetting2.isOpen() ? R.string.__res_0x7f11938e : R.string.__res_0x7f11938d);
                                            break;
                                        } else {
                                            continue;
                                        }
                                    case 105:
                                        C0C07.LJFF.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        continue;
                                    case 107:
                                        LJJLIIJ(iLinkmicSetting2);
                                        continue;
                                    case 109:
                                        C0C07.LJLLJ.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        continue;
                                    case 113:
                                        C0C07.LLJLIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                        continue;
                                    default:
                                        int i = R.string.__res_0x7f11958e;
                                        switch (key) {
                                            case 9:
                                                C0C07.LLJJIJIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                ((C0C5B) getViewInterface()).Ps0("data_video_talk_apply_need_verify", iLinkmicSetting2.isOpen());
                                                continue;
                                            case 10:
                                                C0C07.LLJJ.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                break;
                                            case 11:
                                                C0C07.LLJJJ.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                ((C0C5B) getViewInterface()).Ps0("data_big_party_support_send_gift_to_linker", iLinkmicSetting2.isOpen());
                                                if (!iLinkmicSetting2.isOpen()) {
                                                    i = R.string.__res_0x7f11af13;
                                                }
                                                ToastUtil.centerToast(i);
                                                break;
                                            case 12:
                                                C0C07.LLJILJIL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                break;
                                            case 13:
                                                ((C0C5B) getViewInterface()).Ps0("data_intimate_chat_support_send_gift_to_linker", iLinkmicSetting2.isOpen());
                                                if (!iLinkmicSetting2.isOpen()) {
                                                    i = R.string.__res_0x7f11af13;
                                                }
                                                ToastUtil.centerToast(i);
                                                break;
                                            case 14:
                                                C0C07.LJLJJLL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                break;
                                            default:
                                                switch (key) {
                                                    case 16:
                                                        C0C07.LLFFF.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                        ((C0C5B) getViewInterface()).Ps0("data_voice_talk_apply_need_verify", iLinkmicSetting2.isOpen());
                                                        break;
                                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                        C0C07.LLFII.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                        break;
                                                    case 18:
                                                        ((C0C5B) getViewInterface()).Ps0("data_audio_chat_support_send_gift_to_linker", iLinkmicSetting2.isOpen());
                                                        if (!iLinkmicSetting2.isOpen()) {
                                                            i = R.string.__res_0x7f11af13;
                                                        }
                                                        ToastUtil.centerToast(i);
                                                        break;
                                                    default:
                                                        switch (key) {
                                                            case 52:
                                                                LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                                break;
                                                            case 53:
                                                                if (C0Q6W.LJJLIIIJJI()) {
                                                                    break;
                                                                } else {
                                                                    C0C07.LJZL.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                                    if (!LJLJJLL() || (iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                        break;
                                                                    } else {
                                                                        iKtvService2.enableAtmosphere(iLinkmicSetting2.isOpen());
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                            case 54:
                                                                if (C0Q6W.LJJLIIIJJI()) {
                                                                    break;
                                                                } else {
                                                                    C0C07.LLD.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                                    if (!LJLJJLL() || (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                        break;
                                                                    } else {
                                                                        iKtvService.enablePreviewSong(iLinkmicSetting2.isOpen());
                                                                        break;
                                                                    }
                                                                }
                                                            case 55:
                                                                if (C0Q6W.LJJLIIIJJI()) {
                                                                    break;
                                                                } else {
                                                                    C0C07.LLIIII.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                                                                    if (LJLJJLL()) {
                                                                        C311320C2d.q.getClass();
                                                                        if (C310650Bzo.LIZ() != null) {
                                                                            C310650Bzo.LIZ().Zk1();
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                }
                                                        }
                                                }
                                        }
                                }
                            } else {
                                C0C07.LLF.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                            }
                        }
                        C0C07.LLIIZ.LIZIZ(Boolean.valueOf(iLinkmicSetting2.isOpen()));
                    }
                }
            }
            return;
        }
        if (iMessage instanceof ILinkMicOfficialChannelNotifyMessage) {
            int intType = ((ILinkMicOfficialChannelNotifyMessage) iMessage).getIntType();
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("received mic room channel notify msg : type ");
            sb11.append(intType);
            ALogger.d("ttlive_multi_mic_room", StringBuilderCache.release(sb11));
            if (intType == 1 && this.g && ((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() == 0) {
                int iLIZJ = ((C0C5B) getViewInterface()).LIZJ();
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("current mode is ");
                sb12.append(iLIZJ);
                ALogger.d("ttlive_multi_mic_room", StringBuilderCache.release(sb12));
                if (iLIZJ == 0) {
                    C0C58.LJIIL().LJI = true;
                    ALogger.d("ttlive_multi_mic_room", "init video talk room with dynamic window");
                    LJJJJL(3, 7, 8, 0, "auto", false, true, false, true);
                    return;
                }
                if (iLIZJ == 32) {
                    boolean zLIZJ = C309840ByV.LIZJ();
                    int iLJJJ = C309430Bxq.LJJJ();
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("onlineGuestCount ");
                    sb13.append(iLJJJ);
                    sb13.append(" isDynamicFloatWindow ");
                    sb13.append(zLIZJ);
                    ALogger.d("ttlive_multi_mic_room", StringBuilderCache.release(sb13));
                    if (iLJJJ == 0 && !zLIZJ) {
                        InterfaceC309910Byc.n2.getClass();
                        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ != null) {
                            C0C58.LJIIL().LJI = true;
                            interfaceC309910BycLIZ.Ge(8, 7, "mic_room", true, true);
                            ALogger.d("ttlive_multi_mic_room", "switch to dynamic window in video talk");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            long guidelineType = iLinkMicGuideMessageBridge.getGuidelineType();
            if (guidelineType == 3) {
                if (this.g) {
                    return;
                }
                ((C0C5B) getViewInterface()).BN();
                return;
            } else if (guidelineType == 5) {
                ICreateGroupChatGuideContent createGroupChatGuideContent = iLinkMicGuideMessageBridge.getCreateGroupChatGuideContent();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractGroupDialog(((IWidget) getViewInterface()).getContext(), true, createGroupChatGuideContent.getHeaderText(), createGroupChatGuideContent.getBodyText(), null, "", ""));
                return;
            } else {
                if (guidelineType == 6) {
                    IJoinGroupChatGuideContent joinGroupChatGuideContent = iLinkMicGuideMessageBridge.getJoinGroupChatGuideContent();
                    if (joinGroupChatGuideContent.getGroup_type() == ILinkMicGuideMessageBridge.GroupType.KtvGroup.getValue()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractGroupDialog(((IWidget) getViewInterface()).getContext(), false, joinGroupChatGuideContent.getHeaderText(), joinGroupChatGuideContent.getBodyText(), joinGroupChatGuideContent.getIconsList(), joinGroupChatGuideContent.getConversationID(), joinGroupChatGuideContent.getConversationShortID().toString()));
                    return;
                }
                return;
            }
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            LJJLJLI(iLinkerMessageBridge);
            if (iLinkerMessageBridge.getType() != 27) {
                if (iLinkerMessageBridge.getType() == 35 && (this.g || ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isTalkRoomAdmin())) {
                    LinkerDegradeAlertContent linkerDegradeAlertContent = iLinkerMessageBridge.getLinkerDegradeAlertContent();
                    if (linkerDegradeAlertContent != null) {
                        String degrade_content = linkerDegradeAlertContent.getDegrade_content();
                        if (!TextUtils.isEmpty(degrade_content)) {
                            try {
                                if ("ktv_singing_alert".equals(new JSONObject(degrade_content).optString("key"))) {
                                    ToastUtil.centerToast("检测到当前演唱嘉宾卡顿严重，是否先切歌并提醒他稍后再试？");
                                    return;
                                }
                                return;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.im.lin55", "ome", "org/json/JSONException", ProfileManager.VERSION);
                                ALogger.e(getLogTag(), "strDegradeContent parse json error");
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (iLinkerMessageBridge.getType() == 39 || iLinkerMessageBridge.getType() == 40) {
                    ILinkerInvitePrepareContent linkerInvitePrepareContent = iLinkerMessageBridge.getLinkerInvitePrepareContent();
                    if (linkerInvitePrepareContent != null && (z = this.g)) {
                        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
                        if (videoRoomPreApplyLinkUtils.videoRoomCanPreApplyEntrance(this.mDataCenter, this.f, z)) {
                            if (linkerInvitePrepareContent.getCount() > 0) {
                                strValueOf = linkerInvitePrepareContent.getCount() > 99 ? "99+" : String.valueOf(linkerInvitePrepareContent.getCount());
                            }
                            this.mDataCenter.lambda$put$1("data_video_talk_dot_with_number_show", strValueOf);
                            videoRoomPreApplyLinkUtils.setPreMessageNumberDotCount(strValueOf);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iLinkerMessageBridge.getType() == 46) {
                    int iLIZJ2 = ((C0C5B) getViewInterface()).LIZJ();
                    if (C270180Abd.LIZ(iLIZJ2, 32) || C270180Abd.LIZ(iLIZJ2, 2)) {
                        C0C58.LJIIL().LJJJ = iLinkerMessageBridge.getLinkerResumeAudienceContent();
                        return;
                    }
                    return;
                }
                if (iLinkerMessageBridge.getType() == 53) {
                    LJJLIIIJJIZ(iLinkerMessageBridge);
                    return;
                }
                if (iLinkerMessageBridge.getType() == 57) {
                    LJJZZIII(iLinkerMessageBridge);
                    return;
                }
                if (iLinkerMessageBridge.getType() == 58) {
                    LJL(iLinkerMessageBridge);
                    return;
                }
                if (iLinkerMessageBridge.getType() == 59) {
                    LJJLIIIJL(iLinkerMessageBridge);
                    return;
                }
                if (iLinkerMessageBridge.getType() == 54) {
                    ILinkerUILayoutChangeContent linkerUILayoutChangeContent = iLinkerMessageBridge.getLinkerUILayoutChangeContent();
                    if (linkerUILayoutChangeContent != null) {
                        ((C0C5B) getViewInterface()).Ns0((int) linkerUILayoutChangeContent.getUiLayout());
                        return;
                    }
                    return;
                }
                if (iLinkerMessageBridge.getType() == 67) {
                    LJLZ(iLinkerMessageBridge);
                    return;
                }
                if (iLinkerMessageBridge.getType() == 68) {
                    if (iLinkerMessageBridge.getAudienceWaitingListChangeContent() != null) {
                        C0C58 c0c58LJIIL = C0C58.LJIIL();
                        int totalWaitingCount = iLinkerMessageBridge.getAudienceWaitingListChangeContent().getTotalWaitingCount();
                        if ("waiting_list_change_message" == "apply") {
                            c0c58LJIIL.LJIIIIZZ = totalWaitingCount;
                        }
                        c0c58LJIIL.LJII = totalWaitingCount;
                        return;
                    }
                    return;
                }
                if (iLinkerMessageBridge.getType() == 71 && C0C5I.LIZ.getValue().booleanValue()) {
                    if (iLinkerMessageBridge.getLinkerClientUIInfoChangeContent() != null && iLinkerMessageBridge.getLinkerClientUIInfoChangeContent().getClientUIInfo() != null && iLinkerMessageBridge.getLinkerClientUIInfoChangeContent().getClientUIInfo().getUiFeatureList() != null) {
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append("CLIENT_UI_INFO_CHANGE, new clientUIInfo#uiFeatureList data: ");
                        sb14.append(iLinkerMessageBridge.getLinkerClientUIInfoChangeContent().getClientUIInfo().getUiFeatureList());
                        ALogger.d("LinkControlPresenter", StringBuilderCache.release(sb14));
                    } else {
                        ALogger.e("LinkControlPresenter", "CLIENT_UI_INFO_CHANGE, new data is null");
                    }
                    if (this.f.isLiveTypeAudio()) {
                        ((C0C5B) getViewInterface()).r(iLinkerMessageBridge.getLinkerClientUIInfoChangeContent());
                        return;
                    }
                    if (this.g) {
                        InterfaceC309910Byc.n2.getClass();
                        if (C313420CAf.LIZ() != null) {
                            C313420CAf.LIZ().M(iLinkerMessageBridge.getLinkerClientUIInfoChangeContent());
                            return;
                        }
                        return;
                    }
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        C312800C7v.LIZ().M(iLinkerMessageBridge.getLinkerClientUIInfoChangeContent());
                        return;
                    }
                    return;
                }
                return;
            }
            if (C0Q6X.LJII() && !this.n) {
                this.n = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LinkUserFollowGuideDialog(((IWidget) getViewInterface()).getContext(), (LifecycleOwner) getViewInterface(), iLinkerMessageBridge.getMFollowStrongGuideContent(), this.l, this));
                LJLLJ(iLinkerMessageBridge.getMFollowStrongGuideContent());
                return;
            }
            return;
        }
        if (iMessage instanceof IVoiceLiveThemeMessage) {
            IVoiceLiveThemeMessage iVoiceLiveThemeMessage = (IVoiceLiveThemeMessage) iMessage;
            if (iVoiceLiveThemeMessage.getVoiceLiveTheme() != null && iVoiceLiveThemeMessage.getVoiceLiveTheme().isRealTimeChorusTheme() && C0Q6X.LJIIL()) {
                iVoiceLiveThemeMessage.setBgType(100);
                iVoiceLiveThemeMessage.getVoiceLiveTheme().setBgType(100);
            }
            C0Q7B themeManager = ((IInteractService) ServiceManager.getService(IInteractService.class)).getThemeManager(this.g);
            if (themeManager != null && iVoiceLiveThemeMessage.getVoiceLiveTheme() != null) {
                if (iVoiceLiveThemeMessage.getBgType() == 3 || iVoiceLiveThemeMessage.getBgType() == 4) {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("IM,type:");
                    sb15.append(iVoiceLiveThemeMessage.getBgType());
                    sb15.append(",theme:");
                    sb15.append(iVoiceLiveThemeMessage.getVoiceLiveTheme());
                    ALogger.i("[VideoTalk]LinkControlPresenter", StringBuilderCache.release(sb15));
                    IVoiceLiveTheme voiceLiveTheme = iVoiceLiveThemeMessage.getVoiceLiveTheme();
                    if (voiceLiveTheme != null) {
                        voiceLiveTheme.setFromPush(true);
                        themeManager.LIZJ(iVoiceLiveThemeMessage.getVoiceLiveTheme(), iVoiceLiveThemeMessage.getBgType());
                        if (this.g) {
                            themeManager.LJII(iVoiceLiveThemeMessage.getBgType());
                        }
                        this.f.setVoiceLiveTheme(voiceLiveTheme);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkMicBigEventMessage) {
            LJJLL((ILinkMicBigEventMessage) iMessage);
            return;
        }
        if (iMessage instanceof IRoomIntroMessage) {
            C311330C2e c311330C2e = SelfDisciplineContext.i;
            String intro = ((IRoomIntroMessage) iMessage).getIntro();
            c311330C2e.getClass();
            C311330C2e.LJIIIIZZ(intro);
            return;
        }
        if (iMessage instanceof IControlMessageBridge) {
            LJJZ();
            return;
        }
        if (iMessage instanceof ILinkmicProfitMessage) {
            ILinkmicProfitMessage iLinkmicProfitMessage = (ILinkmicProfitMessage) iMessage;
            if (iLinkmicProfitMessage.getMsgType() == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_GiftRecipient.getValue()) {
                LJJLIIIJLJLI(iLinkmicProfitMessage.getLinkmicGiftRecipientContent());
                return;
            }
            if (iLinkmicProfitMessage.getMsgType() == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_GameBarrageStart.getValue()) {
                ILinkmicGameBarrageStartContent gameBarrageStartContent = iLinkmicProfitMessage.getGameBarrageStartContent();
                if (gameBarrageStartContent != null && gameBarrageStartContent.getGameInfo() != null) {
                    this.mDataCenter.lambda$put$1("data_linkmic_game_state", new C0CHJ(true, gameBarrageStartContent.getGameInfo().getGameId(), gameBarrageStartContent.getGameInfo().getGameCategory(), Integer.valueOf(gameBarrageStartContent.getGameInfo().getRunningType()), Integer.valueOf(gameBarrageStartContent.getGameInfo().getPublicStreamType()), gameBarrageStartContent.getAudienceToast(), gameBarrageStartContent.getKickOutUserIds(), gameBarrageStartContent.getTargetUiLayout(), 1));
                    return;
                }
                return;
            }
            if (iLinkmicProfitMessage.getMsgType() == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_GameBarrageStop.getValue()) {
                ILinkmicGameBarrageStopContent gameBarrageStopContent = iLinkmicProfitMessage.getGameBarrageStopContent();
                if (gameBarrageStopContent != null && gameBarrageStopContent.getGameInfo() != null) {
                    this.mDataCenter.lambda$put$1("data_linkmic_game_state", new C0CHJ(false, gameBarrageStopContent.getGameInfo().getGameId(), gameBarrageStopContent.getGameInfo().getGameCategory(), Integer.valueOf(gameBarrageStopContent.getGameInfo().getRunningType()), Integer.valueOf(gameBarrageStopContent.getGameInfo().getPublicStreamType()), null, null, 0L, 2));
                    return;
                }
                return;
            }
            if (iLinkmicProfitMessage.getMsgType() == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleCheckIn.getValue()) {
                this.mDataCenter.lambda$put$1("link_audio_subtitle_receive_check_in_message", Boolean.TRUE);
                return;
            }
            return;
        }
        if (iMessage instanceof ResidentGuestMessage) {
            LJLI((ResidentGuestMessage) iMessage);
        }
    }

    public final void LJLILLLLZI() {
        LJJJJLI(true, 0, false, false, "", false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        C0C7H.LJIIJ().LJIIIZ(this.z);
        C0C7H.LJIIJ().LJIIIZ(this.y);
        this.e.clear();
        super.detachView();
    }

    public final void LJJLIIIIJ() {
        IRoom iRoom = this.f;
        if (iRoom != null && iRoom.getBaseOwner() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) LJLJLLL().as(autoDisposeWithTransformer())).LIZJ(new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 10), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 11));
        }
    }

    public final void LJJZ() {
        C0Q7B themeManager;
        if (this.g || (themeManager = ((IInteractService) ServiceManager.getService(IInteractService.class)).getThemeManager(false)) == null) {
            return;
        }
        Lazy<VideoLiveThemeReporter> lazy = VideoLiveThemeReporter.LJFF;
        lazy.getValue().LIZ = false;
        VideoLiveThemeReporter value = lazy.getValue();
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ = themeManager.LJIIIZ(3);
        if (iVoiceLiveThemeLJIIIZ == null) {
            return;
        }
        iVoiceLiveThemeLJIIIZ.setChangeByAnchor(true);
        value.onThemeEnd(iVoiceLiveThemeLJIIIZ);
    }

    public final boolean LJLJJLL() {
        if (this.k.LJJ() != null && this.k.LJJ().getValue() != null && this.k.LJJ().getValue().LJJIII() != null && this.k.LJJ().getValue().LJJIII().LIZ == 9) {
            return true;
        }
        return false;
    }

    public final boolean LJLJL() {
        if (this.k.LJJ() != null && this.k.LLIIZ().getValue() != null && this.k.LLIIZ().getValue().LJJIII() != null && this.k.LLIIZ().getValue().LJJIII().LIZ == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJLJLJ() {
        if (this.k.LJJ() != null && this.k.LJJ().getValue() != null && this.k.LJJ().getValue().LJJIII() != null && this.k.LJJ().getValue().LJJIII().LIZ == 0) {
            return true;
        }
        return false;
    }

    public final Single<C12M5<IAudienceSetting>> LJLJLLL() {
        return ((LinkApi) LiveClient.get().getService(LinkApi.class)).getSetting(this.f.getId(), this.f.getBaseOwner().getSecUid(), Long.valueOf(KtExtFunsKt.parseLong(this.f.getBaseOwner().getIdString())), this.f.getBaseOwner().getIdString());
    }

    public final void LJLL() {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && ((Integer) dataCenter.get("cmd_init_video_talk_room_with_pending_play_mode", (String) (-1))).intValue() >= 0) {
            this.mDataCenter.lambda$put$1("cmd_init_video_talk_room_with_pending_play_mode", -1);
        }
    }

    public final void LJZ() {
        if (this.A) {
            return;
        }
        this.A = true;
        ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getPrepareApplyList(this.f.getRoomId(), "", 8).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS94S0100000_6(this, 257), new AConsumerS94S0100000_6(this, 258));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.17yo] */
    public final void LJJLIIIJ() {
        IRoom iRoom = this.f;
        if (iRoom != null && iRoom.getBaseOwner() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = C21248617yr.LIZLLL(IAudienceSetting.class);
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForSettings$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<IAudienceSetting> singleEmitter) {
                    WRDSSettingItem wRDSSettingItem;
                    Observable<T> observableLIZLLL;
                    Observable<T> observableTake;
                    Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                    C0PZH c0pzh = c0pzhLIZIZ;
                    if (c0pzh != null && (wRDSSettingItem = (WRDSSettingItem) c0pzh.d.LIZ(c0pzh, C0PZH.e[1])) != null && (observableLIZLLL = wRDSSettingItem.LIZLLL(0L, LinkWRDSHelper.LIZJ())) != null && (observableTake = observableLIZLLL.take(1L)) != null) {
                        observableTake.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis2, (long) objectRef, (Ref.ObjectRef<IAudienceSetting>) singleEmitter, (SingleEmitter<IAudienceSetting>) 23), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis2, (long) singleEmitter, (SingleEmitter<NewPlayerInfoListData>) objectRef, (Ref.ObjectRef<NewPlayerInfoListData>) 24), 217));
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            ((InterfaceC1419010mvA) singleCreate.as(autoDisposeWithTransformer())).LIZJ(new AConsumerS94S0100000_6(this, 253), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 9));
        }
    }

    public final void LJLLI() {
        String enterMethod;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter == null) {
            return;
        }
        int iIntValue = ((Integer) dataCenter.get("cmd_init_video_talk_room_with_pending_play_mode", (String) (-1))).intValue();
        if (iIntValue < 0) {
            FastStartKtvVideoModel fastStartKtvVideoModel = this.o;
            if (fastStartKtvVideoModel != null && fastStartKtvVideoModel.getKtvType() != null) {
                iIntValue = this.o.getKtvType().intValue();
                enterMethod = this.o.getEnterMethod();
            } else {
                return;
            }
        } else {
            enterMethod = null;
        }
        if (iIntValue >= 0) {
            this.mDataCenter.lambda$put$1("cmd_open_play_mode_after_linkin", new Pair(Integer.valueOf(iIntValue), enterMethod));
            this.mDataCenter.lambda$put$1("cmd_init_video_talk_room_with_pending_play_mode", -1);
        }
    }

    public final void LLD() {
        int i;
        ClientUIInfo clientUIInfoLIZ;
        int i2;
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = this.k.LJJ();
        if (interfaceC1702406epLJJ != null && interfaceC1702406epLJJ.getValue() != null) {
            C312290C5w c312290C5wLJJIII = interfaceC1702406epLJJ.getValue().LJJIII();
            if (c312290C5wLJJIII != null) {
                i = c312290C5wLJJIII.LIZ;
                i2 = c312290C5wLJJIII.LIZIZ;
                List<Integer> list = c312290C5wLJJIII.LIZJ;
                if (list != null) {
                    arrayList.addAll(list);
                }
                clientUIInfoLIZ = c312290C5wLJJIII.LIZ();
            } else {
                i = 0;
                clientUIInfoLIZ = null;
                i2 = 0;
            }
            interfaceC1702406epLJJ.getValue().LIZLLL(new C312290C5w(i, i2, arrayList, false, false, clientUIInfoLIZ));
        }
    }

    public final void LJLJI(String str) {
        LJJJJLI(false, 0, false, false, str, false);
    }

    public final void LLFII(boolean z) {
        if (this.g && z) {
            this.mDataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", Boolean.TRUE);
        }
    }

    public static void LJJJJZ(Throwable th) {
        String prompt;
        if ((th instanceof CustomApiServerException) && (prompt = ((ApiServerException) th).getPrompt()) != null && !prompt.isEmpty()) {
            ToastUtil.centerToast(prompt);
        }
    }

    public static void LJLLLLLL(ILinkMicMessageBridge iLinkMicMessageBridge) {
        ALogger.i("LinkControlPresenter", String.format("onReceivedGameRtcRoomMessage, messageType: %s", Long.valueOf(iLinkMicMessageBridge.getType())));
        iLinkMicMessageBridge.getType();
        iLinkMicMessageBridge.getType();
    }

    public static void LLF(boolean z) {
        int i;
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isAdmin()) {
            if (z) {
                i = R.string.__res_0x7f118e01;
            } else {
                i = R.string.__res_0x7f118e00;
            }
            ToastUtil.centerToast(i);
        }
    }

    public static void LJJLIIIJLJLI(ILinkmicGiftRecipientContent iLinkmicGiftRecipientContent) {
        String str = String.format("handleGiftRecipientContent: %s", Arrays.copyOf(new Object[]{iLinkmicGiftRecipientContent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.i("LinkControlPresenter", str);
        if (iLinkmicGiftRecipientContent != null) {
            IMiddlewareGiftCoreService iMiddlewareGiftCoreService = (IMiddlewareGiftCoreService) ServiceManager.LJIIJ(IMiddlewareGiftCoreService.class);
            String giftRecipientUserIdStr = ILinkmicGiftRecipientContentKt.getGiftRecipientUserIdStr(iLinkmicGiftRecipientContent);
            if (giftRecipientUserIdStr == null) {
                giftRecipientUserIdStr = "";
            }
            iMiddlewareGiftCoreService.registerRecommendReceiver(giftRecipientUserIdStr, String.valueOf(iLinkmicGiftRecipientContent.getReason()), iLinkmicGiftRecipientContent.getExtra(), iLinkmicGiftRecipientContent.getExtra());
        }
    }

    public static void LJLIIL(ILinkmicSetting iLinkmicSetting) {
        int last_fight_duration_by_anchor;
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getTeamFightConfigContent() != null && (last_fight_duration_by_anchor = (int) iLinkmicSetting.getContent().getTeamFightConfigContent().getLast_fight_duration_by_anchor()) > 0) {
            PluginProperty<Integer> pluginProperty = C0C07.LLILII;
            Integer numValueOf = Integer.valueOf(last_fight_duration_by_anchor);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
        }
    }

    public final void LJJJLZIJ(boolean z) {
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isAdmin() && !z) {
            this.mDataCenter.lambda$put$1("data_interact_number_dot_show", "");
            this.mDataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
            this.mDataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
            VideoRoomPreApplyLinkUtils.INSTANCE.setPreMessageNumberDotCount("");
        }
    }

    public final void LJLJJI(boolean z) {
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().LJLJJLL(2)) {
            this.mDataCenter.lambda$put$1("cmd_force_close_linkin_before_videotalk", Boolean.TRUE);
            C0C7H.LJIIJ().LJI(this.y);
        } else {
            LJJJJLI(false, 3, false, z, "", false);
        }
    }

    public final void LJLZ(ILinkerMessageBridge iLinkerMessageBridge) {
        C0A1S linkerInitChatRoomContent = iLinkerMessageBridge.getLinkerInitChatRoomContent();
        ALogger.i("LinkControlPresenter", String.format("onReceivedInitChatRoomMessage, message: %s", linkerInitChatRoomContent));
        if (linkerInitChatRoomContent != null) {
            LJJJJL(0, linkerInitChatRoomContent.e, linkerInitChatRoomContent.d, linkerInitChatRoomContent.c, "init_chat_room_by_server", false, true, false, false);
        }
    }

    public static void LJJLIIIJJI(ILinkmicSetting iLinkmicSetting) {
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent() != null) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJJIIZI;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            PluginProperty<Integer> pluginProperty2 = C0C07.LJJIFFI;
            Integer numValueOf = Integer.valueOf((int) iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent().getLimitedTime());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = C0C07.LJJI;
            Integer numValueOf2 = Integer.valueOf((int) iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent().getPaidCount());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, numValueOf2);
            return;
        }
        PluginProperty<Boolean> pluginProperty4 = C0C07.LJJIIZI;
        Boolean bool2 = Boolean.FALSE;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, bool2);
    }

    public static void LJJLIIJ(ILinkmicSetting iLinkmicSetting) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getGuestLinkContent() != null) {
            C2597109zq guestLinkContent = iLinkmicSetting.getContent().getGuestLinkContent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleGuestLinkSetting: ");
            sb.append(guestLinkContent);
            ALogger.i("LinkControlPresenter", StringBuilderCache.release(sb));
            boolValueOf = Boolean.valueOf(guestLinkContent.e);
            boolValueOf2 = Boolean.valueOf(guestLinkContent.f);
        } else {
            ALogger.e("LinkControlPresenter", "handleGuestLinkSetting failed");
            boolValueOf = Boolean.FALSE;
            boolValueOf2 = boolValueOf;
        }
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJLIIIJLLLLLLLZ;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Boolean> pluginProperty2 = C0C07.LLJL;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, boolValueOf2);
        if (C299980Bib.Zk1() != null) {
            C299980Bib.Zk1().isOpen().setValue(boolValueOf);
        }
    }

    public static void LJJLIL(ILinkmicSetting iLinkmicSetting) {
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent() != null) {
            PluginProperty<Boolean> pluginProperty = C0C07.LLIILII;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            PluginProperty<Integer> pluginProperty2 = C0C07.LJJIJIIJI;
            Integer numValueOf = Integer.valueOf((int) iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent().getLimitedTime());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = C0C07.LJJIJ;
            Integer numValueOf2 = Integer.valueOf((int) iLinkmicSetting.getContent().getNormalPaidLinkmicSettingContent().getPaidCount());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, numValueOf2);
            return;
        }
        PluginProperty<Boolean> pluginProperty4 = C0C07.LLIILII;
        Boolean bool2 = Boolean.FALSE;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, bool2);
    }

    public static void LJJZZI(ILinkmicSetting iLinkmicSetting) {
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getNormalPaidLinkmicDescContent() != null) {
            PluginProperty<Boolean> pluginProperty = C0C07.LLILZIL;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            PluginProperty<INormalPaidLinkmicDescContent> pluginProperty2 = C0C07.LLILZLL;
            INormalPaidLinkmicDescContent normalPaidLinkmicDescContent = iLinkmicSetting.getContent().getNormalPaidLinkmicDescContent();
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, normalPaidLinkmicDescContent);
            return;
        }
        PluginProperty<Boolean> pluginProperty3 = C0C07.LLILZIL;
        Boolean bool2 = Boolean.FALSE;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool2);
        PluginProperty<INormalPaidLinkmicDescContent> pluginProperty4 = C0C07.LLILZLL;
        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(INormalPaidLinkmicDescContent.class);
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, interfaceC21248317yoLIZLLL);
    }

    public static void LJLLJ(ILinkerFollowStrongGuideContent iLinkerFollowStrongGuideContent) {
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLJLLL(currentScene, map);
        TalkRoomLogUtils.LJLIL(Integer.valueOf(currentScene), map);
        TalkRoomLogUtils.LLIIIILZ(iLinkerFollowStrongGuideContent.getFromUserType(), map);
        map.put("action_type", "click");
        map.put("to_user_id", iLinkerFollowStrongGuideContent.getUser().getIdString());
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_follow_popup_show", map, new C274780Aj3(), IRoom.class);
    }

    public final void LJJLJ(ILinkmicSetting iLinkmicSetting) {
        if ((!this.f1432m || !LJLJLJ()) && iLinkmicSetting.getContent() != null && !LJLJJLL() && iLinkmicSetting.getContent().getKtvComponentContent() != null && iLinkmicSetting.getContent().getKtvComponentContent().getStatus() == IKTVComponentContent.SwitchStatus.SWITCH_ON.getValue() && Boolean.valueOf(((IKtvService) ServiceManager.getService(IKtvService.class)).isKtvComponentV2Enable()).booleanValue()) {
            ((IKtvService) ServiceManager.getService(IKtvService.class)).sendKtvComponentV2Command((InterfaceC269810Ab2) ((IKtvService) ServiceManager.getService(IKtvService.class)).createKtvCommand(1, null, "auto", null, Boolean.FALSE, null, 2));
        }
    }

    public final void LJJLJLI(ILinkerMessageBridge iLinkerMessageBridge) {
        int type = (int) iLinkerMessageBridge.getType();
        if (!this.g) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            if (type == 2 || type == 13 || (type == 7 && iLinkerMessageBridge.getLeave() != null && Objects.equals(currentUserIdStr, iLinkerMessageBridge.getLeave().getUserIdStr()))) {
                RxBus.LIZJ().LIZ(new C312220C5p());
            }
        }
    }

    public final void LJLI(ResidentGuestMessage residentGuestMessage) {
        C2587309yG c2587309yG;
        Boolean bool;
        Boolean bool2;
        Integer num = residentGuestMessage.b;
        if (num != null) {
            if (num.intValue() == 1) {
                C2587309yG c2587309yG2 = residentGuestMessage.c;
                if (c2587309yG2 != null && (bool2 = c2587309yG2.b) != null) {
                    this.mDataCenter.lambda$put$1("data_has_resident_guest_allow", bool2);
                    if (bool2.booleanValue()) {
                        C1673506aA.LIZJ().LIZJ(this.c, ToolbarButton.PERMANENT_CHAT_GUEST);
                        return;
                    } else {
                        C1673506aA.LIZJ().LJFF(this.c, ToolbarButton.PERMANENT_CHAT_GUEST);
                        return;
                    }
                }
                return;
            }
            if (num.intValue() != 2 || (c2587309yG = residentGuestMessage.d) == null || (bool = c2587309yG.b) == null) {
                return;
            }
            this.mDataCenter.lambda$put$1("data_has_resident_chat_room_allow", bool);
            if (bool.booleanValue()) {
                C1673506aA.LIZJ().LIZJ(this.d, ToolbarButton.PERMANENT_CHAT_ROOM);
            } else {
                C1673506aA.LIZJ().LJFF(this.d, ToolbarButton.PERMANENT_CHAT_ROOM);
            }
        }
    }

    public final void LJLLILLLL(long j) {
        if (getViewInterface() == 0 || this.h) {
            return;
        }
        this.h = true;
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJJI(0, 0, "resume_live");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC918970Zue) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLinkmicInfoWithRtcInfo(Long.valueOf(j)).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 7), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLFZ(boolean z) {
        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
        if (!videoRoomPreApplyLinkUtils.labGroupOne(this.f)) {
            return;
        }
        if (this.g) {
            videoRoomPreApplyLinkUtils.updateAnchorPreApplyLink(this.f, z);
            return;
        }
        videoRoomPreApplyLinkUtils.updateAudiencePreApplyLink(this.mDataCenter, this.f, z);
        DataCenter dataCenter = this.mDataCenter;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) dataCenter.get("data_audience_pre_linkmic_waiting", (String) bool)).booleanValue();
        if (z || ((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 1 || !zBooleanValue) {
            return;
        }
        C0C7H.LJIIJ().LJIILL(0);
        this.mDataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", bool);
    }

    public void onEvent(C0BYY c0byy) {
        if (getViewInterface() == 0) {
            return;
        }
        int i = c0byy.LIZ;
        if (i != 1) {
            if (i == 4 && this.g && ((C0C5B) getViewInterface()).LIZJ() == 0 && VideoRoomPreApplyLinkUtils.INSTANCE.videoRoomCanPreApplyEntrance(this.mDataCenter, this.f, this.g) && this.i == LiveMode.VIDEO) {
                LJLJI("pre_apply");
                return;
            }
            return;
        }
        ((C0C5B) getViewInterface()).Ys();
    }

    public static void LJLIIIL(ILinkmicSetting iLinkmicSetting) {
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getRoomBattleSettingContent() != null) {
            PluginProperty<Long> pluginProperty = C0C07.LLII;
            Long lValueOf = Long.valueOf(iLinkmicSetting.getContent().getRoomBattleSettingContent().getBattleDuration());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
            PluginProperty<Boolean> pluginProperty2 = C0C07.LLIIIJ;
            Boolean boolValueOf = Boolean.valueOf(iLinkmicSetting.getContent().getRoomBattleSettingContent().getAcceptInvite());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf);
            PluginProperty<Boolean> pluginProperty3 = C0C07.LLIIIZ;
            Boolean boolValueOf2 = Boolean.valueOf(iLinkmicSetting.getContent().getRoomBattleSettingContent().getOnlyAcceptFollowingInvite());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf2);
            PluginProperty<Boolean> pluginProperty4 = C0C07.LLIIJI;
            Boolean boolValueOf3 = Boolean.valueOf(iLinkmicSetting.getContent().getRoomBattleSettingContent().getAcceptInviteLessThanThreeUser());
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf3);
            PluginProperty<String> pluginProperty5 = LiveInfraPluginProperties.LINK_ROOM_FIGHT_SETTING_INTRO_CONTENT;
            String introContent = iLinkmicSetting.getContent().getRoomBattleSettingContent().getIntroContent();
            pluginProperty5.getClass();
            C289910BHu.LJ(pluginProperty5, introContent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleRoomBattleConfig content ");
            sb.append(iLinkmicSetting.getContent().getRoomBattleSettingContent());
            sb.append("stack ");
            sb.append(Log.getStackTraceString(new Throwable()));
            ALogger.i("LinkControlPresenter", StringBuilderCache.release(sb));
            if (iLinkmicSetting.getContent().getRoomBattleSettingContent().getRoomBattleThemeParam() != null) {
                long themeId = iLinkmicSetting.getContent().getRoomBattleSettingContent().getRoomBattleThemeParam().getThemeId();
                PluginProperty<Long> pluginProperty6 = C0C07.LLIIJLIL;
                Long lValueOf2 = Long.valueOf(themeId);
                pluginProperty6.getClass();
                C289910BHu.LJ(pluginProperty6, lValueOf2);
                String themeTitle = iLinkmicSetting.getContent().getRoomBattleSettingContent().getRoomBattleThemeParam().getThemeTitle();
                PluginProperty<String> pluginProperty7 = C0C07.LLIIL;
                pluginProperty7.getClass();
                C289910BHu.LJ(pluginProperty7, themeTitle);
            }
        }
    }

    public final void LJJLIIIJL(ILinkerMessageBridge linkerMessage) throws JSONException {
        String strLJJIII;
        if (!((Boolean) C0Q6W.S.getValue(null, C0Q6W.LIZ[276])).booleanValue()) {
            return;
        }
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent = linkerMessage.getLinkerConfirmUnsilenceContent();
        if (linkerConfirmUnsilenceContent != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg_id", linkerMessage.getMessageId());
            jSONObject.put("from_user_id", LinkerConfirmUnsilenceContentKt.getFromUserId(linkerConfirmUnsilenceContent));
            jSONObject.put("from_room_id", linkerConfirmUnsilenceContent.getFromRoomId());
            C0CKT.LJIJJ(LinkMonitorData.ReceiveConfirmUnsilenceMsgMonitorData, jSONObject, 0, null, false, 28);
        }
        if (linkerMessage.getLinkerConfirmUnsilenceContent() != null) {
            strLJJIII = linkerMessage.getLinkerConfirmUnsilenceContent().getToast();
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b25f);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(((IWidget) getViewInterface()).getContext(), 4);
        builder.LIZ.LIZLLL = strLJJIII;
        builder.LIZIZ(0, R.string.__res_0x7f11a1b2, new ACListenerS242S0200000_6(linkerMessage, this, 23));
        builder.LIZIZ(1, R.string.__res_0x7f11a272, new ACListenerS241S0200000_5(this, linkerMessage, 1));
        builder.LJII();
    }

    public final void LJJZZIII(ILinkerMessageBridge linkerMessage) throws JSONException {
        FragmentManager supportFragmentManager;
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        LinkerPrepareInviteContent linkerPrepareInviteContent = linkerMessage.getLinkerPrepareInviteContent();
        if (linkerPrepareInviteContent != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg_id", linkerMessage.getMessageId());
            jSONObject.put("from_room_id", linkerPrepareInviteContent.getFromRoomId());
            jSONObject.put("from_user_id", LinkerPrepareInviteContentKt.getFromUserId(linkerPrepareInviteContent));
            jSONObject.put("to_user_id", LinkerPrepareInviteContentKt.getToUserId(linkerPrepareInviteContent));
            jSONObject.put("source", linkerPrepareInviteContent.getSource());
            C0CKT.LJIJJ(LinkMonitorData.ReceivePrepareInviteMsgMonitorData, jSONObject, 0, null, false, 28);
        }
        C312160C5j c312160C5j = LinkmicBePrepareInvitedDialog.Companion;
        IRoom iRoom = this.f;
        c312160C5j.getClass();
        LinkmicBePrepareInvitedDialog linkmicBePrepareInvitedDialog = new LinkmicBePrepareInvitedDialog();
        linkmicBePrepareInvitedDialog.setRoom(iRoom);
        linkmicBePrepareInvitedDialog.setMLinkerMessage(linkerMessage);
        if (C0C5D.LIZ(((IWidget) getViewInterface()).getContext()) != null && (supportFragmentManager = C0C5D.LIZ(((IWidget) getViewInterface()).getContext()).getSupportFragmentManager()) != null) {
            linkmicBePrepareInvitedDialog.show(supportFragmentManager, "LinkmicBePrepareInvitedDialog");
        }
    }

    public final void LJL(ILinkerMessageBridge iLinkerMessageBridge) throws JSONException {
        if (iLinkerMessageBridge.getLinkerPrepareReplyContent() != null) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            LinkerPrepareReplyContent linkerPrepareReplyContent = iLinkerMessageBridge.getLinkerPrepareReplyContent();
            if (linkerPrepareReplyContent != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg_id", iLinkerMessageBridge.getMessageId());
                jSONObject.put("from_user_id", LinkerPrepareReplyContentKt.getFromUserId(linkerPrepareReplyContent));
                jSONObject.put("from_room_id", linkerPrepareReplyContent.getFromRoomId());
                jSONObject.put("to_user_id", LinkerPrepareReplyContentKt.getToUserId(linkerPrepareReplyContent));
                jSONObject.put("reply_type", linkerPrepareReplyContent.getReplyType());
                C0CKT.LJIJJ(LinkMonitorData.ReceivePrepareReplyMonitorData, jSONObject, 0, null, false, 28);
            }
            if (iLinkerMessageBridge.getLinkerPrepareReplyContent().getReplyType() == 1) {
                if (this.g && ((C0C5B) getViewInterface()).LIZJ() == 0 && this.i == LiveMode.VIDEO) {
                    LJLJI("pre_apply");
                    return;
                } else {
                    if (!this.g || C309430Bxq.LJ() != 0 || this.i != LiveMode.AUDIO) {
                        return;
                    }
                    LJLIL(null, null);
                    return;
                }
            }
            if (iLinkerMessageBridge.getLinkerPrepareReplyContent().getReplyType() != 2) {
                return;
            }
            ToastUtil.centerToast(iLinkerMessageBridge.getLinkerPrepareReplyContent().getToast());
        }
    }

    public final void LJJLIIIJILLIZJL(ILinkmicSetting iLinkmicSetting) {
        LinkmicSubtitleStyle linkmicSubtitleStyle;
        if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getAudioSubtitleContent() != null && this.g) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[AudioSubtitle] anchorSetting=");
            sb.append(iLinkmicSetting.getContent().getAudioSubtitleContent().getStatus());
            ALogger.i("LinkControlPresenter", StringBuilderCache.release(sb));
            if (C0Q99.LIZ(this.f)) {
                if (C0Q6X.LIZIZ().getSubtitleUseDefaultStyleAndPosition()) {
                    iLinkmicSetting.getContent().getAudioSubtitleContent().setSubtitleStatus((LinkmicSubtitleSettingStatus) C21248617yr.LIZLLL(LinkmicSubtitleSettingStatus.class));
                }
                int iLIZJ = C0Q99.LIZJ(this.f);
                if (iLIZJ != 1 && iLIZJ != 2) {
                    linkmicSubtitleStyle = LinkmicSubtitleStyle.SHORT;
                } else {
                    linkmicSubtitleStyle = LinkmicSubtitleStyle.LONG;
                }
                int iOrdinal = linkmicSubtitleStyle.ordinal();
                if (iLinkmicSetting.getContent().getAudioSubtitleContent().getSubtitleStatus() == null) {
                    LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = (LinkmicSubtitleSettingStatus) C21248617yr.LIZLLL(LinkmicSubtitleSettingStatus.class);
                    linkmicSubtitleSettingStatus.setSubtitleStyle(iOrdinal);
                    iLinkmicSetting.getContent().getAudioSubtitleContent().setSubtitleStatus(linkmicSubtitleSettingStatus);
                } else if (iLinkmicSetting.getContent().getAudioSubtitleContent().getSubtitleStatus().getSubtitleStyle() == LinkmicSubtitleStyle.UNKNOWN.ordinal()) {
                    iLinkmicSetting.getContent().getAudioSubtitleContent().getSubtitleStatus().setSubtitleStyle(iOrdinal);
                }
            } else {
                LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus2 = (LinkmicSubtitleSettingStatus) C21248617yr.LIZLLL(LinkmicSubtitleSettingStatus.class);
                linkmicSubtitleSettingStatus2.setSubtitleStyle(LinkmicSubtitleStyle.UNKNOWN.ordinal());
                iLinkmicSetting.getContent().getAudioSubtitleContent().setSubtitleStatus(linkmicSubtitleSettingStatus2);
            }
            PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
            IAudioSubtitleContent audioSubtitleContent = iLinkmicSetting.getContent().getAudioSubtitleContent();
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, audioSubtitleContent);
            C0Q9I c0q9i = C0Q9A.LIZ;
            IAudioSubtitleContent audioSubtitleContent2 = iLinkmicSetting.getContent().getAudioSubtitleContent();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            if (audioSubtitleContent2 != null) {
                linkedHashMap.put("permission_state", String.valueOf(audioSubtitleContent2.getStatus()));
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_caption_permission_state", linkedHashMap, IRoom.class);
        }
    }

    public final void LJJLIIIJJIZ(ILinkerMessageBridge iLinkerMessageBridge) {
        InterfaceC639450Ovs value;
        ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent = iLinkerMessageBridge.getLinkerChangeMediaInfoContent();
        if (linkerChangeMediaInfoContent == null) {
            return;
        }
        boolean zContains = linkerChangeMediaInfoContent.getPlayModeList().contains(21);
        LiveMode liveMode = this.i;
        if (liveMode == LiveMode.AUDIO) {
            if (LJLJLJ()) {
                InterfaceC1591810rPs interfaceC1591810rPs = this.v;
                if (interfaceC1591810rPs != null && interfaceC1591810rPs.getLiveStream() != null && this.g && zContains && linkerChangeMediaInfoContent.getLinkmicMediaParam() != null && linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo() != null && linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo().getLiveCoreExtInfo() != null) {
                    InterfaceC639450Ovs value2 = this.v.getLiveStream().getValue();
                    if (value2.getLiveCore() != null && value2.getLiveCore().getBuilder() != null) {
                        this.q = value2.getLiveCore().getBuilder().getAudioBitrate();
                        value2.getLiveCore().updateSdkParams(linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo().getLiveCoreExtInfo());
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.g) {
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() != null) {
                    C313830CBu.LIZ().onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
                    this.q = -1;
                }
                ((IKtvService) ServiceManager.getService(IKtvService.class)).onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            if (C313820CBt.LIZ() != null) {
                C313820CBt.LIZ().onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
                this.q = -1;
            }
            ((IKtvService) ServiceManager.getService(IKtvService.class)).onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
            return;
        }
        if (liveMode == LiveMode.VIDEO) {
            if (LJLJL()) {
                InterfaceC1591810rPs interfaceC1591810rPs2 = this.v;
                if (interfaceC1591810rPs2 != null && interfaceC1591810rPs2.getLiveStream() != null && this.g && zContains && linkerChangeMediaInfoContent.getLinkmicMediaParam() != null && linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo() != null && linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo().getLiveCoreExtInfo() != null && (value = this.v.getLiveStream().getValue()) != null && value.getLiveCore() != null && value.getLiveCore().getBuilder() != null) {
                    this.q = value.getLiveCore().getBuilder().getAudioBitrate();
                    value.getLiveCore().updateSdkParams(linkerChangeMediaInfoContent.getLinkmicMediaParam().getKtvComponentMediaInfo().getLiveCoreExtInfo());
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null) {
                        iFeatureService.getFeatureManager().LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.g) {
                InterfaceC309910Byc.n2.getClass();
                if (C313420CAf.LIZ() != null) {
                    C313420CAf.LIZ().onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
                    this.q = -1;
                    return;
                }
                return;
            }
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() == null) {
                return;
            }
            C312800C7v.LIZ().onChangeMediaInfo(linkerChangeMediaInfoContent, this.q);
            this.q = -1;
        }
    }

    public final void LJJLL(ILinkMicBigEventMessage message) throws JSONException {
        int iLJIIJ;
        C0C8G c0c8g;
        if (C0Q6W.LJJLIIIJJI()) {
            return;
        }
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", message.getMessageId());
        int msgType = message.getMsgType();
        boolean z = true;
        Object objValueOf = "null";
        if (msgType != 1) {
            if (msgType != 2) {
                if (msgType == 3) {
                    jSONObject.put("big_event_type", "switch");
                    ISwitchSceneContent switch_scene_content = message.getSwitch_scene_content();
                    if (switch_scene_content != null) {
                        objValueOf = Integer.valueOf(switch_scene_content.getTargetMode());
                    }
                    jSONObject.put("switch_target_mode", objValueOf);
                    C0CKT.LJIJJ(LinkMonitorData.ReceiveBigEventMsgMonitorData, jSONObject, 0, null, false, 28);
                }
            } else {
                jSONObject.put("big_event_type", "finish");
                C0CKT.LJIJJ(LinkMonitorData.ReceiveBigEventMsgMonitorData, jSONObject, 0, null, false, 28);
            }
        } else {
            jSONObject.put("big_event_type", "init");
            IInitLinkmicContent init_linkmic_content = message.getInit_linkmic_content();
            if (init_linkmic_content != null) {
                objValueOf = Integer.valueOf(init_linkmic_content.getTargetMode());
            }
            jSONObject.put("init_target_mode", objValueOf);
            C0CKT.LJIJJ(LinkMonitorData.ReceiveBigEventMsgMonitorData, jSONObject, 0, null, false, 28);
        }
        int msgType2 = message.getMsgType();
        int i = 0;
        if (msgType2 != 1) {
            if (msgType2 != 2) {
                if (msgType2 != 3) {
                    if (msgType2 != 4) {
                        if (msgType2 != 13) {
                            switch (msgType2) {
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    if (message.getSwitch_user_status_content() != null) {
                                        long roomId = this.f.getRoomId();
                                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                                        if (message.getSwitch_user_status_content().getUserStatusType() == LinkMicBigEventMessage.SwitchUserStatusContent.UserStatusType.Silence.value) {
                                            if (!this.u) {
                                                this.u = true;
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                InteractLinkFullLinkMonitor.LJJJJIZL(currentUserIdStr);
                                                ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(roomId, currentUserIdStr, currentUserIdStr).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS5S1100100_6(this, currentUserIdStr, jCurrentTimeMillis, 0), new AConsumerS5S1100100_6(this, currentUserIdStr, jCurrentTimeMillis, 1));
                                                break;
                                            }
                                        } else if (message.getSwitch_user_status_content().getUserStatusType() == LinkMicBigEventMessage.SwitchUserStatusContent.UserStatusType.UnSilence.value) {
                                            LLFFF(roomId, currentUserIdStr);
                                            break;
                                        }
                                    }
                                    break;
                                case 18:
                                    ALogger.e("ttlive_link", "handleTurnOverCameraBigEvent");
                                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService != null) {
                                        iInteractService.forceReverseCamera();
                                        break;
                                    }
                                    break;
                                case 19:
                                    C2593809zJ sendSignalContent = message.getSendSignalContent();
                                    if (sendSignalContent != null) {
                                        int i2 = sendSignalContent.LIZ;
                                        ALogger.e("ttlive_link", "handleSendSignalBigEvent");
                                        if (!C668970Q5s.LJJJ()) {
                                            c0c8g = (C0C8G) C0C8B.LIZIZ(C0C8G.class);
                                        } else {
                                            c0c8g = (C0C8G) this.w.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                                        }
                                        if (c0c8g != null) {
                                            C0CBI c0cbiLJLJLJ = c0c8g.LJLJLJ();
                                            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkUserInfoCenter();
                                            if (c0cbiLJLJLJ != null) {
                                                if (i2 == LinkMicBigEventMessage.BigEventSendSignalType.BigEventSendSignalTypeBackground.value) {
                                                    if (c0cbiLJLJLJ.isEngineOn() && linkUserInfoCenter != null) {
                                                        linkUserInfoCenter.onEnterBackground();
                                                        break;
                                                    }
                                                } else if (i2 == LinkMicBigEventMessage.BigEventSendSignalType.BigEventSendSignalTypeFrondend.value && c0cbiLJLJLJ.isEngineOn()) {
                                                    c0cbiLJLJLJ.onResume();
                                                    if (linkUserInfoCenter != null) {
                                                        linkUserInfoCenter.onEnterForeground();
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break;
                            }
                            return;
                        }
                        if (ServiceManager.getService(IKtvService.class) == null || message.getPrepareDownloadSongMaterialsContent() == null) {
                            return;
                        }
                        ((IKtvService) ServiceManager.getService(IKtvService.class)).prepareDownloadSongMaterials(message.getPrepareDownloadSongMaterialsContent().getMusicList());
                        return;
                    }
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService == null) {
                        return;
                    }
                    if (message.getSwitch_earphone_monitor_content().getTo_status() == 2) {
                        z = false;
                    }
                    iKtvService.enableHardwareEcho(z);
                    return;
                }
                if (!this.g || message.getSwitch_scene_content() == null) {
                    return;
                }
                int targetMode = message.getSwitch_scene_content().getTargetMode();
                Pair<Integer, Integer> pairTargetModeTransParam = ILinkMicBigEventMessage.CC.targetModeTransParam(targetMode);
                int iIntValue = pairTargetModeTransParam.getFirst().intValue();
                int iIntValue2 = pairTargetModeTransParam.getSecond().intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("big_event switch scene target_mode:");
                sb.append(targetMode);
                sb.append(" toScene:");
                sb.append(iIntValue);
                sb.append(" toUILayout:");
                sb.append(iIntValue2);
                ALogger.d("ttlive_link", StringBuilderCache.release(sb));
                LiveMode liveMode = this.i;
                if (liveMode == LiveMode.VIDEO) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ == null) {
                        return;
                    }
                    if (this.k.LJJ() != null && this.k.LLIIZ().hasValue() && this.k.LLIIZ().getValue() != null && this.k.LLIIZ().getValue().LJJIII() != null) {
                        if (this.k.LLIIZ().getValue().LJJIII().LIZ == iIntValue) {
                            interfaceC309910BycLIZ.d0(Arrays.asList(3, 16).contains(Integer.valueOf(targetMode)), "bigEventMsg");
                            return;
                        } else {
                            interfaceC309910BycLIZ.LLIIZ(iIntValue, Integer.valueOf(iIntValue2), "bigevent");
                            return;
                        }
                    }
                    interfaceC309910BycLIZ.LLIIZ(iIntValue, null, "bigevent");
                    return;
                }
                if (liveMode != LiveMode.AUDIO) {
                    return;
                }
                if (this.k.LJJ() != null && this.k.LJJ().hasValue() && this.k.LJJ().getValue().LJJIII() != null && this.k.LJJ().getValue().LJJIII().LIZ == 5 && iIntValue == 5) {
                    if (targetMode == 15) {
                        iLJIIJ = 22;
                    } else {
                        iLJIIJ = C309430Bxq.LJIIJ();
                    }
                    if (C292570BSa.LIZ() == null) {
                        return;
                    }
                    C292570BSa.LIZ().nh(5, 5, iLJIIJ, "bigevent");
                    return;
                }
                if (this.k.LJJ() != null && this.k.LJJ().getValue() != null && this.k.LJJ().getValue().LJJIII() != null) {
                    i = this.k.LJJ().getValue().LJJIII().LIZ;
                }
                if (C292570BSa.LIZ() != null) {
                    C292570BSa.LIZ().nh(i, iIntValue, iIntValue2, "bigevent");
                }
                IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService2 == null) {
                    return;
                }
                iKtvService2.switchScene(i, iIntValue, iIntValue2, "bigevent");
                return;
            }
            if (!this.g) {
                return;
            }
            LiveMode liveMode2 = this.i;
            if (liveMode2 == LiveMode.VIDEO) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ2 == null) {
                    return;
                }
                interfaceC309910BycLIZ2.finishVideoTalk("bigEvent");
                return;
            }
            if (liveMode2 != LiveMode.AUDIO) {
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                interfaceC309820ByTLIZ.finishAudioTalk("link_icon");
            }
            IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService3 == null) {
                return;
            }
            iKtvService3.finishAudioTalk();
            return;
        }
        if (!this.g || message.getInit_linkmic_content() == null) {
            return;
        }
        LiveMode liveMode3 = this.i;
        if (liveMode3 == LiveMode.VIDEO) {
            int targetMode2 = message.getInit_linkmic_content().getTargetMode();
            if (targetMode2 != 1 && targetMode2 != 2 && targetMode2 != 3 && targetMode2 != 16) {
                return;
            }
            int targetMode3 = message.getInit_linkmic_content().getTargetMode();
            this.p = ILinkMicBigEventMessage.CC.targetModeTransParam(targetMode3);
            if (targetMode3 != 16 && 3 != targetMode3) {
                z = false;
            }
            LJLJJI(z);
            return;
        }
        if (liveMode3 != LiveMode.AUDIO) {
            return;
        }
        int targetMode4 = message.getInit_linkmic_content().getTargetMode();
        if (targetMode4 != 4) {
            if (targetMode4 != 10 && targetMode4 != 15) {
                if (targetMode4 != 17) {
                    return;
                }
                LJJJJLI(true, 5, false, true, "", false);
                return;
            }
            LJLILLLLZI();
            return;
        }
        LJJJJLI(true, 1, false, false, "", false);
    }

    public final void LJLLLL(List<ILinkmicSetting> list) {
        if (list != null && !list.isEmpty()) {
            int value = -1;
            int value2 = -1;
            int value3 = -1;
            int value4 = -1;
            int value5 = -1;
            for (ILinkmicSetting iLinkmicSetting : list) {
                int key = iLinkmicSetting.getKey();
                if (key != 51) {
                    if (key != 89) {
                        switch (key) {
                            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                value = iLinkmicSetting.getValue();
                                PluginProperty<Integer> pluginProperty = C0C07.LJLILLLLZI;
                                Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, numValueOf);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                value2 = iLinkmicSetting.getValue();
                                PluginProperty<Integer> pluginProperty2 = C0C07.LLIIIL;
                                Integer numValueOf2 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty2.getClass();
                                C289910BHu.LJ(pluginProperty2, numValueOf2);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                value4 = iLinkmicSetting.getValue();
                                PluginProperty<Integer> pluginProperty3 = C0C07.LJJII;
                                Integer numValueOf3 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty3.getClass();
                                C289910BHu.LJ(pluginProperty3, numValueOf3);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                value5 = iLinkmicSetting.getValue();
                                PluginProperty<Integer> pluginProperty4 = C0C07.LJJIIJ;
                                Integer numValueOf4 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty4.getClass();
                                C289910BHu.LJ(pluginProperty4, numValueOf4);
                                break;
                            default:
                                switch (key) {
                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                        if (!this.g && !C0BSG.LIZ()) {
                                            if (C294890BaO.LJIIJJI()) {
                                                C306940Btp c306940Btp = C306940Btp.LIZ;
                                                int iLJ = C309430Bxq.LJ();
                                                c306940Btp.getClass();
                                                C306940Btp.LJFF(iLJ, null);
                                            }
                                            if (C294920BaR.LIZ().LIZJ) {
                                                C306940Btp c306940Btp2 = C306940Btp.LIZ;
                                                int iLJ2 = C309430Bxq.LJ();
                                                c306940Btp2.getClass();
                                                C306940Btp.LJFF(iLJ2, null);
                                            }
                                        }
                                        LJJLIIIJJI(iLinkmicSetting);
                                        if (!this.g && !C0BSG.LIZ()) {
                                            C306940Btp.LJ(null);
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                    case 64:
                                        PluginProperty<Boolean> pluginProperty5 = C0C07.LLILLJJLI;
                                        Boolean boolValueOf = Boolean.valueOf(iLinkmicSetting.isOpen());
                                        pluginProperty5.getClass();
                                        C289910BHu.LJ(pluginProperty5, boolValueOf);
                                        break;
                                    case 65:
                                        LJJZZI(iLinkmicSetting);
                                        break;
                                    case 66:
                                        if (!this.g && !C0BSG.LIZ() && C294890BaO.LJIIIIZZ()) {
                                            C306940Btp c306940Btp3 = C306940Btp.LIZ;
                                            int iLJ3 = C309430Bxq.LJ();
                                            c306940Btp3.getClass();
                                            C306940Btp.LJFF(iLJ3, null);
                                        }
                                        LJJLIL(iLinkmicSetting);
                                        if (!this.g && !C0BSG.LIZ()) {
                                            C306940Btp.LJ(null);
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                        }
                    } else {
                        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).paidLinkMicContext() != null) {
                            ((IInteractService) ServiceManager.getService(IInteractService.class)).paidLinkMicContext().bv(iLinkmicSetting.getValue());
                        }
                        PluginProperty<Integer> pluginProperty6 = C0C07.LLILZ;
                        Integer numValueOf5 = Integer.valueOf(iLinkmicSetting.getValue());
                        pluginProperty6.getClass();
                        C289910BHu.LJ(pluginProperty6, numValueOf5);
                    }
                } else {
                    value3 = iLinkmicSetting.getValue();
                    if (iLinkmicSetting.getValue() != 0) {
                        PluginProperty<Integer> pluginProperty7 = C0C07.LJIJJLI;
                        Integer numValueOf6 = Integer.valueOf(iLinkmicSetting.getValue());
                        pluginProperty7.getClass();
                        C289910BHu.LJ(pluginProperty7, numValueOf6);
                    }
                    if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getApplicationReasonContent() != null) {
                        PluginProperty<String> pluginProperty8 = C0C07.LJIL;
                        String manualReason = iLinkmicSetting.getContent().getApplicationReasonContent().getManualReason();
                        pluginProperty8.getClass();
                        C289910BHu.LJ(pluginProperty8, manualReason);
                        PluginProperty<String> pluginProperty9 = C0C07.LJJ;
                        String defaultReason = iLinkmicSetting.getContent().getApplicationReasonContent().getDefaultReason();
                        pluginProperty9.getClass();
                        C289910BHu.LJ(pluginProperty9, defaultReason);
                    }
                }
            }
            if (getViewInterface() == 0) {
                return;
            }
            if (value >= 0 || value2 >= 0 || value3 >= 0) {
                C294900BaP c294900BaPLJII = C294920BaR.LJII();
                ((C0C5B) getViewInterface()).zK0(c294900BaPLJII);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interactAudienceConfig msg ");
                sb.append(c294900BaPLJII.toString());
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            }
            if (value4 >= 0 || value5 >= 0) {
                C294900BaP c294900BaPLJIIJ = C294920BaR.LJIIJ();
                ((C0C5B) getViewInterface()).UH(c294900BaPLJIIJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("videoTalkConfig msg ");
                sb2.append(c294900BaPLJIIJ.toString());
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJZI, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0C5B c0c5b) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long uiLayout;
        ClientUIInfo clientUIInfoLIZ;
        List<Integer> uiFeatureList;
        String functionType2;
        String initSource;
        DataCenter dataCenter;
        IRoom iRoom;
        super.attachView((C0C57) c0c5b);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C0BYY.class).as(autoDispose())).LIZ(new AConsumerS94S0100000_6(this, 259));
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_SETTING_NOTIFY_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKMIC_CHANNEL_NOTIFY.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKER.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.VOICE_LIVE_THEME_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_BIG_EVENT.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.ROOM_INTRO_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.CONTROL.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_PROFIT.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LIVE_MATRIX_ENTRANCE_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_ANNOUNCE.getWsMethod(), this);
            IMessageManager iMessageManager2 = this.mMessageManager;
            if (iMessageManager2 instanceof IWRDSMessageManager) {
                ((IWRDSMessageManager) iMessageManager2).addWRDSMessageListener(MessageType.RESIDENT_GUEST_MESSAGE.getIntType(), this);
            }
        }
        if (!C307670Bv0.LIZ.getValue().booleanValue() && this.mDataCenter != null && (iRoom = this.f) != null && iRoom.getLinkerDetail() != null && this.f.getLinkerDetail().getPlayModes() != null && this.f.getLinkerDetail().getPlayModes().size() > 0) {
            this.mDataCenter.lambda$put$1("key_order_song_first_load", Boolean.valueOf(this.f.getLinkerDetail().getPlayModes().contains(19L)));
        }
        int i = 1;
        boolean z5 = true;
        if (new SSettingKey<Boolean>() { // from class: X.0C5H
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && this.g) {
            z = true;
        } else {
            z = false;
        }
        IRoom iRoom2 = this.f;
        if ((this.i != LiveMode.THIRD_PARTY || this.v.Bb() == null || this.v.Bb().getValue() == null || !this.v.Bb().getValue().booleanValue()) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        int iLLFF = LLFF(iRoom2, z2);
        if (!this.g && (dataCenter = this.mDataCenter) != null) {
            dataCenter.lambda$put$1("cmd_enter_room_multil_link_room_mode_sysnc", Integer.valueOf(iLLFF));
        }
        if (this.g && C0Q6X.LJ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC1419010mvA) LJLJLLL().as(autoDisposeWithTransformer())).LIZJ(new AConsumerS6S0101100_6(this, jCurrentTimeMillis, iLLFF, 2), new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 5));
        }
        if (this.g) {
            if (this.i == LiveMode.AUDIO) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ((InterfaceC1419010mvA) LJLJLLL().as(autoDisposeWithTransformer())).LIZJ(new AConsumerS6S0000100_6(jCurrentTimeMillis2, 1), new AConsumerS3S0100100_6(this, jCurrentTimeMillis2, 6));
            }
        } else if (C270180Abd.LIZ(iLLFF, 2) || C270180Abd.LIZ(iLLFF, 8) || C270180Abd.LIZ(iLLFF, 32)) {
            if (C0Q6W.LJJLL()) {
                LJJLIIIJ();
            } else {
                LJJLIIIIJ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room linkMap=");
        sb.append(this.f.getLinkMap());
        sb.append(" ");
        sb.append(this.f.getLinkerDetail());
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        if (this.f.getLinkMap() != null && this.f.getLinkMap().containsKey(String.valueOf(9)) && this.k.Ka() != null) {
            this.k.Ka().setValue(Boolean.TRUE);
        }
        if (this.g && this.f.getLinkInitResult() != null) {
            C312360C6d.LIZLLL(this.f.getLinkInitResult(), "from fast live");
        }
        if (this.f.getLinkerDetail() != null) {
            C312360C6d.LJFF(this.f.getLinkerDetail());
        }
        if (!this.g) {
            IRoom iRoom3 = this.f;
            if (iRoom3 == null || iRoom3.getLinkerDetail() == null) {
                functionType2 = "";
                initSource = "";
            } else {
                functionType2 = this.f.getLinkerDetail().getFunctionType2();
                initSource = this.f.getLinkerDetail().getInitSource();
            }
            if (ServiceManager.getService(IInteractService.class) != null) {
                ((IInteractService) ServiceManager.getService(IInteractService.class)).updateVideoTalkRoomOpenSource(functionType2);
            }
            if ("pre_apply_chat_room".equals(initSource)) {
                VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(true);
            } else {
                VideoRoomPreApplyLinkUtils.INSTANCE.setAudienceRoomOpenFromPreApply(false);
            }
        }
        final int i2 = 5;
        if (this.f.getLinkMap() != null) {
            boolean zContainsKey = this.f.getLinkMap().containsKey(String.valueOf(5));
            ArrayList arrayList = new ArrayList();
            InterfaceC312270C5u.LIZ.getClass();
            Iterator<Integer> it = C0C5E.LIZIZ.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue != 5 && this.f.getLinkMap().containsKey(String.valueOf(iIntValue))) {
                    i3 = iIntValue;
                }
            }
            if (i3 == 0 && zContainsKey) {
                i3 = 5;
            }
            C0C62 c0c62 = this.k;
            if (c0c62 != null && c0c62.LJJ() != null && this.k.LJJ().getValue() != null) {
                if (this.f.getLinkInitResult() != null) {
                    uiLayout = this.f.getLinkInitResult().getUiLayout();
                } else {
                    uiLayout = 0;
                }
                if (this.f.getLinkerDetail() != null) {
                    uiLayout = this.f.getLinkerDetail().getUiLayout();
                }
                if (this.f.getLinkerDetail() != null && this.f.getLinkerDetail().getPlayModes() != null) {
                    Iterator<Long> it2 = this.f.getLinkerDetail().getPlayModes().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(it2.next().intValue()));
                    }
                }
                if (this.f.getLinkerDetail() != null) {
                    clientUIInfoLIZ = C666000Pxb.LIZ(this.f.getLinkerDetail().getClientUiInfo());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("attachView, get room clientUIInfo#ui_feature_list data: ");
                    if (clientUIInfoLIZ != null) {
                        uiFeatureList = clientUIInfoLIZ.getUiFeatureList();
                    } else {
                        uiFeatureList = null;
                    }
                    sb2.append(uiFeatureList);
                    ALogger.d("LinkControlPresenter", StringBuilderCache.release(sb2));
                } else {
                    clientUIInfoLIZ = null;
                }
                LLD();
                this.k.LJJ().getValue().LJ(new C312290C5w(i3, (int) uiLayout, arrayList, false, false, clientUIInfoLIZ));
            }
        }
        if (this.f.getLinkInitResult() != null) {
            ILinkInitResult linkInitResult = this.f.getLinkInitResult();
            int linkMicScene = this.f.getLinkMicScene();
            C312360C6d.LIZLLL(linkInitResult, "");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("attach initResult=");
            sb3.append(linkInitResult.getLinkMicId());
            sb3.append(" accessToken=");
            sb3.append(linkInitResult.getAccessToken());
            sb3.append(" initScene=");
            sb3.append(linkMicScene);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb3));
            if (!TextUtils.isEmpty(linkInitResult.getAccessToken()) && (linkInitResult.getLinkMicId() > 0 || !TextUtils.isEmpty(linkInitResult.getLinkMicIdStr()))) {
                if (linkMicScene != 5 && linkMicScene != 9) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                LJLLL(linkInitResult, z4, linkMicScene, true, false, "");
                if (!this.g && C0Q6W.LJJLL()) {
                    LJJLIIIJ();
                } else {
                    LJJLIIIIJ();
                }
            }
        }
        if (this.f.getLinkInitResult() == null && this.v.eb() != null && this.v.eb().getValue() != null && ((this.v.eb().getValue().LJFF != null || this.v.eb().getValue().LJII) && this.v.eb() != null && this.v.eb().getValue() != null && (this.v.eb().getValue().LJFF != null || this.v.eb().getValue().LJII))) {
            ApiServerException apiServerException = this.v.eb().getValue().LJFF;
            final LiveMode liveMode = this.v.eb().getValue().LIZ;
            int i4 = this.v.eb().getValue().LIZJ;
            final int i5 = this.v.eb().getValue().LJ;
            this.v.eb().getValue().getClass();
            this.v.eb().getValue().getClass();
            LiveMode liveMode2 = LiveMode.AUDIO;
            if (liveMode == liveMode2) {
                if (i4 == 9) {
                    if (i5 != 61) {
                        i2 = 1;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 3;
            }
            if (this.v.eb().getValue().LJII) {
                if (liveMode == liveMode2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i5 != 61) {
                    z5 = false;
                }
                LJJJJLI(z3, i2, false, z5, "", false);
                this.v.eb().getValue().LJII = false;
            } else {
                if (liveMode == liveMode2) {
                    i = 2;
                }
                new C1417120ms7(i, new Function0() { // from class: X.0C5G
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z6;
                        C0C57 c0c57 = this.a;
                        LiveMode liveMode3 = liveMode;
                        int i6 = i2;
                        int i7 = i5;
                        c0c57.getClass();
                        boolean z7 = true;
                        if (liveMode3 == LiveMode.AUDIO) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i7 != 61) {
                            z7 = false;
                        }
                        c0c57.LJJJJLI(z6, i6, false, z7, "", false);
                        return null;
                    }
                }, new AObjectS13S0000000_3(0)).LIZJ(apiServerException);
                this.v.eb().getValue().LJFF = null;
            }
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null && iKtvService.getKtvComponentStatusChangedObservable() != null && iKtvService.getKtvComponentStatusChangedObservable().onValueChanged() != null) {
            this.e.add(iKtvService.getKtvComponentStatusChangedObservable().onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 251)));
        }
    }

    public static Boolean LJJL(List list, ILinkmicSetting iLinkmicSetting) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ILinkmicSetting) it.next()).getKey() == iLinkmicSetting.getKey()) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public final void LJLIL(Runnable runnable, Runnable runnable2) {
        LJJJJLL(true, false, 0, false, "", false, 29, 5, 1, runnable, runnable2);
    }

    public static void LJJLIIIJLLLLLLLZ(ILinkmicSetting iLinkmicSetting, String str) {
        if (iLinkmicSetting.getContent() != null) {
            C306480Bt5.h.getClass();
            InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
            if (interfaceC306190BscLIZ != null) {
                interfaceC306190BscLIZ.LJLLL(C306900Btl.LIZIZ, new C306660BtN(iLinkmicSetting.getContent().getGuestBattleConfigContent(), str));
            }
        }
    }

    public static void LL(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apply_state", str);
            jSONObject.put("display_text", str2);
            ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("PrepareApplyStatusChange", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.im.lin55", "sendPrepareApplyStatusChange", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LLFFF(long j, String str) {
        if (this.f1433t) {
            return;
        }
        this.f1433t = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJLIIIJJIZ(str);
        ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(j, str, str).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS5S1100100_6(this, str, jCurrentTimeMillis, 2), new AConsumerS5S1100100_6(this, str, jCurrentTimeMillis, 3));
    }

    public final void LJJLI(final IRoom iRoom, final Runnable runnable) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IPrepareApplyResult>> singlePrepareApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApply(iRoom.getId(), 4, 2, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singlePrepareApply.compose(new C945080aal()).subscribe(new AConsumerS13S0200100_6(this, jCurrentTimeMillis, runnable, 1), new Consumer() { // from class: X.0BeF
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C0C57 c0c57 = this.a;
                IRoom iRoom2 = iRoom;
                Runnable runnable2 = runnable;
                long j = jCurrentTimeMillis;
                Throwable th = (Throwable) obj;
                c0c57.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doPrepareApply failed, e: ");
                sb.append(th.toString());
                ALogger.d("LinkControlPresenter", StringBuilderCache.release(sb));
                new C1417120ms7(2, new AObjectS152S0300000_6(c0c57, iRoom2, runnable2, 0), new AObjectS13S0000000_3(0)).LIZJ(th);
                ALogger.w("LinkControlPresenter", "", th);
                C0C7H.LJIIJ().LJIILL(0);
                if (!(th instanceof ApiServerException)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
                }
                C0CKR.LJJI(th, System.currentTimeMillis() - j);
            }
        }));
    }

    public final void LJJJZ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) it.next();
                int key = iLinkmicSetting.getKey();
                if (key != 51) {
                    if (key != 89) {
                        switch (key) {
                            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                PluginProperty<Integer> pluginProperty = C0C07.LJLILLLLZI;
                                Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, numValueOf);
                                z = true;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                PluginProperty<Integer> pluginProperty2 = C0C07.LLIIIL;
                                Integer numValueOf2 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty2.getClass();
                                C289910BHu.LJ(pluginProperty2, numValueOf2);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                PluginProperty<Integer> pluginProperty3 = C0C07.LJJII;
                                Integer numValueOf3 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty3.getClass();
                                C289910BHu.LJ(pluginProperty3, numValueOf3);
                                z2 = true;
                                break;
                            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                PluginProperty<Integer> pluginProperty4 = C0C07.LJJIIJ;
                                Integer numValueOf4 = Integer.valueOf(iLinkmicSetting.getValue());
                                pluginProperty4.getClass();
                                C289910BHu.LJ(pluginProperty4, numValueOf4);
                                break;
                            default:
                                switch (key) {
                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                        LJJLIIIJJI(iLinkmicSetting);
                                        break;
                                    case 64:
                                        PluginProperty<Boolean> pluginProperty5 = C0C07.LLILLJJLI;
                                        Boolean boolValueOf = Boolean.valueOf(iLinkmicSetting.isOpen());
                                        pluginProperty5.getClass();
                                        C289910BHu.LJ(pluginProperty5, boolValueOf);
                                        break;
                                    case 65:
                                        LJJZZI(iLinkmicSetting);
                                        break;
                                    case 66:
                                        LJJLIL(iLinkmicSetting);
                                        break;
                                }
                        }
                    } else {
                        PluginProperty<Integer> pluginProperty6 = C0C07.LLILZ;
                        Integer numValueOf5 = Integer.valueOf(iLinkmicSetting.getValue());
                        pluginProperty6.getClass();
                        C289910BHu.LJ(pluginProperty6, numValueOf5);
                    }
                } else {
                    PluginProperty<Integer> pluginProperty7 = C0C07.LJIJJLI;
                    Integer numValueOf6 = Integer.valueOf(iLinkmicSetting.getValue());
                    pluginProperty7.getClass();
                    C289910BHu.LJ(pluginProperty7, numValueOf6);
                    if (iLinkmicSetting.getContent() != null && iLinkmicSetting.getContent().getApplicationReasonContent() != null) {
                        PluginProperty<String> pluginProperty8 = C0C07.LJIL;
                        String manualReason = iLinkmicSetting.getContent().getApplicationReasonContent().getManualReason();
                        pluginProperty8.getClass();
                        C289910BHu.LJ(pluginProperty8, manualReason);
                        PluginProperty<String> pluginProperty9 = C0C07.LJJ;
                        String defaultReason = iLinkmicSetting.getContent().getApplicationReasonContent().getDefaultReason();
                        pluginProperty9.getClass();
                        C289910BHu.LJ(pluginProperty9, defaultReason);
                    }
                }
            }
            if (!z) {
                PluginProperty<Integer> pluginProperty10 = C0C07.LJLILLLLZI;
                pluginProperty10.getClass();
                C289910BHu.LJ(pluginProperty10, -1);
                PluginProperty<Integer> pluginProperty11 = C0C07.LLIIIL;
                pluginProperty11.getClass();
                C289910BHu.LJ(pluginProperty11, -1);
            }
            C294900BaP c294900BaPLJII = C294920BaR.LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interactAudienceConfig ");
            sb.append(str);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            if (!z2) {
                PluginProperty<Integer> pluginProperty12 = C0C07.LJJII;
                pluginProperty12.getClass();
                C289910BHu.LJ(pluginProperty12, -1);
                PluginProperty<Integer> pluginProperty13 = C0C07.LJJIIJ;
                pluginProperty13.getClass();
                C289910BHu.LJ(pluginProperty13, -1);
            }
            C294900BaP c294900BaPLJIIJ = C294920BaR.LJIIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoTalkConfig ");
            sb2.append(str);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb2));
            if (getViewInterface() != 0) {
                ((C0C5B) getViewInterface()).zK0(c294900BaPLJII);
                ((C0C5B) getViewInterface()).UH(c294900BaPLJIIJ);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x014b, code lost:
    
        if (X.C668690Q4q.LJIIIIZZ(X.C309840ByV.LIZIZ(r19)) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLFF(com.bytedance.android.livesdkapi.depend.model.live.IRoom r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C57.LLFF(com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean):int");
    }

    public final void LJJJLIIL(Context context, final IRoom iRoom, final RunnableC300200Bix runnableC300200Bix) {
        if (iRoom != null) {
            OperateType operateType = OperateType.PRE_APPLY;
            ArrayList arrayList = new ArrayList();
            arrayList.add(C0CP9.LIZ(operateType, 2));
            arrayList.add(new C1GK9(context, operateType, 2));
            arrayList.add(new C1I66(context, operateType, 2));
            arrayList.add(new C1GKM(context));
            arrayList.add(new C1I65(context, operateType));
            arrayList.add(new C0CP7(context, operateType));
            C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Baq
                @Override // X.InterfaceC315710CJa
                public final void LIZ(BaseCheckException baseCheckException) throws JSONException {
                    InteractLinkFullLinkMonitor.LJ(OperateType.PRE_APPLY.ordinal(), 2, baseCheckException);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLL(baseCheckException);
                    C0CB7.LJJJJI(baseCheckException);
                }

                @Override // X.InterfaceC315710CJa
                public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                    this.LIZJ.LJJLI(iRoom, runnableC300200Bix);
                    InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_APPLY.ordinal(), 2);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                }
            });
        }
    }

    public final void LJZI(final long j, final IBaseUser iBaseUser, final String str) {
        if (!this.s && iBaseUser != null) {
            this.s = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC918970Zue) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).prepareInvite(j, KtExtFunsKt.parseLong(iBaseUser.getIdString()), iBaseUser.getIdString(), str).as(autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.0AZK
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    final C0C57 c0c57 = this;
                    IBaseUser iBaseUser2 = iBaseUser;
                    long j2 = j;
                    long j3 = jCurrentTimeMillis;
                    final String str2 = str;
                    ExtraResponse response = (ExtraResponse) obj;
                    c0c57.getClass();
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String userId = iBaseUser2.getIdString();
                    talkRoomBusinessFullLinkMonitor.getClass();
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    Intrinsics.checkNotNullParameter(response, "response");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_id", userId);
                    jSONObject.put("room_id", j2);
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.PrepareInviteMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), response.logId, jSONObject);
                    final boolean needPush = false;
                    c0c57.s = false;
                    if (!((PrepareInviteResponse) response.LIZJ).getUserInRoom()) {
                        NoticeInfo noticeInfo = ((PrepareInviteResponse) response.LIZJ).getNoticeInfo();
                        if (noticeInfo != null) {
                            needPush = noticeInfo.getNeedPush();
                        }
                        ((IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class)).inviteFriendByIM(((IWidget) c0c57.getViewInterface()).getContext(), iBaseUser2, new Function1() { // from class: X.0AZL
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                C0C57 c0c572 = c0c57;
                                boolean z = needPush;
                                String str3 = str2;
                                c0c572.getClass();
                                C0C7S.LIZJ((IMiddlewareHostSocial.InviteFriendsConfig) obj2, ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser().getNickName(), c0c572.f, false, false, false, z, "prepare_reply", str3);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }, new Consumer() { // from class: X.0BnW
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException {
                    final C0C57 c0c57 = this;
                    final long j2 = j;
                    final IBaseUser iBaseUser2 = iBaseUser;
                    final String str2 = str;
                    long j3 = jCurrentTimeMillis;
                    Throwable th = (Throwable) obj;
                    c0c57.getClass();
                    new C1417120ms7(2, new Function0() { // from class: X.0BnX
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            final C0C57 c0c572 = c0c57;
                            final long j4 = j2;
                            final IBaseUser iBaseUser3 = iBaseUser2;
                            final String str3 = str2;
                            c0c572.getClass();
                            c0c572.e.add(Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0BnY
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj2) {
                                    c0c572.LJZI(j4, iBaseUser3, str3);
                                }
                            }));
                            return null;
                        }
                    }, new AObjectS13S0000000_3(0)).LIZJ(th);
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String userId = iBaseUser2.getIdString();
                    talkRoomBusinessFullLinkMonitor.getClass();
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_id", userId);
                    jSONObject.put("room_id", j2);
                    TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.PrepareInviteMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), th, jSONObject);
                    c0c57.s = false;
                    C0C57.LJJJJZ(th);
                }
            });
        }
    }

    public final void LJZL(final int i, final long j, final String str, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC1419010mvA) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareReply(j, KtExtFunsKt.parseLong(str), str, i).as(autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.0C53
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                C0C57 c0c57 = this.a;
                String userId = str;
                long j2 = j;
                int i2 = i;
                long j3 = jCurrentTimeMillis;
                ExtraResponse response = (ExtraResponse) obj;
                c0c57.getClass();
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                Intrinsics.checkNotNullParameter(userId, "userId");
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user_id", userId);
                jSONObject.put("room_id", j2);
                jSONObject.put("reply_type", i2);
                TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.PrepareReplyMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), response.logId, jSONObject);
                DataCenter dataCenter = c0c57.mDataCenter;
                if (dataCenter != null) {
                    Boolean bool = Boolean.TRUE;
                    dataCenter.lambda$put$1("data_linkmic_prepare_reply", bool);
                    if (i2 == 1) {
                        C313670CBe.LIZJ().LJIJJ().setValue(bool);
                    }
                    c0c57.mDataCenter.lambda$put$1("data_prepare_invite_from_user_id", userId);
                }
                PluginProperty<Integer> pluginProperty = C0C07.LLIILZL;
                Integer numValueOf = Integer.valueOf(VideoShowMode.AUDIO.getType());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, numValueOf);
            }
        }, new Consumer() { // from class: X.0C54
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                final C0C57 c0c57 = this.a;
                boolean z2 = z;
                final long j2 = j;
                final String userId = str;
                final int i2 = i;
                long j3 = jCurrentTimeMillis;
                final Throwable th = (Throwable) obj;
                c0c57.getClass();
                if (z2) {
                    new C1417120ms7(2, new Function0() { // from class: X.0C55
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            C0C57 c0c572 = c0c57;
                            Throwable th2 = th;
                            long j4 = j2;
                            String str2 = userId;
                            int i3 = i2;
                            c0c572.getClass();
                            if (th2 instanceof ApiServerException) {
                                ApiException apiException = (ApiException) th2;
                                if (apiException.getErrorCode() == 4004272 || apiException.getErrorCode() == 30010) {
                                    ToastUtil.centerToast(R.string.__res_0x7f119fe1);
                                    return null;
                                }
                            }
                            c0c572.LJZL(i3, j4, str2, false);
                            return null;
                        }
                    }, new AObjectS13S0000000_3(0)).LIZJ(th);
                }
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                Intrinsics.checkNotNullParameter(userId, "userId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user_id", userId);
                jSONObject.put("room_id", j2);
                jSONObject.put("reply_type", i2);
                TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.PrepareReplyMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), th, jSONObject);
                if (th instanceof ApiServerException) {
                    if (((ApiException) th).getErrorCode() == 4004470) {
                        ((IInteractService) ServiceManager.getService(IInteractService.class)).prepareApply("");
                    } else {
                        C0C57.LJJJJZ(th);
                    }
                }
            }
        });
    }

    public final void LJJJLL(final int i, final long j, final String str, final String str2) {
        if (i == 1) {
            OperateType operateType = OperateType.PRE_REPLY;
            ArrayList arrayList = new ArrayList();
            arrayList.add(C0CP9.LIZ(operateType, 2));
            arrayList.add(new C1GK9(((IWidget) getViewInterface()).getContext(), operateType, 2));
            arrayList.add(new C1I66(((IWidget) getViewInterface()).getContext(), operateType, 2));
            arrayList.add(new C1GKM(((IWidget) getViewInterface()).getContext()));
            Context context = ((IWidget) getViewInterface()).getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(operateType, "operateType");
            arrayList.add(new C1GK3(context, operateType, 2));
            arrayList.add(new C1I65(((IWidget) getViewInterface()).getContext(), operateType));
            arrayList.add(new C0CP7(((IWidget) getViewInterface()).getContext(), operateType));
            C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0C56
                @Override // X.InterfaceC315710CJa
                public final void LIZ(BaseCheckException baseCheckException) throws JSONException {
                    this.LJ.LJZL(2, j, str, true);
                    InteractLinkFullLinkMonitor.LJ(OperateType.PRE_REPLY.ordinal(), 2, baseCheckException);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLL(baseCheckException);
                    C0CB7.LJJJJI(baseCheckException);
                }

                @Override // X.InterfaceC315710CJa
                public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                    this.LJ.LJZL(i, j, str, true);
                    if (i == 1) {
                        this.LJ.mDataCenter.lambda$put$1("data_linkmic_close_invite_apply_source", str2);
                    }
                    InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_REPLY.ordinal(), 2);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                }
            });
            return;
        }
        if (i != 2) {
            return;
        }
        LJZL(i, j, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(final boolean r40, final int r41, final boolean r42, final boolean r43, final java.lang.String r44, final boolean r45) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C57.LJJJJLI(boolean, int, boolean, boolean, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLL(com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult r39, boolean r40, int r41, boolean r42, boolean r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 1792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C57.LJLLL(com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult, boolean, int, boolean, boolean, java.lang.String):void");
    }

    public final void LJLJJL(final IRoom iRoom, final IBaseUser iBaseUser, final boolean z, boolean z2, final boolean z3, final boolean z4, IMessageBoardInfo iMessageBoardInfo) {
        String str;
        final long id;
        ArrayList arrayList = new ArrayList();
        arrayList.add(iBaseUser.getIdString());
        if (iMessageBoardInfo != null) {
            str = "gift_message_panel";
        } else {
            str = "";
        }
        if (iMessageBoardInfo != null) {
            id = iMessageBoardInfo.getId();
        } else {
            id = 0;
        }
        C294310BYs.LIZLLL(z3, iBaseUser.getIdString(), z, str, z2, null, iMessageBoardInfo);
        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).inviteFriends(iRoom.getId(), new JSONArray((Collection) arrayList).toString(), 0, id).as(autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.0AaT
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C0C57 c0c57 = this.a;
                IBaseUser iBaseUser2 = iBaseUser;
                final IRoom iRoom2 = iRoom;
                final boolean z5 = z3;
                final boolean z6 = z;
                final boolean z7 = z4;
                long j = id;
                c0c57.getClass();
                ((IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class)).inviteFriendByIM(((IWidget) c0c57.getViewInterface()).getContext(), iBaseUser2, new Function1() { // from class: X.0AZM
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        IRoom iRoom3 = iRoom2;
                        boolean z8 = z5;
                        boolean z9 = z6;
                        boolean z10 = z7;
                        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsConfig = (IMiddlewareHostSocial.InviteFriendsConfig) obj2;
                        Intrinsics.checkNotNullParameter(inviteFriendsConfig, "<this>");
                        C0C7S.LIZJ(inviteFriendsConfig, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName(), iRoom3, z8, z9, z10, false, "", "");
                        return Unit.INSTANCE;
                    }
                });
                if (j != 0) {
                    RxBus.LIZJ().LIZ(new C270050AbQ(true));
                }
            }
        }, new Consumer() { // from class: X.0AbR
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (id != 0) {
                    RxBus.LIZJ().LIZ(new C270050AbQ(false));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06S5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06S3] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0C59] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0C52] */
    public C0C57(IRoom iRoom, boolean z, boolean z2, LiveMode liveMode, C0C62 c0c62, InterfaceC1591810rPs interfaceC1591810rPs, C312130C5g c312130C5g, C0C8C c0c8c) {
        this.f1432m = false;
        this.f = iRoom;
        this.g = z;
        this.f1432m = z2;
        this.i = liveMode;
        this.k = c0c62;
        this.v = interfaceC1591810rPs;
        this.l = c312130C5g;
        this.w = c0c8c;
    }

    public final void LJJJJL(int i, int i2, int i3, int i4, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        LJJJJLL(z, z2, i, z3, str, z4, i2, i3, i4, null, null);
    }

    public final void LJJJJLL(final boolean z, final boolean z2, final int i, final boolean z3, final String str, final boolean z4, final int i2, int i3, int i4, final Runnable runnable, final Runnable runnable2) throws JSONException {
        int i5;
        Single<C12M5<ILinkInitResult>> singleInitV2;
        int i6 = i3;
        int i7 = i4;
        if (this.h) {
            LJLL();
            return;
        }
        if (getViewInterface() == 0) {
            LJLL();
            return;
        }
        if (!C0Q6W.LJLJI() && C07P4.LJFF(this.mDataCenter) && i == 3) {
            ToastUtil.centerToast(R.string.__res_0x7f11a98e);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_paid_live");
            return;
        }
        if (!z4 && ((C0C5B) getViewInterface()).LIZJ() != 0 && (!PkLinkABUtils.INSTANCE.canOpenAudienceLinkInPk() || !((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching())) {
            LJLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept current mode ");
            sb.append(((C0C5B) getViewInterface()).LIZJ());
            sb.append(", targetMode ");
            sb.append(i);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_intimate_chat_interaction");
            return;
        }
        if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching() && !PkLinkABUtils.INSTANCE.canOpenAudienceLinkInPk()) {
            LJLL();
            ToastUtil.centerToast(R.string.__res_0x7f11a1e6);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_pk");
            return;
        }
        int i8 = 1;
        this.h = true;
        Boolean bool = Boolean.FALSE;
        int i9 = 8;
        if (this.f.isLiveTypeAudio()) {
            i5 = 8;
        } else {
            i5 = 1;
        }
        if (i == 1) {
            i9 = 9;
            i5 = 64;
        } else if (this.f.isLiveTypeAudio()) {
            i9 = 5;
        } else if (i == 3) {
            i5 = 16;
        } else {
            i9 = 4;
        }
        if (i2 > 0) {
            if (i6 > 0 && i == 0) {
                i5 = 0;
            }
            bool = Boolean.TRUE;
        }
        if (i6 <= 0) {
            i6 = i9;
        }
        if (i7 == 0) {
            if (i5 == 1) {
                if (z2) {
                    i8 = 2;
                }
                i7 = i8;
            } else {
                i7 = 0;
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (bool.booleanValue()) {
            singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(this.f.getId(), 4, i5, z2, i6, String.valueOf(i6), i7, i2, 2);
        } else if (z3) {
            singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(this.f.getId(), 4, i5, z2, i6, String.valueOf(i6), i7, 0, 1);
        } else {
            singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(this.f.getId(), 4, i5, z2, i6, String.valueOf(i6), i7);
        }
        C314530CEm.LJIIJ(i6);
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJJI(i6, i2, "click_bottom_bar_icon");
        InteractLinkFullLinkMonitor.LJIIIIZZ(i6, String.valueOf(i6), "click_bottom_bar_icon");
        final int i10 = i6;
        final int i11 = i6;
        ((InterfaceC1419010mvA) singleInitV2.as(autoDisposeWithTransformer())).LIZJ(new Consumer() { // from class: X.0C4y
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                C0C57 c0c57 = this.a;
                Runnable runnable3 = runnable;
                long j = jCurrentTimeMillis;
                int i12 = i10;
                boolean z5 = z;
                String str2 = str;
                ExtraResponse extraResponse = (ExtraResponse) obj;
                c0c57.getClass();
                C312360C6d.LIZLLL((ILinkInitResult) extraResponse.LIZJ, extraResponse.logId);
                c0c57.h = false;
                ILinkInitResult iLinkInitResult = (ILinkInitResult) extraResponse.LIZJ;
                if (iLinkInitResult == null) {
                    c0c57.LJLL();
                    return;
                }
                if (runnable3 != null) {
                    runnable3.run();
                }
                if (c0c57.v.getRoom() != null && c0c57.v.getRoom().getValue() != null) {
                    c0c57.v.getRoom().getValue().setLinkInitResult(iLinkInitResult);
                }
                if (c0c57.g) {
                    ((IInteractService) ServiceManager.getService(IInteractService.class)).setDynamicFromAudience("new_audience".equals(iLinkInitResult.getFunctionType2()));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init success");
                sb2.append(GsonProtectorUtils.toJson(GsonHelper.get(), iLinkInitResult));
                C0C6Z.LIZ(StringBuilderCache.release(sb2));
                C0C58.LJIIL().LJJIIZ = iLinkInitResult.isSupportVideo();
                if (!TextUtils.isEmpty(iLinkInitResult.getAccessToken()) && (iLinkInitResult.getLinkMicId() > 0 || !TextUtils.isEmpty(iLinkInitResult.getLinkMicIdStr()))) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    C0CB7.LJLLILLLL(jCurrentTimeMillis2);
                    C0CKR.LJJJJ(iLinkInitResult.getScene(), i12, jCurrentTimeMillis2, String.valueOf(i12));
                    c0c57.LJLLL(iLinkInitResult, z5, iLinkInitResult.getScene(), false, false, str2);
                    c0c57.LJLLI();
                    InteractLinkFullLinkMonitor.LJIIJ(String.valueOf(i12), i12, ((ILinkInitResult) extraResponse.LIZJ).getScene(), (ILinkInitResult) extraResponse.LIZJ, jCurrentTimeMillis2, extraResponse.logId, "click_bottom_bar_icon");
                } else {
                    Exception exc = new Exception("response invalid");
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    C0CB7.LJLLI(jCurrentTimeMillis3, exc);
                    C0CKR.LJJJIL(jCurrentTimeMillis3, i12, String.valueOf(i12), exc);
                    ((C0C5B) c0c57.getViewInterface()).Zc0(new Exception());
                    c0c57.LJLL();
                    InteractLinkFullLinkMonitor.LJIIIZ(0, jCurrentTimeMillis3, String.valueOf(i12), "click_bottom_bar_icon", exc);
                }
                if (c0c57.o == null) {
                    return;
                }
                c0c57.o = null;
            }
        }, new Consumer(i2, z, z2, i, z3, str, z4, runnable2, jCurrentTimeMillis, i11) { // from class: X.0C51
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ int d;
            public final /* synthetic */ boolean e;
            public final /* synthetic */ String f;
            public final /* synthetic */ boolean g;
            public final /* synthetic */ Runnable h;
            public final /* synthetic */ long i;
            public final /* synthetic */ int j;

            {
                this.b = z;
                this.c = z2;
                this.d = i;
                this.e = z3;
                this.f = str;
                this.g = z4;
                this.h = runnable2;
                this.i = jCurrentTimeMillis;
                this.j = i11;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                C0C57 c0c57 = this.a;
                boolean z5 = this.b;
                boolean z6 = this.c;
                int i12 = this.d;
                boolean z7 = this.e;
                String str2 = this.f;
                boolean z8 = this.g;
                Runnable runnable3 = this.h;
                long j = this.i;
                int i13 = this.j;
                Throwable th = (Throwable) obj;
                c0c57.getClass();
                new C1417120ms7(1, new AObjectS0S1141000_6(c0c57, z5, z6, i12, z7, str2, z8, 1), new AObjectS13S0000000_3(0)).LIZJ(th);
                if (runnable3 != null) {
                    runnable3.run();
                }
                c0c57.h = false;
                c0c57.logThrowable(th);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                C0CB7.LJLLI(jCurrentTimeMillis2, th);
                C0CKR.LJJJIL(jCurrentTimeMillis2, i13, String.valueOf(i13), th);
                ((C0C5B) c0c57.getViewInterface()).Zc0(th);
                c0c57.LJLL();
                InteractLinkFullLinkMonitor.LJIIIZ(0, jCurrentTimeMillis2, String.valueOf(i13), "click_bottom_bar_icon", th);
            }
        });
    }
}
