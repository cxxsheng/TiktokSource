package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C06SV;
import X.C1254790ieI;
import X.C1408480meB;
import X.C1428370nAG;
import X.C1459330nyC;
import X.C1460720o0R;
import X.C1461820o2D;
import X.C1462070o2c;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1464470o6U;
import X.C1464500o6X;
import X.C1464530o6a;
import X.C1464540o6b;
import X.C1465560o8F;
import X.C1465640o8N;
import X.C1466600o9v;
import X.C1467060oAf;
import X.C1474860oNF;
import X.C1865307Ce;
import X.C1929407aL;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C297850BfA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1358005Db;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService;
import com.bytedance.android.live.broadcastgame.opengame.network.MiniGameIntroCardApi;
import com.bytedance.android.live.broadcastgame.opengame.network.outer.GamePlayApi;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.CommercialService;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.service.ReportService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.GameCastStrategy;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.broadcastgame.view.InteractGameFeedbackDialog;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.lynx.tasm.navigator.LynxNavigator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class OPPluginMoreDialog extends CommonStandardBottomDialog {
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public boolean introCardEnable;
    public final boolean isAnchor;
    public final InterfaceC1358005Db itemClickListener;
    public C1464470o6U mAdapter;
    public final PluginContext pluginContext;
    public boolean recordShowIntroCard;

    private final int getFavorItemDrawableId(boolean z) {
        return z ? R.drawable.__res_0x7f086ae8 : R.drawable.__res_0x7f086ae7;
    }

    private final int getVideoSingleGameCastItemDrawableId(boolean z) {
        return z ? R.drawable.__res_0x7f086c0a : R.drawable.__res_0x7f086c0b;
    }

    private final boolean needShowSingleCastIcon() {
        return false;
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ffd;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final C1464470o6U getMAdapter() {
        return this.mAdapter;
    }

    private final InterfaceC1358005Db getItemClickListener() {
        return new InterfaceC1358005Db() { // from class: com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog.getItemClickListener.1
            @Override // X.InterfaceC1358005Db
            public final void LIZ(OPPluginMoreDialog pluginMoreDialog, View view) {
                Intrinsics.checkNotNullParameter(pluginMoreDialog, "pluginMoreDialog");
                Intrinsics.checkNotNullParameter(view, "view");
                LiveDialog.Builder builder = new LiveDialog.Builder(OPPluginMoreDialog.this.pluginContext.getPanelContext(), 4);
                builder.LJFF(R.string.__res_0x7f11a85b);
                builder.LIZIZ(1, R.string.__res_0x7f11a859, new DialogInterface.OnClickListener() { // from class: X.0o6c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZIZ(0, R.string.__res_0x7f11a85a, new ACListenerS257S0200000_30(OPPluginMoreDialog.this, pluginMoreDialog, 11));
                builder.LIZLLL(0, true);
                builder.LJII();
                C1460720o0R.LJFF(Long.valueOf(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor()), "退出功能", ((BootInfoService) OPPluginMoreDialog.this.pluginContext.getService(BootInfoService.class)).LJ(), Boolean.valueOf(OPPluginMoreDialog.this.isAnchor), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ);
                C1462070o2c.LIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(true), "退出功能");
            }

            @Override // X.InterfaceC1358005Db
            public final void LIZIZ(OPPluginMoreDialog pluginMoreDialog, View view, C1464500o6X item) {
                boolean z;
                InterfaceC1616790s4A interfaceC1616790s4A;
                String str;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl12;
                boolean z2;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl13;
                String currentUserIdStr;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                String str2;
                boolean z3;
                String str3;
                Intrinsics.checkNotNullParameter(pluginMoreDialog, "pluginMoreDialog");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                if (OPPluginMoreDialog.this.pluginContext.getPanelType() == PanelType.PANEL_TYPE_LANDSCAPE) {
                    z = true;
                } else {
                    z = false;
                }
                C1474860oNF c1474860oNF = PanelType.Companion;
                PanelType panelType = OPPluginMoreDialog.this.pluginContext.getPanelType();
                c1474860oNF.getClass();
                boolean z4 = !C1474860oNF.LIZ(panelType);
                C1460720o0R c1460720o0R = C1460720o0R.LIZ;
                C1460720o0R.LJFF(Long.valueOf(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor()), item.LIZIZ, ((BootInfoService) OPPluginMoreDialog.this.pluginContext.getService(BootInfoService.class)).LJ(), Boolean.valueOf(OPPluginMoreDialog.this.isAnchor), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ);
                String str4 = "";
                switch (item.LIZ) {
                    case 1:
                        if (z4 && !OPPluginMoreDialog.this.pluginContext.getPluginInfo().LJIILLIIL) {
                            OPPluginMoreDialog.this.pluginContext.getRuntime().LIZ();
                        }
                        ((ReportService) OPPluginMoreDialog.this.pluginContext.getService(ReportService.class)).LIZ(z);
                        C1462070o2c.LIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor()), "举报投诉");
                        pluginMoreDialog.dismiss();
                        break;
                    case 2:
                        boolean z5 = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LJIIJJI;
                        long j = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ;
                        String str5 = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ;
                        if (z5) {
                            RxUtilKt.LJ(((GamePlayApi) LiveClient.get().getService(GamePlayApi.class)).cancelCollectGame(str5, Long.valueOf(j))).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(OPPluginMoreDialog.this, 662), 300), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(135), 300));
                        } else {
                            RxUtilKt.LJ(((GamePlayApi) LiveClient.get().getService(GamePlayApi.class)).collectGame(str5, Long.valueOf(j))).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS54S0210000_30(OPPluginMoreDialog.this, pluginMoreDialog, z, 6), 300), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(OPPluginMoreDialog.this, 663), 300));
                        }
                        boolean z6 = !z5;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("botton_click", "收藏");
                        if (z6) {
                            str2 = "click";
                        } else {
                            str2 = "unclick";
                        }
                        linkedHashMap.put("add_favourite_click_type", str2);
                        linkedHashMap.put("popup_reason", "default");
                        c1460720o0R.getClass();
                        C1460720o0R.LIZ(linkedHashMap, null, null, null);
                        C2359291HGy.LIZLLL().sendLog("livesdk_game_more_panel_item_click", linkedHashMap, Room.class, C1465640o8N.class);
                        break;
                    case 3:
                        pluginMoreDialog.dismiss();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DiamondRankDialog(OPPluginMoreDialog.this.pluginContext.getPanelContext(), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getRoomId(), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LJ(), ((CommercialService) OPPluginMoreDialog.this.pluginContext.getService(CommercialService.class)).b, z));
                        break;
                    case 4:
                        Context panelContext = OPPluginMoreDialog.this.pluginContext.getPanelContext();
                        if (z4) {
                            OPPluginMoreDialog.this.pluginContext.getRuntime().LIZ();
                            panelContext = OPPluginMoreDialog.this.pluginContext.getContext();
                        }
                        RewardMsgCenterDialog rewardMsgCenterDialog = new RewardMsgCenterDialog(panelContext, ((CommercialService) OPPluginMoreDialog.this.pluginContext.getService(CommercialService.class)).h, ((CommercialService) OPPluginMoreDialog.this.pluginContext.getService(CommercialService.class)).b, z);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(rewardMsgCenterDialog);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(rewardMsgCenterDialog, new ADListenerS714S0100000_30(OPPluginMoreDialog.this, 13));
                        pluginMoreDialog.dismiss();
                        break;
                    case 5:
                        Context panelContext2 = OPPluginMoreDialog.this.pluginContext.getPanelContext();
                        if (z4 && !OPPluginMoreDialog.this.pluginContext.getPluginInfo().LJIILLIIL) {
                            OPPluginMoreDialog.this.pluginContext.getRuntime().LIZ();
                            panelContext2 = OPPluginMoreDialog.this.pluginContext.getContext();
                        }
                        InteractGameFeedbackDialog interactGameFeedbackDialog = new InteractGameFeedbackDialog(panelContext2, OPPluginMoreDialog.this.pluginContext.getRoomId(), OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ, 3, z);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(interactGameFeedbackDialog, new ADListenerS714S0100000_30(OPPluginMoreDialog.this, 12));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(interactGameFeedbackDialog);
                        pluginMoreDialog.dismiss();
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_name", OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor())), TuplesKt.to("game_id", OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ), TuplesKt.to("game_type", OPPluginMoreDialog.this.pluginContext.getPluginInfo().LJII.name()));
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                        } else {
                            currentUserIdStr = null;
                        }
                        mapMutableMapOf.put("user_id", currentUserIdStr);
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_feedback", mapMutableMapOf, Room.class, C274780Aj3.class);
                        C1462070o2c.LIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor()), "意见反馈");
                        break;
                    case 6:
                        LynxNavigator.inst().navigate("introduce", MapsKt__MapsKt.emptyMap());
                        pluginMoreDialog.dismiss();
                        break;
                    case 7:
                        LiveDialog.Builder builder = new LiveDialog.Builder(OPPluginMoreDialog.this.pluginContext.getPanelContext(), 4);
                        C297850BfA c297850BfA = builder.LIZ;
                        c297850BfA.LIZJ = "推送讲解";
                        c297850BfA.LIZLLL = "是否向用户推送讲解卡";
                        builder.LIZJ(1, "取消", new ACListenerS554S0100000_30(OPPluginMoreDialog.this, 32));
                        final OPPluginMoreDialog oPPluginMoreDialog = OPPluginMoreDialog.this;
                        builder.LIZJ(0, "确认", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog$getItemClickListener$1$onItemClick$5
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                ((TrackMiniGameCardService) oPPluginMoreDialog.pluginContext.getService(TrackMiniGameCardService.class)).LIZLLL(false);
                                OPPluginMoreDialog oPPluginMoreDialog2 = oPPluginMoreDialog;
                                Disposable disposableSubscribe = ((MiniGameIntroCardApi) LiveClient.get().getService(MiniGameIntroCardApi.class)).updateGameCardStatus(oPPluginMoreDialog.pluginContext.getPluginInfo().LIZIZ, oPPluginMoreDialog.pluginContext.getRoomId(), 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(oPPluginMoreDialog, 664), 300), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(70), 300));
                                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                oPPluginMoreDialog2.autoDispose(disposableSubscribe);
                                dialogInterface.dismiss();
                            }
                        });
                        builder.LIZ.LJIIIIZZ = new DialogInterface.OnDismissListener() { // from class: X.0o6Y
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                C1774606qT.LIZIZ().LIZLLL();
                            }
                        };
                        builder.LJII();
                        break;
                    case 8:
                        LiveDialog.Builder builder2 = new LiveDialog.Builder(OPPluginMoreDialog.this.pluginContext.getPanelContext(), 4);
                        C297850BfA c297850BfA2 = builder2.LIZ;
                        c297850BfA2.LIZJ = "关闭讲解";
                        c297850BfA2.LIZLLL = "是否结束向用户推送讲解卡";
                        builder2.LIZJ(1, "取消", new ACListenerS554S0100000_30(OPPluginMoreDialog.this, 33));
                        final OPPluginMoreDialog oPPluginMoreDialog2 = OPPluginMoreDialog.this;
                        builder2.LIZJ(0, "确认", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog$getItemClickListener$1$onItemClick$8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                OPPluginMoreDialog oPPluginMoreDialog3 = oPPluginMoreDialog2;
                                Disposable disposableSubscribe = ((MiniGameIntroCardApi) LiveClient.get().getService(MiniGameIntroCardApi.class)).updateGameCardStatus(oPPluginMoreDialog2.pluginContext.getPluginInfo().LIZIZ, oPPluginMoreDialog2.pluginContext.getRoomId(), 2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(oPPluginMoreDialog2, 665), 300), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(71), 300));
                                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                oPPluginMoreDialog3.autoDispose(disposableSubscribe);
                                ((TrackMiniGameCardService) oPPluginMoreDialog2.pluginContext.getService(TrackMiniGameCardService.class)).LIZJ(false);
                                dialogInterface.dismiss();
                            }
                        });
                        builder2.LIZ.LJIIIIZZ = new DialogInterface.OnDismissListener() { // from class: X.0o6Z
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                C1774606qT.LIZIZ().LIZLLL();
                            }
                        };
                        builder2.LJII();
                        break;
                    case 10:
                        Long lValueOf = Long.valueOf(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ);
                        String strLIZIZ = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(OPPluginMoreDialog.this.pluginContext.isAnchor());
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("botton_click", "authorization");
                        c1460720o0R.getClass();
                        C1460720o0R.LIZ(linkedHashMap2, lValueOf, strLIZIZ, null);
                        C2359291HGy.LIZLLL().sendLog("livesdk_game_more_panel_item_click", linkedHashMap2, Room.class);
                        ((OpenBaseAuthService) OPPluginMoreDialog.this.pluginContext.getService(OpenBaseAuthService.class)).LIZIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, new SettingCallback() { // from class: X.0o6W
                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onStatus(String status, JSONObject data) {
                                Intrinsics.checkNotNullParameter(status, "status");
                                Intrinsics.checkNotNullParameter(data, "data");
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onSuccess(JSONObject result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onFail(String errMsg) {
                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                ToastUtil.centerToast("打开失败");
                            }
                        });
                        break;
                    case 11:
                        pluginMoreDialog.dismiss();
                        GameCastStrategy currentGameCastStrategy = OPPluginMoreDialog.this.pluginContext.getCurrentGameCastStrategy(true);
                        if (currentGameCastStrategy == GameCastStrategy.VIDEO_CHATROOM) {
                            OPPluginMoreDialog.this.pluginContext.startLinkCastGame();
                            if (!SPHelper.getSp().getBoolean("ttlive_chatroom_game_cast_intro_has_show", false)) {
                                SPHelper.getSp().edit().putBoolean("ttlive_chatroom_game_cast_intro_has_show", true).apply();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoChatroomCastIntroDialog(OPPluginMoreDialog.this.pluginContext.getPanelContext()));
                            }
                            long j2 = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ;
                            String strLIZ = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ();
                            if (strLIZ != null) {
                                str4 = strLIZ;
                            }
                            C1462070o2c.LJ(j2, str4, false);
                            break;
                        } else if (currentGameCastStrategy == GameCastStrategy.VIDEO_SINGLE) {
                            if (!SPHelper.getSp().getBoolean("ttlive_open_game_single_cast_intro_has_shown", false)) {
                                SPHelper.getSp().edit().putBoolean("ttlive_open_game_single_cast_intro_has_shown", true).apply();
                                String string = OPPluginMoreDialog.this.getContext().getString(R.string.__res_0x7f11a92f);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                Context context = OPPluginMoreDialog.this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SingleCastIntroDialog(context, string, new ALambdaS861S0100000_30(OPPluginMoreDialog.this, 411)));
                            } else {
                                OPPluginMoreDialog.this.pluginContext.startSingleGameCast(false);
                            }
                            String appId = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ;
                            String appName = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(true);
                            Intrinsics.checkNotNullParameter(appId, "appId");
                            Intrinsics.checkNotNullParameter(appName, "appName");
                            PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_SINGLE_CAST_HAS_OPENED;
                            Map<String, Boolean> mapLIZ = pluginProperty.LIZ();
                            if (mapLIZ.get(appId) == null) {
                                mapLIZ.put(appId, Boolean.TRUE);
                                C289910BHu.LJ(pluginProperty, mapLIZ);
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("open_from", "more_panel");
                            linkedHashMap3.put("game_name", appName);
                            if (z3) {
                                str3 = ProfileManager.VERSION;
                            } else {
                                str3 = "0";
                            }
                            linkedHashMap3.put("is_first_open", str3);
                            linkedHashMap3.put("cast_scene", "single");
                            linkedHashMap3.put("cast_biz_value", "mini_game");
                            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenprojection_game_click", linkedHashMap3, Room.class);
                            break;
                        }
                        break;
                    case 12:
                        pluginMoreDialog.dismiss();
                        GameCastStrategy currentGameCastStrategy2 = OPPluginMoreDialog.this.pluginContext.getCurrentGameCastStrategy(true);
                        if (currentGameCastStrategy2 == GameCastStrategy.VIDEO_CHATROOM) {
                            OPPluginMoreDialog.this.pluginContext.stopLinkCastGame();
                            long j3 = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ;
                            String strLIZ2 = OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZ();
                            if (strLIZ2 != null) {
                                str4 = strLIZ2;
                            }
                            C1462070o2c.LJ(j3, str4, true);
                            break;
                        } else if (currentGameCastStrategy2 == GameCastStrategy.VIDEO_SINGLE) {
                            OPPluginMoreDialog.this.pluginContext.stopSingleGameCast(true);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("cast_scene", "single");
                            linkedHashMap4.put("cast_biz_value", "mini_game");
                            linkedHashMap4.put("close_from", "more_panel");
                            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenprojection_screenpack_end_button_click", linkedHashMap4, Room.class);
                            break;
                        }
                        break;
                    case 13:
                    case 14:
                        C1462970o44.P.getClass();
                        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                        if (c1462970o44LIZ != null && (interfaceC1162204ZtLl12 = c1462970o44LIZ.ll1()) != null) {
                            C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
                            if (c1462970o44LIZ2 != null && (interfaceC1162204ZtLl13 = c1462970o44LIZ2.ll1()) != null && interfaceC1162204ZtLl13.getValue().booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            interfaceC1162204ZtLl12.setValue(Boolean.valueOf(!z2));
                        }
                        C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
                        if (c1462970o44LIZ3 != null && (interfaceC1162204ZtLl1 = c1462970o44LIZ3.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
                            str = "打开摄像头";
                        } else {
                            str = "关闭摄像头";
                        }
                        C1462070o2c.LIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(true), str);
                        pluginMoreDialog.dismiss();
                        break;
                    case 15:
                        C1462970o44.P.getClass();
                        C1462970o44 c1462970o44LIZ4 = C1929407aL.LIZ();
                        if (c1462970o44LIZ4 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1462970o44LIZ4.L.LIZ(c1462970o44LIZ4, C1462970o44.Q[23])) != null) {
                            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                        }
                        C1462070o2c.LIZ(OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ, OPPluginMoreDialog.this.pluginContext.getPluginInfo().LIZIZ(true), "玩法键盘");
                        pluginMoreDialog.dismiss();
                        break;
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        dispose();
    }

    public final void handleCancelCollectGame() {
        ToastUtil.centerToast("已取消常用玩法");
        updateUIAndSaveValue(false);
    }

    private final boolean needShowCaptureIcon() {
        if (this.isAnchor && C1461820o2D.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    private final boolean needShowKeyBoardIcon() {
        C1464280o6B c1464280o6BLIZ;
        if (this.isAnchor) {
            C1463530o4y c1463530o4yLJ = this.pluginContext.getPluginInfo().LJ();
            if (c1463530o4yLJ != null) {
                c1464280o6BLIZ = c1463530o4yLJ.LIZ();
            } else {
                c1464280o6BLIZ = null;
            }
            if (C1467060oAf.LJI(c1464280o6BLIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean scoreCounting() {
        if (this.pluginContext.getPluginInfo().LIZLLL(this.pluginContext.isAnchor()) == 5) {
            return true;
        }
        return false;
    }

    private final boolean needShowClearScreen() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactGameContextLIZJ.k.LIZ(interactGameContextLIZJ, InteractGameContext.p[7])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue() && this.isAnchor) {
            return true;
        }
        return false;
    }

    public void initRv() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cj2);
        if (recyclerView != null) {
            C1464470o6U dialogAdapter = getDialogAdapter(this, getItemList$default(this, false, false, 1, null));
            this.mAdapter = dialogAdapter;
            recyclerView.setAdapter(dialogAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            final int iLIZ = (int) C06SV.LIZ(recyclerView.getContext(), 26.0f);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.05UI
                public final int a;

                {
                    this.a = iLIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view) != 0) {
                        outRect.left = this.a;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        C1464470o6U c1464470o6U = this.mAdapter;
        if (c1464470o6U != null) {
            c1464470o6U.LLLLJI(getItemList(this.introCardEnable, this.recordShowIntroCard));
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1459330nyC.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 667)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        reportShowEvent();
    }

    private final boolean needShowChatroomCastIcon() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        PluginContext pluginContext = this.pluginContext;
        GameCastStrategy currentGameCastStrategy = pluginContext.getCurrentGameCastStrategy(pluginContext.isChatroomGameCastEnabled());
        if (LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isHuoshan && C1464540o6b.LIZ.getValue().LIZIZ() && currentGameCastStrategy == GameCastStrategy.VIDEO_CHATROOM) {
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) interactGameContextLIZJ.k.LIZ(interactGameContextLIZJ, InteractGameContext.p[7])) == null || !((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private final void reportShowEvent() {
        C1464470o6U c1464470o6U;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cj2);
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C1464470o6U) && (c1464470o6U = (C1464470o6U) adapter) != null) {
            int i = 0;
            for (Object obj : c1464470o6U.b) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i3 = ((C1464500o6X) obj).LIZ;
                String str = "";
                if (i3 == 11) {
                    long j = this.pluginContext.getPluginInfo().LIZ;
                    String strLIZ = this.pluginContext.getPluginInfo().LIZ();
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    C1462070o2c.LJFF(j, str, false);
                } else if (i3 == 12) {
                    long j2 = this.pluginContext.getPluginInfo().LIZ;
                    String strLIZ2 = this.pluginContext.getPluginInfo().LIZ();
                    if (strLIZ2 != null) {
                        str = strLIZ2;
                    }
                    C1462070o2c.LJFF(j2, str, true);
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateClearScreenState() {
        /*
            r4 = this;
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LIZJ()
            if (r0 == 0) goto L56
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L56
        L1e:
            r3 = 2131369258(0x7f0a1d2a, float:1.835849E38)
            r2 = 2131369259(0x7f0a1d2b, float:1.8358491E38)
            r0 = 2131369257(0x7f0a1d29, float:1.8358487E38)
            if (r1 == 0) goto L58
            android.view.View r1 = r4.findViewById(r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131257826(0x7f0869e2, float:1.8132478E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJJI(r1, r0)
            android.view.View r1 = r4.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131859040(0x7f119660, float:1.9351885E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            android.view.View r1 = r4.findViewById(r3)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131859042(0x7f119662, float:1.935189E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        L56:
            r1 = 0
            goto L1e
        L58:
            android.view.View r1 = r4.findViewById(r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131257824(0x7f0869e0, float:1.8132474E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJJI(r1, r0)
            android.view.View r1 = r4.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131858321(0x7f119391, float:1.9350427E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            android.view.View r1 = r4.findViewById(r3)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131858324(0x7f119394, float:1.9350433E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog.updateClearScreenState():void");
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        C1463530o4y c1463530o4yLJ;
        C1464280o6B c1464280o6BLIZ;
        String strLJIIL;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (this.isAnchor && (c1463530o4yLJ = this.pluginContext.getPluginInfo().LJ()) != null && (c1464280o6BLIZ = c1463530o4yLJ.LIZ()) != null && (strLJIIL = c1464280o6BLIZ.LJIIL()) != null) {
            try {
                int i = JSONObjectProtectorUtils.getInt(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(strLJIIL), "default_status");
                if (i == 1 || i == 2) {
                    Disposable disposableSubscribe = ((MiniGameIntroCardApi) LiveClient.get().getService(MiniGameIntroCardApi.class)).getMiniGameIntroCardStatus(this.pluginContext.getPluginInfo().LIZIZ, this.pluginContext.getRoomId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 666), 300), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(72), 300));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    autoDispose(disposableSubscribe);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int75", "supgacar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (needShowClearScreen()) {
            updateClearScreenState();
        }
    }

    public final void setMAdapter(C1464470o6U c1464470o6U) {
        this.mAdapter = c1464470o6U;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(commonStandardBottomDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    private final void updateUIAndSaveValue(boolean z) {
        this.pluginContext.getPluginInfo().LJIIJJI = z;
        if (isShowing()) {
            updateFavoriteStatus(z);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_OPPluginMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    private final void updateFavoriteStatus(boolean z) {
        C1464470o6U c1464470o6U;
        String str;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cj2);
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C1464470o6U) && (c1464470o6U = (C1464470o6U) adapter) != null) {
            int i = 0;
            for (Object obj : c1464470o6U.b) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1464500o6X c1464500o6X = (C1464500o6X) obj;
                if (c1464500o6X.LIZ == 2) {
                    if (z) {
                        str = "取消常用";
                    } else {
                        str = "设为常用";
                    }
                    c1464500o6X.LIZIZ = str;
                    c1464500o6X.LIZJ = getFavorItemDrawableId(z);
                    c1464470o6U.notifyItemChanged(i);
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        initRv();
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.h1k));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.h1k), new ACListenerS40S0100000_2(this, 284));
        ((TextView) findViewById(R.id.ob2)).setText(this.pluginContext.getPluginInfo().LIZIZ(this.isAnchor));
        Object obj = this.pluginContext.getPluginInfo().LIZLLL.get("OPEN_APP_ICON_URL");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) findViewById(R.id.icon)).getHierarchy();
        ((SimpleDraweeView) findViewById(R.id.icon)).setActualImageResource(R.color.__res_0x7f06214f);
        genericDraweeHierarchy.setPlaceholderImage(R.color.__res_0x7f06214f);
        genericDraweeHierarchy.setFailureImage(R.color.__res_0x7f06214f);
        ((DraweeView) findViewById(R.id.icon)).setHierarchy(genericDraweeHierarchy);
        if (str.length() > 0) {
            DraweeView draweeView = (DraweeView) findViewById(R.id.icon);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
            draweeView.setController(pipelineDraweeControllerBuilder.build());
        }
        if (needShowClearScreen()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.du9));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.du9), new ACListenerS67S0100000_30(this, 11));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.du9));
        }
    }

    public C1464470o6U getDialogAdapter(OPPluginMoreDialog dialog, List<C1464500o6X> items) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(items, "items");
        return new C1464470o6U(this, items);
    }

    public final void handleGameCollectSuccess(OPPluginMoreDialog oPPluginMoreDialog, boolean z) {
        Boolean value = C1408480meB.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean z2 = false;
        if (value.booleanValue() && this.pluginContext.getPluginInfo().LJIILIIL && !SPHelper.getSp().getBoolean("live.key.AUDIENCE_COLLECT_SELF_START_GAME", false)) {
            SPHelper.getSp().edit().putBoolean("live.key.AUDIENCE_COLLECT_SELF_START_GAME", true).apply();
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0nEY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DataCenter dataCenter = this.a.pluginContext.getDataCenter();
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("show_toolbar_red_dot_by_collect_game", this.a.pluginContext.getPluginInfo().LIZIZ);
                    }
                }
            }, 2000L);
            z2 = true;
        } else {
            ToastUtil.centerToast("设置成功，可在直播间底部\"…\"看到");
        }
        updateUIAndSaveValue(true);
        if (z2) {
            Context panelContext = this.pluginContext.getPanelContext();
            C1474860oNF c1474860oNF = PanelType.Companion;
            PanelType panelType = this.pluginContext.getPanelType();
            c1474860oNF.getClass();
            if (!C1474860oNF.LIZ(panelType) && !this.pluginContext.getPluginInfo().LJIILLIIL) {
                this.pluginContext.getRuntime().LIZ();
                panelContext = this.pluginContext.getContext();
            }
            CollectSuccessDialog collectSuccessDialog = new CollectSuccessDialog(panelContext, z);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(collectSuccessDialog, new ADListenerS714S0100000_30(this, 11));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(collectSuccessDialog);
            oPPluginMoreDialog.dismiss();
        }
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.pluginContext.getService(OpenPlatformMonitorService.class);
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LIZ("ttlive_open_platform_collect_game", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
    }

    public final List<C1464500o6X> getItemList(boolean z, boolean z2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        C1465560o8F c1465560o8FLIZJ;
        C1466600o9v c1466600o9v;
        String str;
        ArrayList arrayList = new ArrayList();
        if (!this.pluginContext.isAnchor()) {
            if (this.pluginContext.getPluginInfo().LJIIJJI) {
                str = "取消常用";
            } else {
                str = "设为常用";
            }
            arrayList.add(new C1464500o6X(2, str, getFavorItemDrawableId(this.pluginContext.getPluginInfo().LJIIJJI), this.itemClickListener));
        }
        if (this.pluginContext.getPluginType() == PluginType.LYNX) {
            String string = getContext().getString(R.string.__res_0x7f11a8db);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new C1464500o6X(6, string, R.drawable.__res_0x7f086fb5, this.itemClickListener));
        }
        arrayList.add(new C1464500o6X(5, "意见反馈", R.drawable.__res_0x7f086aad, this.itemClickListener));
        arrayList.add(new C1464500o6X(1, "举报投诉", R.drawable.__res_0x7f086aae, this.itemClickListener));
        CommercialService commercialService = (CommercialService) this.pluginContext.getService(CommercialService.class);
        if (commercialService.LIZ() && ((c1465560o8FLIZJ = ((BootInfoService) this.pluginContext.getService(BootInfoService.class)).LIZJ()) == null || (c1466600o9v = c1465560o8FLIZJ.LIZIZ) == null || !c1466600o9v.LIZLLL)) {
            arrayList.add(new C1464500o6X(3, "消费榜单", R.drawable.__res_0x7f086aab, this.itemClickListener));
        }
        if (commercialService.LIZIZ()) {
            arrayList.add(new C1464500o6X(4, "消息中心", R.drawable.__res_0x7f086aac, this.itemClickListener));
        }
        if (C1464530o6a.LIZ.getValue().LIZIZ() && z2 && this.pluginContext.isAnchor()) {
            if (z) {
                arrayList.add(new C1464500o6X(8, "取消讲解", R.drawable.__res_0x7f086aa9, this.itemClickListener));
            } else {
                arrayList.add(new C1464500o6X(7, "推送讲解", R.drawable.__res_0x7f086aaa, this.itemClickListener));
            }
        }
        this.recordShowIntroCard = z2;
        if (this.pluginContext.getPlugin() instanceof SonicGamePlugin) {
            arrayList.add(new C1464500o6X(10, "权限设置", R.drawable.__res_0x7f086aca, this.itemClickListener));
        }
        if (!scoreCounting() && !this.pluginContext.getPluginInfo().LJIIIIZZ && (needShowChatroomCastIcon() || needShowSingleCastIcon())) {
            boolean zIsLinkCasting = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting();
            boolean z3 = this.pluginContext.getPluginInfo().LJIILLIIL;
            if (!zIsLinkCasting && !z3) {
                arrayList.add(new C1464500o6X(11, "投屏至直播间", R.drawable.__res_0x7f0869ac, this.itemClickListener));
            } else {
                arrayList.add(new C1464500o6X(12, "取消投屏", R.drawable.__res_0x7f08698a, this.itemClickListener));
            }
        }
        if (needShowCaptureIcon()) {
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1162204ZtLl1 = c1462970o44LIZ.ll1()) != null && interfaceC1162204ZtLl1.getValue().booleanValue()) {
                arrayList.add(new C1464500o6X(14, "关闭摄像头", R.drawable.__res_0x7f0869e1, this.itemClickListener));
            } else {
                arrayList.add(new C1464500o6X(13, "打开摄像头", R.drawable.__res_0x7f0869e5, this.itemClickListener));
            }
        }
        if (needShowKeyBoardIcon()) {
            arrayList.add(new C1464500o6X(15, "玩法键盘", R.drawable.__res_0x7f0869e4, this.itemClickListener));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPPluginMoreDialog(Context context, PluginContext pluginContext, boolean z, boolean z2) {
        super(context, z2, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.$$delegate_0 = new C1428370nAG();
        this.pluginContext = pluginContext;
        this.isAnchor = z;
        this.itemClickListener = getItemClickListener();
    }

    public static /* synthetic */ List getItemList$default(OPPluginMoreDialog oPPluginMoreDialog, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return oPPluginMoreDialog.getItemList(z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItemList");
    }
}
