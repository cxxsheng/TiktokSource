package Y;

import X.C07E8;
import X.C07E9;
import X.C07RS;
import X.C07RT;
import X.C1420660mxp;
import X.C1423700n2j;
import X.C1435620nLx;
import X.C1441520nVT;
import X.C1448100ng5;
import X.C1448580ngr;
import X.C1448770nhA;
import X.C1450730nkK;
import X.C1461520o1j;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1162304Zu;
import X.InterfaceC1417500msj;
import X.InterfaceC1423710n2k;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastStartLiveMonitor;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.setting.PreviewAudienceSeeOthersProfileSetting;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.bytedance.android.live.broadcastgame.xplay.XplayMoreDialog;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.setting.SyncCommerceExplainingToProductDetailPage;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.BroadcastKtvEffectMusicWidget;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACListenerS257S0200000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS257S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS257S0200000_30(X.C07E8 r2, com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 6: goto Le;
                case 7: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS257S0200000_30.<init>(X.07E8, com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, int):void");
    }

    public static final void onClick$1(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS257S0200000_30.l0;
        HashMap<String, String> map = (HashMap) aCListenerS257S0200000_30.l1;
        int i2 = C1450730nkK.x1;
        c1450730nkK.pp(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        ((OPPluginMoreDialog) aCListenerS257S0200000_30.l0).pluginContext.getRuntime().LIZIZ("user exit");
        dialogInterface.dismiss();
        ((OPPluginMoreDialog) aCListenerS257S0200000_30.l1).dismiss();
    }

    public static final void onClick$12(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        ((XplayMoreDialog) aCListenerS257S0200000_30.l0).traceQuit();
        ((XplayMoreDialog) aCListenerS257S0200000_30.l0).getQuit().invoke();
        dialogInterface.dismiss();
        ((CommonStandardBottomDialog) aCListenerS257S0200000_30.l1).dismiss();
    }

    public static final void onClick$13(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        String str = ((LiveBeautyTemplateDetailFragment) aCListenerS257S0200000_30.l0).h;
        C1435620nLx c1435620nLx = (C1435620nLx) aCListenerS257S0200000_30.l1;
        LiveBeautyLogger.LIZ(str, c1435620nLx.LIZIZ, c1435620nLx.LIZLLL, "cancel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$14(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        ((ExplainCardSettingDialog) aCListenerS257S0200000_30.l0).Z3();
        LiveDialog liveDialog = (LiveDialog) ((Ref.ObjectRef) aCListenerS257S0200000_30.l1).element;
        if (liveDialog != null) {
            liveDialog.dismiss();
        }
    }

    public static final void onClick$2(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS257S0200000_30.l0;
        HashMap<String, String> map = (HashMap) aCListenerS257S0200000_30.l1;
        int i2 = C1450730nkK.x1;
        c1450730nkK.pp(map);
        C1441520nVT.LJIIJ("cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$20(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((SyncCommerceExplainingToProductDetailPage) aCListenerS257S0200000_30.l0).LJIIIIZZ(false);
        C07RS.LIZ((SyncCommerceExplainingToProductDetailPage) aCListenerS257S0200000_30.l0, (C07RT) aCListenerS257S0200000_30.l1, false);
        dialog.dismiss();
    }

    public static final void onClick$21(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        Activity activity = (Activity) aCListenerS257S0200000_30.l0;
        InterfaceC1417500msj interfaceC1417500msj = (InterfaceC1417500msj) aCListenerS257S0200000_30.l1;
        MobLogger.with(activity).send("real_name_authentication_popup", "cancel");
        dialogInterface.dismiss();
        if (interfaceC1417500msj != null) {
            interfaceC1417500msj.onCancel();
        }
    }

    public static final void onClick$23(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        C1420660mxp c1420660mxp = (C1420660mxp) aCListenerS257S0200000_30.l0;
        InterfaceC1417500msj interfaceC1417500msj = (InterfaceC1417500msj) aCListenerS257S0200000_30.l1;
        c1420660mxp.getClass();
        dialogInterface.dismiss();
        C1420660mxp.LIZJ("click", "cancel");
        if (interfaceC1417500msj != null) {
            interfaceC1417500msj.onCancel();
        }
    }

    public static final void onClick$3(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveSwitchButton) aCListenerS257S0200000_30.l0).setChecked(false);
        ((PreviewAudienceSeeOthersProfileSetting) aCListenerS257S0200000_30.l1).LJIIIIZZ(false);
    }

    public static final void onClick$8(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        StartLiveWidgetBase.ti((C07E8) aCListenerS257S0200000_30.l1, "livesdk_anchor_gift_block_popup_click", "live_security_center");
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS257S0200000_30.l0;
        C07E8 c07e8 = (C07E8) aCListenerS257S0200000_30.l1;
        startLiveWidgetBase.getClass();
        StartLiveWidgetBase.Yh(c07e8, "live_security_center");
    }

    public static final void onClick$10(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        String strValueOf;
        dialogInterface.dismiss();
        if (i != 0) {
            if (i != 3) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "confirm";
            }
        } else {
            strValueOf = "cancel";
        }
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS257S0200000_30.l0;
        C07E8 c07e8 = (C07E8) aCListenerS257S0200000_30.l1;
        startLiveWidgetBase.getClass();
        StartLiveWidgetBase.Yh(c07e8, strValueOf);
    }

    public static final void onClick$15(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        String str;
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivity) aCListenerS257S0200000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivity) aCListenerS257S0200000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "direct_close", "exit");
        }
        ((Function0) aCListenerS257S0200000_30.l1).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$16(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        if (((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS257S0200000_30.l0, R.id.o4a)).isChecked()) {
            ((PreviewShelfManagementActivity) aCListenerS257S0200000_30.l1).Y3().getClass();
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_CHECK_DEFAULT_TITLE;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        ((PreviewShelfManagementActivity) aCListenerS257S0200000_30.l1).Y3().hl1((PreviewShelfManagementActivity) aCListenerS257S0200000_30.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$17(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        if (((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS257S0200000_30.l0, R.id.o4a)).isChecked()) {
            ((PreviewShelfManagementActivityV2) aCListenerS257S0200000_30.l1).Y3().getClass();
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_CHECK_DEFAULT_TITLE;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        ((PreviewShelfManagementActivityV2) aCListenerS257S0200000_30.l1).Y3().jl1((PreviewShelfManagementActivityV2) aCListenerS257S0200000_30.l1);
        dialogInterface.dismiss();
    }

    public static final void onClick$18(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS257S0200000_30.l0).invoke();
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext = (OpenPlatformContext) aCListenerS257S0200000_30.l1;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "exit");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_click", map);
        }
    }

    public static final void onClick$22(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        InterfaceC1423710n2k interfaceC1423710n2k = (InterfaceC1423710n2k) ((BroadcastKtvEffectMusicWidget) aCListenerS257S0200000_30.l0).dataCenter.get("anchor_interact_effect_music_error_observer", (String) null);
        if (interfaceC1423710n2k != null) {
            interfaceC1423710n2k.onFailed(((C1423700n2j) aCListenerS257S0200000_30.l1).LIZ);
        }
        ((BroadcastKtvEffectMusicWidget) aCListenerS257S0200000_30.l0).dataCenter.lambda$put$1("anchor_interact_effect_music_error_observer", null);
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        StartLiveWidget startLiveWidget = (StartLiveWidget) aCListenerS257S0200000_30.l0;
        Map map = (Map) ((Ref.ObjectRef) aCListenerS257S0200000_30.l1).element;
        startLiveWidget.getClass();
        StartLiveWidget.Gi("restart_live_alert_cancel_click", map);
        ((StartLiveWidget) aCListenerS257S0200000_30.l0).Oh().el1().setValue("cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        String strValueOf;
        dialogInterface.dismiss();
        if (i != 0) {
            if (i != 3) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "confirm";
            }
        } else {
            strValueOf = "cancel";
        }
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS257S0200000_30.l0;
        C07E8 c07e8 = (C07E8) aCListenerS257S0200000_30.l1;
        startLiveWidgetBase.getClass();
        StartLiveWidgetBase.Yh(c07e8, strValueOf);
    }

    public static final void onClick$0(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        Activity activity;
        OpenPlatformContext openPlatformContextLIZ = ((C1461520o1j) aCListenerS257S0200000_30.l0).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String str = ((C1461520o1j) aCListenerS257S0200000_30.l0).b;
            if (str == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "settings", "exit");
        }
        OpenPlatformContext openPlatformContextLIZ2 = ((C1461520o1j) aCListenerS257S0200000_30.l0).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ2 != null) {
            AnchorShelfContextService.offShelf$default((AnchorShelfContextService) openPlatformContextLIZ2.LIZIZ(AnchorShelfContextService.class), "settings", null, 2, null);
        }
        dialogInterface.dismiss();
        Context context = (Context) aCListenerS257S0200000_30.l1;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.finish();
        }
    }

    public static final void onClick$19(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialog, int i) {
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (((ReplayDetailSettingDialog) aCListenerS257S0200000_30.l0).getPlayToggleAction() == null) {
            C1448100ng5 replaySwitchItem = ((ReplayDetailSettingDialog) aCListenerS257S0200000_30.l0).getReplaySwitchItem();
            if (replaySwitchItem != null && (liveSwitchButton2 = replaySwitchItem.LIZIZ) != null) {
                liveSwitchButton2.toggle();
            }
        } else {
            Function2<LiveSwitchButton, Context, Unit> playToggleAction = ((ReplayDetailSettingDialog) aCListenerS257S0200000_30.l0).getPlayToggleAction();
            if (playToggleAction != null) {
                C1448100ng5 replaySwitchItem2 = ((ReplayDetailSettingDialog) aCListenerS257S0200000_30.l0).getReplaySwitchItem();
                if (replaySwitchItem2 != null && (liveSwitchButton = replaySwitchItem2.LIZIZ) != null) {
                    playToggleAction.invoke(liveSwitchButton, (Context) aCListenerS257S0200000_30.l1);
                } else {
                    return;
                }
            }
        }
        dialog.dismiss();
    }

    public static final void onClick$5(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) throws Throwable {
        boolean z;
        LiveBroadcastBaseMonitor.LIZIZ(((StartLiveWidget) aCListenerS257S0200000_30.l0).Jg().gl1().getValue(), "continue_button_click", false);
        LiveBroadcastStartLiveMonitor.LIZJ("MEDIA");
        C1448770nhA.LIZLLL((Room) aCListenerS257S0200000_30.l1);
        C1448580ngr.LIZJ((Room) aCListenerS257S0200000_30.l1);
        dialogInterface.dismiss();
        StartLiveWidget startLiveWidget = (StartLiveWidget) aCListenerS257S0200000_30.l0;
        HashMap map = new HashMap();
        map.put("live_type", "media");
        startLiveWidget.getClass();
        StartLiveWidget.Gi("livesdk_anchor_liverejoin_click", map);
        StartLiveWidget startLiveWidget2 = (StartLiveWidget) aCListenerS257S0200000_30.l0;
        EffectLivePreviewActivityProxy effectLivePreviewActivityProxy = startLiveWidget2.q;
        if (effectLivePreviewActivityProxy != null) {
            if (startLiveWidget2.Jg().gl1().getValue() == LiveMode.VIDEO) {
                z = true;
            } else {
                z = false;
            }
            effectLivePreviewActivityProxy.LIZJ(z);
        }
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        broadcastFullLink.biz(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("business_api_name", "click_resume_live")), Integer.MIN_VALUE));
        ((ILiveUxTracer) ServiceManager.LJIIJ(ILiveUxTracer.class)).recordTimeStamp("start_live", "start");
        StartLiveWidget startLiveWidget3 = (StartLiveWidget) aCListenerS257S0200000_30.l0;
        Room room = (Room) aCListenerS257S0200000_30.l1;
        Intrinsics.checkNotNull(room);
        startLiveWidget3.Xh(room, true);
    }

    public static final void onClick$6(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        String str;
        String str2;
        C07E9 c07e9;
        dialogInterface.dismiss();
        if (((C07E8) aCListenerS257S0200000_30.l0).LJFF() == 3) {
            if (((C07E8) aCListenerS257S0200000_30.l0).LIZJ() != null && (!r0.isEmpty())) {
                Pair[] pairArr = new Pair[3];
                Map<String, String> mapLIZ = ((C07E8) aCListenerS257S0200000_30.l0).LIZ();
                String strLIZ = null;
                if (mapLIZ != null) {
                    str = mapLIZ.get("secure_level");
                } else {
                    str = null;
                }
                pairArr[0] = TuplesKt.to("secure_level", String.valueOf(str));
                Map<String, String> mapLIZ2 = ((C07E8) aCListenerS257S0200000_30.l0).LIZ();
                if (mapLIZ2 != null) {
                    str2 = mapLIZ2.get("secure_score");
                } else {
                    str2 = null;
                }
                pairArr[1] = TuplesKt.to("secure_score", String.valueOf(str2));
                pairArr[2] = TuplesKt.to("click_position", "learn");
                Map<String, String> logMap = MapsKt__MapsKt.mutableMapOf(pairArr);
                Intrinsics.checkNotNullParameter(logMap, "logMap");
                C2359291HGy.LIZLLL().sendLog("livesdk_health_points_live_edu_pop_click", logMap, new Object[0]);
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    Context context = ((StartLiveWidgetBase) aCListenerS257S0200000_30.l1).context;
                    List<C07E9> listLIZJ = ((C07E8) aCListenerS257S0200000_30.l0).LIZJ();
                    if (listLIZJ != null && (c07e9 = listLIZJ.get(0)) != null) {
                        strLIZ = c07e9.LIZ();
                    }
                    iBaseLiveActionHandler.handle(context, strLIZ);
                    return;
                }
                return;
            }
            return;
        }
        StartLiveViewModel startLiveViewModelOh = ((StartLiveWidgetBase) aCListenerS257S0200000_30.l1).Oh();
        ((InterfaceC1162304Zu) startLiveViewModelOh.s4.LIZ(startLiveViewModelOh, StartLiveViewModel.B4[92])).setValue(Boolean.FALSE);
        ((StartLiveWidgetBase) aCListenerS257S0200000_30.l1).zh("live_take_page");
        StartLiveWidgetBase.ti((C07E8) aCListenerS257S0200000_30.l0, "livesdk_anchor_gift_block_popup_click", "continue");
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS257S0200000_30.l1;
        C07E8 c07e8 = (C07E8) aCListenerS257S0200000_30.l0;
        startLiveWidgetBase.getClass();
        StartLiveWidgetBase.Yh(c07e8, "continue");
    }

    public static final void onClick$7(ACListenerS257S0200000_30 aCListenerS257S0200000_30, DialogInterface dialogInterface, int i) {
        String str;
        dialogInterface.dismiss();
        if (((C07E8) aCListenerS257S0200000_30.l0).LJFF() == 3) {
            Pair[] pairArr = new Pair[3];
            Map<String, String> mapLIZ = ((C07E8) aCListenerS257S0200000_30.l0).LIZ();
            String str2 = null;
            if (mapLIZ != null) {
                str = mapLIZ.get("secure_level");
            } else {
                str = null;
            }
            pairArr[0] = TuplesKt.to("secure_level", String.valueOf(str));
            Map<String, String> mapLIZ2 = ((C07E8) aCListenerS257S0200000_30.l0).LIZ();
            if (mapLIZ2 != null) {
                str2 = mapLIZ2.get("secure_score");
            }
            pairArr[1] = TuplesKt.to("secure_score", String.valueOf(str2));
            pairArr[2] = TuplesKt.to("click_position", "cancel");
            Map<String, String> logMap = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            C2359291HGy.LIZLLL().sendLog("livesdk_health_points_live_edu_pop_click", logMap, new Object[0]);
            return;
        }
        StartLiveWidgetBase.ti((C07E8) aCListenerS257S0200000_30.l0, "livesdk_anchor_gift_block_popup_click", "close");
        StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS257S0200000_30.l1;
        C07E8 c07e8 = (C07E8) aCListenerS257S0200000_30.l0;
        startLiveWidgetBase.getClass();
        StartLiveWidgetBase.Yh(c07e8, "close");
    }
}
