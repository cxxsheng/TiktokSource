package com.bytedance.android.live.broadcastgame.opengame;

import X.C04YG;
import X.C06QE;
import X.C06QL;
import X.C06RT;
import X.C078A;
import X.C078W;
import X.C0I7P;
import X.C1460750o0U;
import X.C1462310o30;
import X.C1463530o4y;
import X.C1464260o69;
import X.C1465000o7L;
import X.C1465170o7c;
import X.C1465820o8f;
import X.C1673506aA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import X.InterfaceC1463510o4w;
import X.InterfaceC1464760o6x;
import X.InterfaceC1464820o73;
import X.InterfaceC1772006q3;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.runtime.AnchorPluginRuntime;
import com.bytedance.android.live.broadcastgame.opengame.test.OpenGameTestHelper;
import com.bytedance.android.live.broadcastgame.opengame.view.InteractivePlayStartIntroLynxDialog;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.view.InteractGameFeedbackDialog;
import com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.live.livecontainer.LiveOpenContainerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformService implements InterfaceC1464820o73 {
    public WeakReference<InterfaceC1464760o6x> LIZ;
    public Disposable LIZIZ;

    @Override // X.InterfaceC1464820o73
    public final void getOpenGameClient() {
    }

    @Override // X.InterfaceC1464820o73
    public final void getXplayGlobalService() {
        XplayGlobalServiceImpl xplayGlobalServiceImpl = XplayGlobalServiceImpl.LIZ;
    }

    @Override // X.InterfaceC1464820o73
    public final C1465820o8f LJ() {
        return new C1465820o8f();
    }

    @Override // X.InterfaceC1464820o73
    public final OpenGameTestHelper LJFF() {
        return new OpenGameTestHelper();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06QE] */
    @Override // X.InterfaceC1464820o73
    public final C06QE LJIIIIZZ() {
        return new C078W() { // from class: X.06QE
            public View a;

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
                    OperateMonitor.onClick(view, C06QE.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
                Intrinsics.checkNotNullParameter(command, "command");
                if (command instanceof C04OH) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("command: ");
                    command.getClass();
                    sb.append(0);
                    sb.append(' ');
                    sb.append((String) null);
                    sb.append(' ');
                    sb.append((String) null);
                    ALogger.d("AudienceOpenGameBehavior", StringBuilderCache.release(sb));
                    C1673506aA.LJFF().LIZ(ToolbarButton.OPEN_PLATFORM_GAME.extended());
                    C1929207aJ.w.getClass();
                    C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                    if (c1929207aJLIZ != null && (interfaceC1162204ZtMl1 = c1929207aJLIZ.ml1()) != null) {
                        interfaceC1162204ZtMl1.setValue(Boolean.TRUE);
                    }
                }
            }

            @Override // X.C078W
            public final void j0(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                this.a = view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
                View view2 = this.a;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m4r);
                }
                DataCenterExtensionsKt.common(dataCenter).isAnchor();
                C1673506aA.LJFF().LJ(ToolbarButton.OPEN_PLATFORM_GAME.extended());
            }

            public static void LIZ(C06QE c06qe, View view) {
                String simpleName;
                c06qe.getClass();
                RxBus.LIZJ().LIZ(new C1859907Ac(0));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06qe.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.beh.AudienceOpenGameBehavior", "com_bytedance_android_live_broadcastgame_opengame_behavior_AudienceOpenGameBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // X.InterfaceC1464820o73
    public final List<Class<?>> getAllOpenPlatformActivity() {
        return CollectionsKt__CollectionsJVMKt.listOf(FullScreenOpenPanel.class);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.06QL] */
    @Override // X.InterfaceC1464820o73
    public final C06QL LJI() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        Intrinsics.checkNotNullExpressionValue(c06rtLIZJ, "folded(...)");
        return new InterfaceC1772006q3(c06rtLIZJ) { // from class: X.06QL
            public View a;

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

            @Override // X.InterfaceC1772006q3
            public final void onShow() {
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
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

            @Override // X.InterfaceC1772006q3
            public final void fA() {
                ToastUtil.centerToast(C06QM.LIZ.getValue().LIZJ());
            }

            @Override // X.InterfaceC1772006q3
            public final boolean Mu() {
                InterfaceC1162704Zy<Boolean> interfaceC1162704ZyDl1;
                C1929207aJ.w.getClass();
                C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                if (c1929207aJLIZ != null && (interfaceC1162704ZyDl1 = c1929207aJLIZ.dl1()) != null) {
                    return Intrinsics.areEqual(interfaceC1162704ZyDl1.getValue(), Boolean.TRUE);
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(c06rtLIZJ, "toolbarManager");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C06QL.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                Intrinsics.checkNotNullParameter(command, "command");
                if (!(command instanceof C04OH)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("command: ");
                command.getClass();
                sb.append(0);
                sb.append(' ');
                sb.append((String) null);
                sb.append(' ');
                sb.append((String) null);
                ALogger.d("AudienceGameToolbarEntranceBehavior", StringBuilderCache.release(sb));
                Intrinsics.checkNotNullParameter(null, "name");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("显示观众端入口: ");
                sb2.append((String) null);
                ALogger.d("OpenPlatformLog", StringBuilderCache.release(sb2));
                throw null;
            }

            @Override // X.C078W
            public final void j0(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                this.a = view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
                View view2 = this.a;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m4r);
                }
                DataCenterExtensionsKt.common(dataCenter).isAnchor();
            }

            public static void LIZ(C06QL c06ql, View view) {
                String simpleName;
                c06ql.getClass();
                RxBus.LIZJ().LIZ(new C1859907Ac("from_temp_area"));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06ql.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.beh.AudienceLynxGameToolbarEntranceBehavior", "com_bytedance_android_live_broadcastgame_opengame_behavior_AudienceLynxGameToolbarEntranceBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // X.InterfaceC1464820o73
    public final void deleteData(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        ((ArrayList) C1462310o30.LIZ).remove(appId);
    }

    @Override // X.InterfaceC1464820o73
    public final void addItemToDataCacheHelper(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        ArrayList arrayList = (ArrayList) C1462310o30.LIZ;
        if (arrayList.contains(appId)) {
            arrayList.remove(appId);
        }
        arrayList.add(0, appId);
    }

    @Override // X.InterfaceC1464820o73
    public final void preloadOpenPlatformGame(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsKt.isBlank(schema)) {
            return;
        }
        LiveOpenContainerProvider.INSTANCE.preloadSonicGame(schema);
    }

    @Override // X.InterfaceC1464820o73
    public final void closeOpenPlatformGame(String schema) {
        InterfaceC1464760o6x interfaceC1464760o6x;
        String str;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value;
        Intrinsics.checkNotNullParameter(schema, "schema");
        WeakReference<InterfaceC1464760o6x> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC1464760o6x = weakReference.get()) != null) {
            if (StringsKt__StringsKt.isBlank(schema)) {
                interfaceC1464760o6x.LIZIZ("game_promote");
                return;
            }
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ == null || (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (str = value.LIZ) == null) {
                str = "";
            }
            if (C1465170o7c.LIZ(schema, str)) {
                return;
            }
            interfaceC1464760o6x.LIZIZ("game_promote");
        }
    }

    @Override // X.InterfaceC1464820o73
    public final String decryptUserInfo(String cipherText) {
        Long lValueOf;
        String strLJIIIIZZ;
        InterfaceC1464760o6x interfaceC1464760o6x;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        WeakReference<InterfaceC1464760o6x> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC1464760o6x = weakReference.get()) != null) {
            strLJIIIIZZ = interfaceC1464760o6x.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (lValueOf == null || strLJIIIIZZ == null || cipherText.length() == 0) {
            return null;
        }
        return C0I7P.LIZIZ(lValueOf.longValue(), cipherText, strLJIIIIZZ);
    }

    @Override // X.InterfaceC1464820o73
    public final OpenPlatformFeatureIconBehavior LIZIZ(C1463530o4y item, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new OpenPlatformFeatureIconBehavior(item, interfaceC1462190o2o);
    }

    @Override // X.InterfaceC1464820o73
    public final InteractGameFeedbackDialog openOuterGameFeedback(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        InteractGameFeedbackDialog interactGameFeedbackDialog = new InteractGameFeedbackDialog(context, 0L, 0L, 2, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(interactGameFeedbackDialog);
        return interactGameFeedbackDialog;
    }

    @Override // X.InterfaceC1464820o73
    public final Disposable openCertificatePage(Context context, Function0<Unit> onCertificate) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCertificate, "onCertificate");
        StringBuilder sb = StringBuilderCache.get();
        ILiveService liveService = TTLiveService.getLiveService();
        String str2 = "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?hide_nav_bar=1&__live_platform__=webcast";
        if (liveService != null && (str = (String) liveService.getLiveSettingValue("live_verify_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?hide_nav_bar=1&__live_platform__=webcast")) != null) {
            str2 = str;
        }
        sb.append(str2);
        sb.append("&enter_from=toybox");
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).openLiveBrowser(StringBuilderCache.release(sb), new Bundle(), context);
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(LiveRealStartEvent.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (OpenPlatformService) onCertificate, (Function0<Unit>) 59), 233));
        this.LIZIZ = disposableSubscribe;
        return disposableSubscribe;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:60|(1:62)(39:145|(2:(1:148)(1:150)|149)|64|(1:144)(1:68)|69|(1:71)(34:138|(2:(1:141)(1:143)|142)|73|(1:75)|76|(1:78)(2:130|(1:(1:133))(2:(1:135)(1:137)|136))|79|(1:81)(27:124|(2:(1:127)(1:129)|128)|83|(1:85)(24:118|(2:(1:121)(1:123)|122)|87|(1:89)(1:117)|90|(1:92)(19:111|(2:(1:114)(1:116)|115)|94|(1:96)(1:110)|97|(1:99)(14:105|(2:(1:108)|109)|101|(2:104|102)|300|151|287|152|(3:156|(2:159|157)|301)|160|289|(9:291|162|(1:164)(1:165)|166|169|(1:172)|173|285|174)(0)|181|(2:183|184)(1:305))|100|101|(1:102)|300|151|287|152|(4:154|156|(1:157)|301)|160|289|(0)(0)|181|(0)(0))|93|94|(0)(0)|97|(0)(0)|100|101|(1:102)|300|151|287|152|(0)|160|289|(0)(0)|181|(0)(0))|86|87|(0)(0)|90|(0)(0)|93|94|(0)(0)|97|(0)(0)|100|101|(1:102)|300|151|287|152|(0)|160|289|(0)(0)|181|(0)(0))|82|83|(0)(0)|86|87|(0)(0)|90|(0)(0)|93|94|(0)(0)|97|(0)(0)|100|101|(1:102)|300|151|287|152|(0)|160|289|(0)(0)|181|(0)(0))|72|73|(0)|76|(0)(0)|79|(0)(0)|82|83|(0)(0)|86|87|(0)(0)|90|(0)(0)|93|94|(0)(0)|97|(0)(0)|100|101|(1:102)|300|151|287|152|(0)|160|289|(0)(0)|181|(0)(0))|63|64|(2:66|144)(0)|69|(0)(0)|72|73|(0)|76|(0)(0)|79|(0)(0)|82|83|(0)(0)|86|87|(0)(0)|90|(0)(0)|93|94|(0)(0)|97|(0)(0)|100|101|(1:102)|300|151|287|152|(0)|160|289|(0)(0)|181|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0503, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0505, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024d A[LOOP:1: B:102:0x0247->B:104:0x024d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0436 A[Catch: all -> 0x0503, TryCatch #1 {all -> 0x0503, blocks: (B:152:0x042f, B:154:0x0436, B:156:0x043c, B:157:0x044a, B:159:0x0450, B:160:0x045e), top: B:287:0x042f }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0450 A[Catch: all -> 0x0503, LOOP:2: B:157:0x044a->B:159:0x0450, LOOP_END, TryCatch #1 {all -> 0x0503, blocks: (B:152:0x042f, B:154:0x0436, B:156:0x043c, B:157:0x044a, B:159:0x0450, B:160:0x045e), top: B:287:0x042f }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04ad A[Catch: all -> 0x04b6, TryCatch #3 {all -> 0x04b6, blocks: (B:162:0x049f, B:164:0x04a5, B:166:0x04b2, B:165:0x04ad), top: B:291:0x049f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x049f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0226  */
    @Override // X.InterfaceC1464820o73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openOpenPlatformGame(java.lang.String r40, java.util.Map<java.lang.String, ? extends java.lang.Object> r41) {
        /*
            Method dump skipped, instructions count: 1966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.OpenPlatformService.openOpenPlatformGame(java.lang.String, java.util.Map):void");
    }

    @Override // X.InterfaceC1464820o73
    public final Single<Boolean> showOpenGameAuthDialog(final Context context, final DataCenter dataCenter, final C1463530o4y gameItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Single<Boolean> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0o66
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Context context2 = context;
                DataCenter dataCenter2 = dataCenter;
                C1463530o4y gameItem2 = gameItem;
                C1461250o1I gameManager = new InterfaceC1464760o6x() { // from class: X.0o1I
                    @Override // X.InterfaceC1464760o6x
                    public final void LIZIZ(String reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LIZJ(boolean z) {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LIZLLL(String str, Map<String, String> map) {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public void LJ(String str, Map<String, String> map, C1465860o8j c1465860o8j) {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LJI(C1463530o4y gameItem3) {
                        Intrinsics.checkNotNullParameter(gameItem3, "gameItem");
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final String LJIIIIZZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LJIIIZ(long j, String appId, String schema, Map<String, ? extends Object> params, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LJIIJJI(String params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void LJIIL() {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void onDestroy() {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final void stopGameCastToAudience() {
                    }

                    @Override // X.InterfaceC1464760o6x
                    public final String getGameCategory() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("Not yet implemented");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }
                };
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                Intrinsics.checkNotNullParameter(gameItem2, "gameItem");
                Intrinsics.checkNotNullParameter(gameManager, "gameManager");
                new InteractivePlayStartIntroLynxDialog(context2, gameItem2, gameManager, dataCenter2).LJ(new C1464330o6G(emitter));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0o62] */
    @Override // X.InterfaceC1464820o73
    public final void LIZ(Context context, String appId, final C1464260o69 fetchGameItemCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(fetchGameItemCallBack, "fetchGameItemCallBack");
        ((AbsOpenFeaturePanelViewModel) ViewModelProviders.of((FragmentActivity) context).get(LiveOpenFeaturePanelViewModel.class)).bl1().LIZIZ(appId, new InterfaceC1463510o4w() { // from class: X.0o62
            @Override // X.InterfaceC1463510o4w
            public final void onFailed() {
                fetchGameItemCallBack.onFail();
            }

            @Override // X.InterfaceC1463510o4w
            public final void LIZ(C1463530o4y gameItem) {
                Intrinsics.checkNotNullParameter(gameItem, "gameItem");
                fetchGameItemCallBack.LIZ(gameItem);
            }
        });
    }

    @Override // X.InterfaceC1464820o73
    public final ToolbarOpenPlatformBehavior LIZLLL(Context context, DataCenter dataCenter, Function2 behaviorFactory, C078A createFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
        Intrinsics.checkNotNullParameter(createFactory, "createFactory");
        return new ToolbarOpenPlatformBehavior(context, dataCenter, behaviorFactory, createFactory);
    }

    @Override // X.InterfaceC1464820o73
    public final AudiencePluginManager LJII(Context context, DataCenter dataCenter, long j, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        AudiencePluginManager audiencePluginManager = new AudiencePluginManager(context, dataCenter, j, containerView);
        this.LIZ = new WeakReference<>(audiencePluginManager);
        return audiencePluginManager;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0o7L, java.lang.Object] */
    @Override // X.InterfaceC1464820o73
    public final C1465000o7L LIZJ(InterfaceC639450Ovs liveStream, Context context, DataCenter dataCenter, long j, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        ?? r1 = new LiveBasePluginManager(liveStream, context, dataCenter, j, containerView) { // from class: X.0o7L
            public final InterfaceC639450Ovs l;

            @Override // X.InterfaceC1465420o81
            public final void onStartFailed(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C1465310o7q.LJ("AudiencePluginManager", "start plugin failed ", ", errorCode: ", -1, ", errorMsg: ", errorMsg);
                this.g = null;
                this.f = null;
            }

            @Override // X.InterfaceC1464760o6x
            public final void LJ(String str, Map<String, String> map, C1465860o8j c1465860o8j) {
                LIZLLL(str, map);
            }

            @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager
            public final InterfaceC1465010o7M LJIILIIL(Context context2, long j2, DataCenter dataCenter2, C1465030o7O gameIMManager, PluginType pluginType) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
                Intrinsics.checkNotNullParameter(pluginType, "pluginType");
                InterfaceC639450Ovs interfaceC639450Ovs = this.l;
                C1465130o7Y c1465130o7Y = this.i;
                OpenPlatformBaseDebugger openPlatformBaseDebugger = null;
                if (c1465130o7Y != null && c1465130o7Y.LIZ) {
                    openPlatformBaseDebugger = c1465130o7Y.LIZIZ;
                }
                return new AnchorPluginRuntime(context2, dataCenter2, j2, interfaceC639450Ovs, gameIMManager, openPlatformBaseDebugger);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
                PreviewSourceParam value;
                super(context, dataCenter, j, containerView);
                Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(containerView, "containerView");
                this.l = liveStream;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String originalRawString = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406epRo1 = roomContextLIZLLL.ro1()) != null && (value = interfaceC1702406epRo1.getValue()) != null) {
                    originalRawString = value.getOriginalRawString();
                }
                PluginType pluginType = PluginType.UNKNOWN_TYPE;
                if (originalRawString != null && originalRawString.length() != 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(originalRawString);
                        if (jSONObject.has("timor_schema") && jSONObject.has("open_type") && jSONObject.has("enter_from")) {
                            C1431240nEt c1431240nEt = PluginType.Companion;
                            String string = JSONObjectProtectorUtils.getString(jSONObject, "timor_schema");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            c1431240nEt.getClass();
                            PluginType pluginTypeLIZ = C1431240nEt.LIZ(string);
                            if (pluginTypeLIZ != null) {
                                pluginType = pluginTypeLIZ;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.ope120", "gmicdemod1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                pluginType = pluginType == PluginType.UNKNOWN_TYPE ? PluginType.LYNX : pluginType;
                if (pluginType != PluginType.MINI_APP) {
                    this.i.LIZ(pluginType, this.b, this.c, this.e, this, linkedHashMap);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
            @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1464760o6x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIZ(long r11, java.lang.String r13, java.lang.String r14, java.util.Map<java.lang.String, ? extends java.lang.Object> r15, boolean r16, boolean r17) {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1465000o7L.LJIIIZ(long, java.lang.String, java.lang.String, java.util.Map, boolean, boolean):void");
            }
        };
        this.LIZ = new WeakReference<>(r1);
        return r1;
    }

    @Override // X.InterfaceC1464820o73
    public final OpenGameReportDialog openOuterGameReport(Context context, String develop, String appId, String appName, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(develop, "develop");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        OpenGameReportDialog openGameReportDialog = new OpenGameReportDialog(context, develop, appId, appName, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(openGameReportDialog);
        return openGameReportDialog;
    }
}
