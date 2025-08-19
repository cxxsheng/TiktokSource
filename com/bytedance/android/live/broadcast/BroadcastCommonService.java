package com.bytedance.android.live.broadcast;

import X.C04YG;
import X.C063M;
import X.C063T;
import X.C06A6;
import X.C06BT;
import X.C06P8;
import X.C06PM;
import X.C06RO;
import X.C078W;
import X.C0BVD;
import X.C0C78;
import X.C0CDJ;
import X.C0PL2;
import X.C0QIP;
import X.C1139704Rc;
import X.C1410530mhU;
import X.C1442240nWd;
import X.C1445180nbN;
import X.C1445590nc2;
import X.C1449060nhd;
import X.C1479980oVV;
import X.C1482160oZ1;
import X.C1621630sBy;
import X.C1769606pf;
import X.C289910BHu;
import X.C297850BfA;
import X.C300570BjY;
import X.C312720C7n;
import X.C657080PjD;
import X.C657540Pjx;
import X.C657550Pjy;
import X.C657570Pk0;
import X.C659420Pmz;
import X.C659490Pn6;
import X.C670480QBn;
import X.C670490QBo;
import X.InterfaceC1369305Hk;
import X.InterfaceC1433380nIL;
import X.InterfaceC1438010nPo;
import X.InterfaceC1447900nfl;
import X.InterfaceC1702306eo;
import X.InterfaceC313390CAc;
import X.InterfaceC314190CDe;
import X.InterfaceC314930CGa;
import X.InterfaceC639450Ovs;
import X.InterfaceC659480Pn5;
import X.InterfaceC670560QBv;
import Y.ACListenerS547S0100000_20;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.anchorshow.AddAnchorShowDialog;
import com.bytedance.android.live.broadcast.anchorshow.ToolbarAnchorShowBehavior;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.dialog.LiveStreamCreateFailDialog;
import com.bytedance.android.live.broadcast.dialog.PosterGenerateDialog;
import com.bytedance.android.live.broadcast.dialog.RoomChoosePVCountDialog;
import com.bytedance.android.live.broadcast.dialog.RoomIntroMediaDialog;
import com.bytedance.android.live.broadcast.link.effect.DigitAvatarEffectHelper;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior;
import com.bytedance.android.live.broadcast.toolbar.ToolbarRoomIntroBehavior;
import com.bytedance.android.live.broadcast.videocast.VideoPlayControlWidget;
import com.bytedance.android.live.broadcast.widget.AnchorFansGroupManagerWidget;
import com.bytedance.android.live.broadcast.widget.StarGraphTaskWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.api.IRoomIntroService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastCommonService implements InterfaceC1447900nfl {
    public boolean a;
    public InterfaceC1438010nPo b;
    public final Set<Integer> c = new LinkedHashSet();

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC1438010nPo LJIILJJIL() {
        return this.b;
    }

    @Override // X.InterfaceC1447900nfl
    public final C657570Pk0 LIZ() {
        return new C657570Pk0();
    }

    @Override // X.InterfaceC1447900nfl
    public final C1449060nhd LJIIIIZZ() {
        return new C1449060nhd();
    }

    @Override // X.InterfaceC1447900nfl
    public final C657550Pjy LJIIJ() {
        return new C657550Pjy();
    }

    @Override // X.InterfaceC1447900nfl
    public final void init() {
        C1479980oVV.LIZJ().LIZIZ();
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC659480Pn5 LIZJ() {
        return DigitAvatarEffectHelper.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC1433380nIL LJII() {
        return C1479980oVV.LIZJ().LIZ();
    }

    @Override // X.InterfaceC1447900nfl
    public final Observable<Integer> LJIILIIL() {
        Observable<Integer> observableJust = Observable.just(1);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // X.InterfaceC1447900nfl
    public final String getLiveCoreVersion() {
        String version = LiveCore.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, "getVersion(...)");
        return version;
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC670560QBv linkEffectHelper() {
        return LinkEffectHelper.LIZJ.getValue();
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJIIIZ(C1445180nbN c1445180nbN) {
        this.b = c1445180nbN;
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC314930CGa createDigitAvatarPreView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C659420Pmz(context);
    }

    @Override // X.InterfaceC1447900nfl
    public final void markEnterSceneFromJsb(int i) {
        this.c.add(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1447900nfl
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBannedStatus isBanned : ");
        sb.append(z);
        ALogger.d("broadcast_room_status", StringBuilderCache.release(sb));
        this.a = z;
    }

    @Override // X.InterfaceC1447900nfl
    public final int LJIILLIIL(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (interfaceC639450Ovs == null) {
            return 0;
        }
        if (this.a) {
            return 2;
        }
        int i = interfaceC639450Ovs.getStatus().LIZ;
        if (i != 3 && i != 6) {
            return 0;
        }
        return 1;
    }

    @Override // X.InterfaceC1447900nfl
    public final void markPopupShown(int i) {
        PluginProperty<HashSet<Integer>> pluginProperty = LivePluginProperties.LIVE_NEW_ANCHOR_TASK_POPUP_SCENES;
        pluginProperty.LIZ().add(Integer.valueOf(i));
        C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
        this.c.remove(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1447900nfl
    public final boolean LIZLLL(int i) {
        boolean zContains = LivePluginProperties.LIVE_NEW_ANCHOR_TASK_POPUP_SCENES.LIZ().contains(Integer.valueOf(i));
        boolean zContains2 = this.c.contains(Integer.valueOf(i));
        if (!zContains && zContains2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1447900nfl
    public final <T> Class<T> getWidgetClass(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 2333) {
                                return null;
                            }
                            return VideoPlayControlWidget.class;
                        }
                        return StarGraphTaskWidget.class;
                    }
                    return AnchorFansGroupManagerWidget.class;
                }
                return C1482160oZ1.class;
            }
            return C063T.class;
        }
        return C063M.class;
    }

    @Override // X.InterfaceC1447900nfl
    public final C0CDJ createVoiceRoomVideoView(Context context, String str) {
        return new C659490Pn6(context, str);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openPosterGenerateDialog(Context context, C1410530mhU posterInfo) {
        Intrinsics.checkNotNullParameter(posterInfo, "posterInfo");
        PosterGenerateDialog.Companion.getClass();
        C1445590nc2.LIZ(context, posterInfo);
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJFF(Context context, boolean z) {
        AnnouncementApi.CC.getAnnouncementInfo$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 1, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS54S0210000_30(z, context, this, 0), 16), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(9), 16));
    }

    @Override // X.InterfaceC1447900nfl
    public final Object provideToolbarBehavior(int i, List<? extends Object> args) {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        Intrinsics.checkNotNullParameter(args, "args");
        if (i == ToolbarButton.VIDEO_PLAY.ordinal() && C06BT.LIZ.getValue().booleanValue()) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            if (value == LiveMode.VIDEO) {
                return new C078W() { // from class: X.06yb
                    public DataCenter a;
                    public Context b;
                    public View c;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
                        Boolean bool = Boolean.FALSE;
                        return Intrinsics.areEqual(new PluginProperty("toolbar_video_play_dot_shown", bool).LIZ(), bool);
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1825006yb.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                        this.a = dataCenter;
                        this.b = view.getContext();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, showRedDot());
                    }

                    public static void LIZ(C1825006yb c1825006yb, View view) {
                        String simpleName;
                        Integer num;
                        c1825006yb.getClass();
                        int iIntValue = 0;
                        C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_personalvideoentrance_click", MapsKt__MapsKt.emptyMap(), new Object[0]);
                        DataCenter dataCenter = c1825006yb.a;
                        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                            iIntValue = num.intValue();
                        }
                        boolean z = !C0C07.LLFF.LIZ().booleanValue();
                        boolean zLJJIJL = ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL();
                        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                        if (C270180Abd.LIZ(iIntValue, 4)) {
                            C1825106yc.LIZ("PK");
                        } else if (iIntValue == 2 && z) {
                            ToastUtil.centerToast("请关闭双人聊自动连线再使用放映功能");
                        } else if (!((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().isMatching() && multiDataHolderExternal.getChannelId() <= 0 && (iIntValue != 2 ? iIntValue == 2 || iIntValue == 0 : !zLJJIJL)) {
                            IService iServiceLJIIJ = ServiceManager.LJIIJ(IKtvService.class);
                            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                            IKtvService iKtvService = (IKtvService) iServiceLJIIJ;
                            if (!iKtvService.isInKtvState(1) && !iKtvService.isInKtvState(8)) {
                                VideoPlayDataContext.f.getClass();
                                VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
                                if (videoPlayDataContextLIZJ != null) {
                                    videoPlayDataContextLIZJ.cl1(c1825006yb.b);
                                }
                                C289910BHu.LJ(new PluginProperty("toolbar_video_play_dot_shown", Boolean.FALSE), Boolean.TRUE);
                            } else {
                                C1825106yc.LIZ("K歌");
                            }
                        } else {
                            C1825106yc.LIZ("连线");
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1825006yb.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.vid188.ToolbarVideoPlayBehavior", "com_bytedance_android_live_broadcast_videocast_ToolbarVideoPlayBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            }
        }
        if (i == ToolbarButton.BROADCAST_INFO.ordinal()) {
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton>");
            return new C1769606pf((List) obj);
        }
        if (i == ToolbarButton.ACTIVITY_ZONE.ordinal()) {
            return new C06RO();
        }
        if (i == ToolbarButton.ROOM_INTRO.ordinal()) {
            return new ToolbarRoomIntroBehavior();
        }
        if (i == ToolbarButton.HASH_TAG.ordinal()) {
            return new C300570BjY();
        }
        if (i == ToolbarButton.LIVE_CONTENT.ordinal()) {
            return new C06PM();
        }
        if (i == ToolbarButton.BROADCAST_TASK.ordinal()) {
            return new C078W() { // from class: X.06Pr
                public HybridDialog a;

                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
                        OperateMonitor.onClick(view, C1645606Pr.class.getName());
                        LIZ(this, view);
                    }
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view, DataCenter dataCenter) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
                    if (textView != null && C1770106pk.LIZ.getValue().booleanValue()) {
                        textView.setText("主播任务");
                    }
                }

                public static void LIZ(C1645606Pr c1645606Pr, View v) {
                    c1645606Pr.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    UrlBuilder urlBuilder = new UrlBuilder(C1408110mda.LIZ.getValue());
                    urlBuilder.addParam("enter_from", "mission_entrance");
                    FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(v.getContext());
                    if (fragmentActivityLIZIZ != null) {
                        HybridDialog hybridDialog = c1645606Pr.a;
                        if (hybridDialog != null) {
                            Intrinsics.checkNotNull(hybridDialog);
                            if (hybridDialog.getDialog() != null) {
                                HybridDialog hybridDialog2 = c1645606Pr.a;
                                Intrinsics.checkNotNull(hybridDialog2);
                                Dialog dialog = hybridDialog2.getDialog();
                                if (dialog != null && dialog.isShowing()) {
                                    HybridDialog hybridDialog3 = c1645606Pr.a;
                                    Intrinsics.checkNotNull(hybridDialog3);
                                    hybridDialog3.dismissAllowingStateLoss();
                                    c1645606Pr.a = null;
                                }
                            }
                        }
                        String strBuild = urlBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                        Uri uriBuild = AnnieHelper.createH5SchemeByUrl(strBuild).buildUpon().appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom").build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                        c1645606Pr.a = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(fragmentActivityLIZIZ, uriBuild, null);
                    }
                    HashMap map = new HashMap();
                    RoomContext.R9.getClass();
                    RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
                    if (roomContextLIZ != null) {
                        map.put("room_id", String.valueOf(roomContextLIZ.getRoom().getValue().getRoomId()));
                    }
                    map.put("_param_live_platform", "live");
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_mission_entrance_click", map, new Object[0]);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1645606Pr.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.ToolbarAnchorTaskBehavior", "com_bytedance_android_live_broadcast_toolbar_ToolbarAnchorTaskBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        }
        if (i == ToolbarButton.BROADCAST_EFFECT.ordinal()) {
            return new ToolbarBroadcastEffectBehavior();
        }
        if (i == ToolbarButton.BROADCAST_PAUSE.ordinal()) {
            return new C0QIP();
        }
        if (i == ToolbarButton.BROADCAST_RESTART.ordinal()) {
            return new C078W() { // from class: X.06bq
                public DataCenter a;

                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
                        OperateMonitor.onClick(view, C1683906bq.class.getName());
                        LIZ(this, view);
                    }
                }

                @Override // X.C078W
                public final void LLLLLLIL(View view, DataCenter dataCenter) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                    Map<String, String> mapLIZ = C1448200ngF.LIZ();
                    mapLIZ.put("icon_type", "live_restart");
                    if (LivePluginProperties.LIVE_BROADCAST_RESTART_POPUP_IS_SHOWING.LIZ().booleanValue()) {
                        mapLIZ.put("bubble_type", "live_restart");
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_more_function_panel_icon_show", mapLIZ, C274780Aj3.class);
                    this.a = dataCenter;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.C1683906bq r8, android.view.View r9) {
                    /*
                        Method dump skipped, instructions count: 306
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1683906bq.LIZ(X.06bq, android.view.View):void");
                }
            };
        }
        if (i == ToolbarButton.ANCHOR_SHOW.ordinal()) {
            Object obj2 = args.get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.Context");
            return new ToolbarAnchorShowBehavior((Context) obj2);
        }
        if (i == ToolbarButton.ADVANCE_ANNOUNCEMENT.ordinal() && C06A6.LIZ.getValue().booleanValue()) {
            return new C078W() { // from class: X.0o0H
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
                public final RedDot q() {
                    RedDot redDot = C1770006pj.LIZ;
                    return C1770006pj.LJIL;
                }

                @Override // X.C078W
                public final boolean showRedDot() {
                    Boolean boolLIZ = LivePluginProperties.LIVE_MORE_PANEL_ANNOUNCEMENT_DOT_SHOW.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                    return boolLIZ.booleanValue();
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1460620o0H.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C1460620o0H c1460620o0H, View view) {
                    Context context;
                    c1460620o0H.getClass();
                    String simpleName = null;
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
                    if (fragmentActivityLIZIZ != null) {
                        if (C950560ajb.LIZ.getValue().booleanValue()) {
                            ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(fragmentActivityLIZIZ, OpenAnnounceBaseConfig.LIZLLL.getLiveMore(), null, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT));
                        } else {
                            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openAnnouncementPushDialog(fragmentActivityLIZIZ, Boolean.TRUE);
                        }
                    }
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_MORE_PANEL_ANNOUNCEMENT_DOT_SHOW;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    C1487900oiH.LJIILIIL("live_more");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c1460620o0H.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.ToolbarAdvanceAnnouncementBehavior", "com_bytedance_android_live_broadcast_toolbar_ToolbarAdvanceAnnouncementBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        }
        if (i != ToolbarButton.FLOW_FEEDBACK.ordinal() || !C1139704Rc.LIZ()) {
            return null;
        }
        Object obj3 = args.get(0);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.content.Context");
        return new C06P8((Context) obj3);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i) {
        if (i == 1) {
            return new C657540Pjx(context);
        }
        if (i == 0) {
            return new C657080PjD(context, interfaceC639450Ovs);
        }
        return new C657540Pjx(context);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        if (fragmentActivity != null) {
            RoomChoosePVCountDialog.Companion.getClass();
            RoomChoosePVCountDialog roomChoosePVCountDialog = new RoomChoosePVCountDialog();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            roomChoosePVCountDialog.show(supportFragmentManager, "RoomChoosePVCountDialog");
        }
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        FragmentManager supportFragmentManager;
        RoomIntroMediaDialog roomIntroMediaDialog = new RoomIntroMediaDialog();
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            roomIntroMediaDialog.show(supportFragmentManager, ((IRoomIntroService) ServiceManager.LJIIJ(IRoomIntroService.class)).getRoomIntroDialogTag());
        }
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJIIJJI(Context context, String str, Error error) {
        if (context != null) {
            LiveStreamCreateFailDialog.Companion.getClass();
            ALogger.e("LiveStreamCreateFailDialog", "not localTest");
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a4d7);
            if (context instanceof FragmentActivity) {
                C0BVD.LIZ().getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LIZLLL = strLJJIII;
                c297850BfA.LJIIJ = false;
                builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS547S0100000_20(context, 0));
                builder.LJII();
                ALogger.e("LiveStreamCreateFailDialog", "show livedialog");
                return;
            }
            ToastUtil.centerToast(strLJJIII);
            ALogger.e("LiveStreamCreateFailDialog", "not FragmentActivity, show toast");
        }
    }

    @Override // X.InterfaceC1447900nfl
    public final C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z) {
        return new C670490QBo(context, c312720C7n, str, z);
    }

    @Override // X.InterfaceC1447900nfl
    public final void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk) {
        Intrinsics.checkNotNullParameter(context, "context");
        AddAnchorShowDialog.Companion.getClass();
        AddAnchorShowDialog addAnchorShowDialog = new AddAnchorShowDialog();
        addAnchorShowDialog.setMContext(context);
        addAnchorShowDialog.setCallback(interfaceC1369305Hk);
        addAnchorShowDialog.setMaxItemCount(i);
        addAnchorShowDialog.setInputMaxLength(i2);
        if (context instanceof FragmentActivity) {
            addAnchorShowDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "AddAnchorShowDialog");
            ALogger.d("AddAnchorShowDialog", "show AddAnchorShowDialog");
        } else {
            ALogger.d("AddAnchorShowDialog", "invalid context");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    @Override // X.InterfaceC1447900nfl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(android.content.Context r11, X.InterfaceC639450Ovs r12, boolean r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.BroadcastCommonService.LJIILL(android.content.Context, X.0Ovs, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2) {
        return new C670480QBn(context, str, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), c0pl2);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.HAS_CLICKED_ROOM_INTRO_SETTING;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        ((IRoomIntroService) ServiceManager.LJIIJ(IRoomIntroService.class)).openRoomIntroDialog(fragmentActivity, room, liveMode, l, c1442240nWd, function1, function12);
    }

    @Override // X.InterfaceC1447900nfl
    public final AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, ? extends Object> map, final Function2<? super String, ? super WebView, Void> function2, final Function2<? super String, ? super Throwable, Void> function22) {
        WebBDXBridge webBdxBridge;
        if (uri == null || TextUtils.isEmpty(RouterServiceKt.getQueryParameterSafely(uri, "url")) || str == null || str.length() == 0 || context == null) {
            return null;
        }
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, str);
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        AnnieXWebModelBuilder annieXWebModelBuilder = new AnnieXWebModelBuilder(null, "webcast", null, 5, null);
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AnnieXWebModel annieXWebModelLIZIZ = AnnieXWebModelBuilder.LIZIZ(annieXWebModelBuilder, string, map, 112);
        AnnieXWebKit annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(context, "webcast");
        if (methodFinder != null && (webBdxBridge = annieXWebKitCreateWebView.getWebBdxBridge()) != null) {
            webBdxBridge.addCustomMethodFinder(methodFinder, 0);
        }
        annieXWebKitCreateWebView.loadUri(context, new IAnnieXWebLifecycle() { // from class: X.0qYg
            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadStart(String str2, WebView webView) {
                ALogger.d("BroadcastCommonService", "onLoadStart");
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onRuntimeReady(String str2, WebView webView) {
                ALogger.d("BroadcastCommonService", "onRuntimeReady");
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadUriSuccess(String str2, WebView webView) {
                ALogger.d("BroadcastCommonService", "onLoadUriSuccess");
                Function2<String, WebView, Void> function23 = function2;
                if (function23 != null) {
                    function23.invoke(str2, webView);
                }
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onViewDestroy(String str2, WebView webView, Throwable th) {
                ALogger.d("BroadcastCommonService", "onViewDestroy");
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadFail(String str2, WebView webView, Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ALogger.d("BroadcastCommonService", "onLoadFail");
                Function2<String, Throwable, Void> function23 = function22;
                if (function23 != null) {
                    function23.invoke(str2, e);
                }
            }
        }, annieXWebModelLIZIZ, new ContextProviderFactory());
        return annieXWebKitCreateWebView;
    }
}
