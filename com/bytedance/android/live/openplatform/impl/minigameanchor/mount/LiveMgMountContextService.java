package com.bytedance.android.live.openplatform.impl.minigameanchor.mount;

import X.AbstractC1465370o7w;
import X.C07Y1;
import X.C0XNL;
import X.C1460750o0U;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1462010o2W;
import X.C1463170o4O;
import X.C1467430oBG;
import X.C1467610oBY;
import X.C1467750oBm;
import X.C1467800oBr;
import X.C1467810oBs;
import X.C1467820oBt;
import X.C1468080oCJ;
import X.C1468090oCK;
import X.C1469690oEu;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C18537077s;
import X.C268930AZc;
import X.C297850BfA;
import X.C637580Osr;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformMgClient;
import com.bytedance.android.live.openplatform.impl.minigameanchor.api.MiniGameAnchorApi;
import com.bytedance.android.live.openplatform.impl.minigameanchor.api.response.StartGameResponse;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastFloatDialog;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.utils.MiniGameLiveJsBridgeUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS108S0400000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveMgMountContextService extends AbstractC1465370o7w {
    public static final /* synthetic */ int h = 0;
    public String a;
    public String b;
    public boolean c;
    public long d;
    public boolean e;
    public C1467750oBm f;
    public HybridDialog g;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        LJIJ(null);
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJI(getOpenPlatformContext().c, C18537077s.LJ);
    }

    public final void LJIIL() {
        String strRelease;
        String strLJII;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        C1467750oBm value;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ == null || (interfaceC1162704ZyAl1 = c1461850o2GLIZ.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null || (strRelease = value.LJII) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://");
            sb.append(SchemaInfo.Host.MICROGAME);
            sb.append("?app_id=");
            sb.append(this.b);
            strRelease = StringBuilderCache.release(sb);
        }
        C1469690oEu c1469690oEu = new C1469690oEu(strRelease);
        c1469690oEu.LJFF(SchemaInfo.LaunchMode.HOST_STACK);
        C1467820oBt c1467820oBt = (C1467820oBt) getOpenPlatformContext().LIZIZ(C1467820oBt.class);
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ == null || (strLJII = schemaInfoLIZJ.LJII()) == null) {
            strLJII = "";
        }
        c1467820oBt.LJIIJ(strLJII, new ALambdaS914S0100000_30(this, 965));
    }

    public final void LJIIIZ() {
        String str;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl12;
        C1467750oBm value2;
        HybridDialog hybridDialog = this.g;
        if (hybridDialog != null) {
            hybridDialog.dismiss();
        }
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyAl12 = c1461850o2GLIZ.al1()) != null && (value2 = interfaceC1162704ZyAl12.getValue()) != null) {
            str = value2.LJIILL;
        } else {
            str = null;
        }
        C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
        if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ2.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(null);
        }
        C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
        if (c1461850o2GLIZ3 != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ3.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(null);
        }
        ((MiniGameCommonJsbContextService) getOpenPlatformContext().LIZIZ(MiniGameCommonJsbContextService.class)).LJI();
        LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) getOpenPlatformContext().LIZIZ(LiveMgCastContextService.class);
        liveMgCastContextService.LJIILJJIL(this.b, "unmount game");
        liveMgCastContextService.LJI();
        ((C1462010o2W) getOpenPlatformContext().LIZIZ(C1462010o2W.class)).LJI(false);
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
        ((MiniGameContext) openPlatformContext).LJIIJ(null);
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
        if (c1461850o2GLIZ4 == null || (interfaceC1162204ZtCl1 = c1461850o2GLIZ4.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null) {
            value = "";
        }
        rxBusLIZJ.LIZ(new C1463170o4O(value, ReloadPanelType.FROM_CAHCE, false, false, 4));
        if (!TextUtils.isEmpty(str)) {
            ((AnchorMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class)).reportLiveRoomMgAppLog("livesdk_live_game_end", null);
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.d;
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            }
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_game_duration", map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMgMountContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "";
        this.b = "";
    }

    public final void LJIJ(Function1<? super Boolean, Unit> function1) {
        long j;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        if (this.c) {
            Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
            MiniGameAnchorApi miniGameAnchorApi = (MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class);
            String str = this.a;
            Room room = getOpenPlatformContext().g;
            if (room != null) {
                j = room.appId;
            } else {
                j = -1;
            }
            Observable<C941030aUE<Object>> observableRequestGameStop = miniGameAnchorApi.requestGameStop(str, j, getOpenPlatformContext().f);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableRequestGameStop.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30((Function1) function1, (Function1<? super String, Unit>) this, (LiveMgMountContextService) 113), 422), new AConsumerS117S0100000_30((Function1) new ALambdaS900S0100000_16(function1, (Function1<? super Throwable, Unit>) 12), 422));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null) {
                interfaceC1162704ZyBl1.setValue(null);
            }
            InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ2 != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ2.gl1()) != null) {
                interfaceC1162204ZtGl1.setValue(Boolean.FALSE);
            }
        }
    }

    public final void LJIIJ(boolean z) {
        LiveMgCastFloatDialog liveMgCastFloatDialog;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        Object obj;
        C1461850o2G c1461850o2GLIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl12;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl12;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl12;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl13;
        this.c = z;
        DataCenter dataCenter = getOpenPlatformContext().c;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_update_live_game_candy_toolbar_status", Boolean.valueOf(z));
        }
        if (z) {
            HybridDialog hybridDialog = this.g;
            if (hybridDialog != null) {
                hybridDialog.dismiss();
            }
            C1467750oBm c1467750oBm = this.f;
            if (c1467750oBm != null) {
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyAl13 = c1461850o2GLIZ2.al1()) != null) {
                    interfaceC1162704ZyAl13.setValue(this.f);
                }
                OpenPlatformMgInfoModel openPlatformMgInfoModel = new OpenPlatformMgInfoModel();
                openPlatformMgInfoModel.setAppId(c1467750oBm.LIZ);
                openPlatformMgInfoModel.setAppName(c1467750oBm.LIZIZ);
                openPlatformMgInfoModel.setAppIcon(c1467750oBm.LIZJ);
                openPlatformMgInfoModel.setGameType(c1467750oBm.LIZLLL);
                openPlatformMgInfoModel.setTaskId(c1467750oBm.LJ);
                C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
                if (c1461850o2GLIZ3 != null && (interfaceC1162704ZyEl12 = c1461850o2GLIZ3.el1()) != null) {
                    interfaceC1162704ZyEl12.setValue(openPlatformMgInfoModel);
                }
                LJIIL();
                ((AnchorMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class)).reportLiveRoomMgAppLog("livesdk_live_game_start", null);
            }
            this.f = null;
            C1461850o2G.o.getClass();
            C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
            if (c1461850o2GLIZ4 != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ4.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
                InteractGameContext.o.getClass();
                InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
                if (interactGameContextLIZJ != null && (interfaceC1162204ZtGl12 = interactGameContextLIZJ.gl1()) != null) {
                    interfaceC1162204ZtGl12.setValue(Boolean.TRUE);
                }
                if (C637580Osr.LIZ()) {
                    DataCenter dataCenter2 = getOpenPlatformContext().c;
                    if (dataCenter2 != null) {
                        obj = dataCenter2.get("data_live_mode", (String) LiveMode.VIDEO);
                    } else {
                        obj = null;
                    }
                    if (obj == LiveMode.VIDEO) {
                        String appId = value.getAppId();
                        String str = "";
                        if (appId == null) {
                            appId = "";
                        }
                        RxBus.LIZJ().LIZ(new C1463170o4O(appId, null, true, true, 2));
                        C1461850o2G c1461850o2GLIZ5 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ5 != null && (interfaceC1162204ZtCl1 = c1461850o2GLIZ5.cl1()) != null) {
                            interfaceC1162204ZtCl1.setValue(appId);
                        }
                        C1461850o2G c1461850o2GLIZ6 = C1461910o2M.LIZ();
                        if ((c1461850o2GLIZ6 == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1461850o2GLIZ6.h.LIZ(c1461850o2GLIZ6, C1461850o2G.p[5])) == null || interfaceC1162304Zu2.getValue() == null) && (c1461850o2GLIZ = C1461910o2M.LIZ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.h.LIZ(c1461850o2GLIZ, C1461850o2G.p[5])) != null) {
                            interfaceC1162304Zu.setValue(appId);
                        }
                        InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
                        if (interactGameContextLIZJ2 != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ2.bl1()) != null) {
                            String appId2 = value.getAppId();
                            if (appId2 == null) {
                                appId2 = "";
                            }
                            String appName = value.getAppName();
                            if (appName == null) {
                                appName = "";
                            }
                            C1460750o0U c1460750o0U = new C1460750o0U(appId2, appName, InteractID.OpenMicroGame);
                            String appIcon = value.getAppIcon();
                            if (appIcon != null) {
                                str = appIcon;
                            }
                            c1460750o0U.LIZLLL = str;
                            interfaceC1162704ZyBl1.setValue(c1460750o0U);
                        }
                        C1461850o2G c1461850o2GLIZ7 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ7 == null || (interfaceC1162704ZyAl12 = c1461850o2GLIZ7.al1()) == null || interfaceC1162704ZyAl12.getValue() == null) {
                            C1467750oBm c1467750oBm2 = new C1467750oBm("", "", "", "", "", "", -1, null, Boolean.TRUE, Boolean.FALSE, "", 1, "", 0, null);
                            c1467750oBm2.LIZ = value.getAppId();
                            c1467750oBm2.LIZIZ = value.getAppName();
                            c1467750oBm2.LIZJ = value.getAppIcon();
                            c1467750oBm2.LIZLLL = value.getGameType();
                            c1467750oBm2.LJ = value.getTaskId();
                            C1461850o2G c1461850o2GLIZ8 = C1461910o2M.LIZ();
                            if (c1461850o2GLIZ8 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ8.al1()) != null) {
                                interfaceC1162704ZyAl1.setValue(c1467750oBm2);
                            }
                        }
                        ((C1462010o2W) getOpenPlatformContext().LIZIZ(C1462010o2W.class)).LJI(true);
                    }
                }
            }
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ3 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ3 != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ3.gl1()) != null) {
                interfaceC1162204ZtGl1.setValue(Boolean.TRUE);
            }
            LiveMgCastContextService liveMgCastContextService = (LiveMgCastContextService) getOpenPlatformContext().LIZIZ(LiveMgCastContextService.class);
            if (ActivityUtil.LIZ.isSameWithTopActivity(liveMgCastContextService.getOpenPlatformContext().b)) {
                if (liveMgCastContextService.c == null) {
                    Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                    Intrinsics.checkNotNull(topActivity);
                    liveMgCastContextService.c = new LiveMgCastFloatDialog(topActivity, liveMgCastContextService.getOpenPlatformContext(), 51);
                }
                LiveMgCastFloatDialog liveMgCastFloatDialog2 = liveMgCastContextService.c;
                if (liveMgCastFloatDialog2 != null && !liveMgCastFloatDialog2.isShowing() && (liveMgCastFloatDialog = liveMgCastContextService.c) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveMgCastFloatDialog);
                    return;
                }
                return;
            }
            return;
        }
        LJIIIZ();
    }

    public static final void LJIILL(LiveMgMountContextService liveMgMountContextService, String str) {
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity(), str);
        LJIILLIIL(liveMgMountContextService, "knowmore");
    }

    public static final void LJIILLIIL(LiveMgMountContextService liveMgMountContextService, String str) {
        String str2;
        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        C1467750oBm c1467750oBm = liveMgMountContextService.f;
        if (c1467750oBm != null) {
            str2 = c1467750oBm.LJIILL;
        } else {
            str2 = null;
        }
        map.put("source", C1467610oBY.LIZ(str2));
        map.put("click_type", str);
        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("mp_star_task_authorization_click", map);
    }

    public final void LJI(Context context, C1467750oBm c1467750oBm) {
        MiniGameAnchorApi miniGameAnchorApi = (MiniGameAnchorApi) LiveOpenPlatformMgClient.LIZLLL.getValue().LIZ(MiniGameAnchorApi.class);
        String str = c1467750oBm.LJ;
        if (str == null) {
            str = "0";
        }
        Observable<C941030aUE<C1467800oBr>> observableCheckLiveThreshold = miniGameAnchorApi.checkLiveThreshold(str, 1);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCheckLiveThreshold.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, context, c1467750oBm, 38), 422), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 964), 422));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void LJII(Function1<? super C1468090oCK, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
        Observable<C941030aUE<C1468090oCK>> realTimeData = ((MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class)).getRealTimeData(getOpenPlatformContext().f, this.a);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = realTimeData.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(onSuccess, (Function1<? super RoomCreateInfo, Unit>) 525), 422), new AConsumerS117S0100000_30((Function1) new ALambdaS900S0100000_16(onFail, (Function1<? super Throwable, Unit>) 10), 422));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void LJIILIIL(Function1<? super C1468080oCJ, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
        Observable<C941030aUE<C1468080oCJ>> observableRequestLotteryConfig = ((MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class)).requestLotteryConfig(this.b, getOpenPlatformContext().f);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableRequestLotteryConfig.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(onSuccess, (Function1<? super RoomCreateInfo, Unit>) 526), 422), new AConsumerS117S0100000_30((Function1) new ALambdaS900S0100000_16(onFail, (Function1<? super Throwable, Unit>) 11), 422));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public static void LJIIIIZZ(LiveMgMountContextService liveMgMountContextService, String str, String str2) {
        boolean z;
        long j;
        Integer entranceFrom;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        long j2;
        String str3 = str;
        liveMgMountContextService.getClass();
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z = false;
        } else {
            z = true;
        }
        if (z && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
            C268930AZc.LIZIZ("LiveMgMountContextService", "request game/start fail taskId and gameId both empty.", null);
            return;
        }
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && !Intrinsics.areEqual(str3, "0")) {
            j = 1;
        } else {
            j = 2;
        }
        if (liveMgMountContextService.f != null) {
            entranceFrom = 4;
        } else {
            C1461850o2G.o.getClass();
            C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
            if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
                entranceFrom = value.getEntranceFrom();
            } else {
                entranceFrom = null;
            }
        }
        Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
        MiniGameAnchorApi miniGameAnchorApi = (MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class);
        Room room = liveMgMountContextService.getOpenPlatformContext().g;
        if (room != null) {
            j2 = room.appId;
        } else {
            j2 = -1;
        }
        long j3 = liveMgMountContextService.getOpenPlatformContext().f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        Observable<C941030aUE<StartGameResponse>> observableRequestGameStart = miniGameAnchorApi.requestGameStart(j2, j3, j, jCurrentTimeMillis, str3, str4, entranceFrom, "");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableRequestGameStart.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(liveMgMountContextService, (LiveMgMountContextService) null, (Function0<Unit>) 110), 422), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30((Function1) null, (Function1<? super String, Unit>) liveMgMountContextService, (LiveMgMountContextService) 111), 422));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        liveMgMountContextService.autoDispose(disposableSubscribe);
    }

    public final void LJIILJJIL(final List list, final Function0 function0, final boolean z) {
        String str;
        Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
        View viewInflate = LayoutInflater.from(topActivity).inflate(R.layout.__res_0x7f0d41de, (ViewGroup) null);
        final CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_p_res_0x7f0a1953);
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._9y_res_0x7f0a05f1);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b1dd);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b1dc);
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b1de);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b1da, strLJJIII, strLJJIII2, strLJJIII3);
        SpannableString spannableString = new SpannableString(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIII);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIIJ, strLJJIII, 0, false, 6, (Object) null);
        Intrinsics.checkNotNull(strLJJIII2);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIIJ, strLJJIII2, 0, false, 6, (Object) null);
        Intrinsics.checkNotNull(strLJJIII3);
        int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strLJJIIJ, strLJJIII3, 0, false, 6, (Object) null);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0oBn
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                LiveMgMountContextService.LJIILL(this.a, "https://www.xingtu.cn/protocol?id=20210530&enable_title=1");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: X.0oBo
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                LiveMgMountContextService.LJIILL(this.a, "https://www.xingtu.cn/protocol?id=20210529&enable_title=1");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }
        };
        ClickableSpan clickableSpan3 = new ClickableSpan() { // from class: X.0oBp
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                LiveMgMountContextService.LJIILL(this.a, "https://www.xingtu.cn/protocol?id=1662105635&enable_title=1");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, iIndexOf$default, iIndexOf$default + strLJJIII.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan2, iIndexOf$default2, strLJJIII2.length() + iIndexOf$default2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan3, iIndexOf$default3, strLJJIII3.length() + iIndexOf$default3, 33);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._9__res_0x7f0a05fe);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setHighlightColor(C1621630sBy.LJ(R.color.transparent));
        textView2.setText(spannableString);
        LiveDialog.Builder builder = new LiveDialog.Builder(topActivity, 0);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJ = viewInflate;
        c297850BfA.LJIIJ = true;
        c297850BfA.LJIIJJI = true;
        c297850BfA.LJIIIIZZ = new ADListenerS714S0100000_30(this, 20);
        final LiveDialog liveDialogLJII = builder.LJII();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0oBq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                if (z2) {
                    textView.setTextColor(-1);
                    textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08637d));
                    LiveMgMountContextService.LJIILLIIL(this, "tick");
                } else {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                    textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08637e));
                    LiveMgMountContextService.LJIILLIIL(this, "untick");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService$showStarAtlasAgreementDialog$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LiveMgMountContextService$showStarAtlasAgreementDialog$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LiveMgMountContextService$showStarAtlasAgreementDialog$2 liveMgMountContextService$showStarAtlasAgreementDialog$2, View view) {
                String simpleName;
                if (checkBox.isChecked()) {
                    if (z) {
                        LiveMgMountContextService.LJIIZILJ(this, list, function0, liveDialogLJII);
                    } else {
                        LiveMgMountContextService liveMgMountContextService = this;
                        Observable<C941030aUE<Object>> observableStarAuthorRegister = ((MiniGameAnchorApi) LiveOpenPlatformMgClient.LJ.getValue().LIZ(MiniGameAnchorApi.class)).starAuthorRegister(7);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Disposable disposableSubscribe = observableStarAuthorRegister.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS108S0400000_30(this, (LiveMgMountContextService) list, (List<Integer>) function0, (Function0<Unit>) liveDialogLJII, (LiveDialog) 5), 422), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(234), 422));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        liveMgMountContextService.autoDispose(disposableSubscribe);
                    }
                    LiveMgMountContextService.LJIILLIIL(this, "confirm");
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11b1d9);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(liveMgMountContextService$showStarAtlasAgreementDialog$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.mou.LiveMgMountContextService$showStarAtlasAgreementDialog$2", "com_bytedance_android_live_openplatform_impl_minigameanchor_mount_LiveMgMountContextService$showStarAtlasAgreementDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        C1467750oBm c1467750oBm = this.f;
        if (c1467750oBm != null) {
            str = c1467750oBm.LJIILL;
        } else {
            str = null;
        }
        map.put("source", C1467610oBY.LIZ(str));
        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("mp_star_task_authorization_show", map);
    }

    public static final void LJIIZILJ(LiveMgMountContextService liveMgMountContextService, List<Integer> list, Function0<Unit> function0, LiveDialog liveDialog) {
        MiniGameAnchorApi miniGameAnchorApi = (MiniGameAnchorApi) LiveOpenPlatformMgClient.LIZLLL.getValue().LIZ(MiniGameAnchorApi.class);
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string.length() == 0) {
                    sb.append(String.valueOf(iIntValue));
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(String.valueOf(iIntValue));
                }
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Observable<C941030aUE<Object>> observableSignUserAgreement = miniGameAnchorApi.signUserAgreement(string2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableSignUserAgreement.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS478S0200000_5((Function0) function0, (Function0<Unit>) liveDialog, (LiveDialog) 8), 422), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(235), 422));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        liveMgMountContextService.autoDispose(disposableSubscribe);
    }

    public static void LJIIJJI(final LiveMgMountContextService liveMgMountContextService, final Context context, C1467750oBm gameInfo, JSONObject jSONObject, final LiveDialog liveDialog, int i) {
        String str;
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        if ((i & 8) != 0) {
            liveDialog = null;
        }
        liveMgMountContextService.getClass();
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        if (context == null) {
            C268930AZc.LIZIZ("LiveMgMountContextService", "openLynxDetailDialog failed, context is null", null);
            return;
        }
        String strLIZIZ = C1467430oBG.LIZ.getValue().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fmicro_game%2Fdetail%2Fwebcast%2Fmicro_game_detail_webcast%2Fpages%2Fdetail%2Ftemplate.js&use_xbridge3=1&use_bullet_container=1&disable_swipe=0&enable_prefetch=1&width_percent=100&height_percent=100&gravity=bottom&containerKey=annie_x_live&engine_type=new&mix_container_type=annie&type=popup&pad_adapter=width_percent&rate_height=100&pad_use_phone_size=1";
        }
        C07Y1 c07y1 = new C07Y1(strLIZIZ);
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                c07y1.LIZIZ(next, jSONObject.optString(next));
            }
        }
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), gameInfo);
        if (json == null) {
            json = "";
        }
        c07y1.LIZIZ("micro_game_info", json);
        String strLIZ = C1467610oBY.LIZ(gameInfo.LJIILL);
        if (liveMgMountContextService.c) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c07y1.LIZIZ("is_game_mounting", str);
        if (liveDialog != null) {
            strLIZ = "star_task_detail";
        }
        c07y1.LIZIZ("source", strLIZ);
        liveMgMountContextService.g = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialogWithListener(context, c07y1.LIZJ(), new CommonLifecycle() { // from class: com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService$openLynxDetailDialog$3
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                super.onLoadStart(view, z);
                LiveDialog liveDialog2 = liveDialog;
                if (liveDialog2 != null) {
                    liveDialog2.dismiss();
                }
                LiveMgMountContextService liveMgMountContextService2 = liveMgMountContextService;
                if (liveMgMountContextService2.e) {
                    return;
                }
                liveMgMountContextService2.autoDispose(MiniGameLiveJsBridgeUtils.LIZ("live_launch_mg", new ALambdaS503S0200000_30(liveMgMountContextService2, context, 112)));
                liveMgMountContextService.e = true;
            }
        }, new DialogInterface.OnDismissListener() { // from class: X.0oBv
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
            }
        });
    }
}
