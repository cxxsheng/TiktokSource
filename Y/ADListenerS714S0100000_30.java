package Y;

import X.C1148870ftS;
import X.C1435400nLb;
import X.C1437940nPh;
import X.C1437970nPk;
import X.C1440230nTO;
import X.C1440240nTP;
import X.C1445180nbN;
import X.C1445280nbX;
import X.C1445710ncE;
import X.C1445720ncF;
import X.C1448530ngm;
import X.C1450730nkK;
import X.C1452010nmO;
import X.C1460190nza;
import X.C1460290nzk;
import X.C1470160oFf;
import X.C2352281Gvn;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433380nIL;
import X.InterfaceC1438010nPo;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445130nbI;
import X.InterfaceC1445230nbS;
import X.InterfaceC1447900nfl;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.toolbar.item.PreviewInteractGiftToolbarItem;
import com.bytedance.android.live.broadcast.widget.PreviewBeautyWidget;
import com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarTransformWidgetBehavior;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ADListenerS714S0100000_30 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
            case 18:
                onDismiss$18(this, dialogInterface);
                break;
            case 19:
                onDismiss$19(this, dialogInterface);
                break;
            case 20:
                onDismiss$20(this, dialogInterface);
                break;
            case 21:
                onDismiss$21(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onDismiss$22(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onDismiss$23(this, dialogInterface);
                break;
            case 24:
                onDismiss$24(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onDismiss$25(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$16(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((Function0) aDListenerS714S0100000_30.l0).invoke();
    }

    public static final void onDismiss$19(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((MiniGameCommonJsbContextService) aDListenerS714S0100000_30.l0).LJII();
    }

    public ADListenerS714S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((C1450730nkK) aDListenerS714S0100000_30.l0).Z.Zk1();
    }

    public static final void onDismiss$1(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((AccessibilityController) aDListenerS714S0100000_30.l0).LIZJ.Zk1();
    }

    public static final void onDismiss$11(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((OPPluginMoreDialog) aDListenerS714S0100000_30.l0).pluginContext.getRuntime().LJIIIZ(null);
    }

    public static final void onDismiss$12(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((OPPluginMoreDialog) aDListenerS714S0100000_30.l0).pluginContext.getRuntime().LJIIIZ(null);
    }

    public static final void onDismiss$13(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((OPPluginMoreDialog) aDListenerS714S0100000_30.l0).pluginContext.getRuntime().LJIIIZ(null);
    }

    public static final void onDismiss$14(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        Function0<Unit> function0 = ((EffectLiveBroadcastActivityProxy) aDListenerS714S0100000_30.l0).y;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$17(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = ((EffectLivePreviewActivityProxy) aDListenerS714S0100000_30.l0).f;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }

    public static final void onDismiss$2(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((C1452010nmO) aDListenerS714S0100000_30.l0).v.Zk1();
    }

    public static final void onDismiss$20(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        LiveMgMountContextService.LJIILLIIL((LiveMgMountContextService) aDListenerS714S0100000_30.l0, "close");
    }

    public static final void onDismiss$25(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((C1148870ftS) aDListenerS714S0100000_30.l0).LIZLLL.Zk1();
    }

    public static final void onDismiss$3(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        HeadsetController headsetController = (HeadsetController) aDListenerS714S0100000_30.l0;
        headsetController.LJI = false;
        headsetController.LIZJ.Zk1();
    }

    public static final void onDismiss$4(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        VolumeController volumeController = (VolumeController) aDListenerS714S0100000_30.l0;
        volumeController.LJFF = false;
        volumeController.LIZJ.Zk1();
    }

    public static final void onDismiss$10(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        OpenPanel openPanel = (OpenPanel) aDListenerS714S0100000_30.l0;
        openPanel.isDismissed = true;
        openPanel.internalDestroy();
        DialogInterface.OnDismissListener onDismissListener = ((OpenPanel) aDListenerS714S0100000_30.l0).dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        ((OpenPanel) aDListenerS714S0100000_30.l0).showTipsHelper.LIZ();
    }

    public static final void onDismiss$18(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        ((C1470160oFf) aDListenerS714S0100000_30.l0).LIZ.LIZIZ();
        ((C1470160oFf) aDListenerS714S0100000_30.l0).LIZJ = null;
    }

    public static final void onDismiss$24(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        if (!LiveCameraResManager.INST.isLoadedRes()) {
            C1445280nbX.LIZ(1);
            ((C1445710ncE) aDListenerS714S0100000_30.l0).Hh();
        }
    }

    public static final void onDismiss$6(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        NextLiveData<Integer> nextLiveDataBl1;
        StartLiveEventViewModel startLiveEventViewModel = (StartLiveEventViewModel) ((PreviewInteractGiftToolbarItem) aDListenerS714S0100000_30.l0).f5646O.getValue();
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(0);
        }
    }

    public static final void onDismiss$7(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        NextLiveData<Integer> nextLiveDataBl1;
        StartLiveEventViewModel startLiveEventViewModel = ((C1440230nTO) aDListenerS714S0100000_30.l0).N;
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(0);
        }
    }

    public static final void onDismiss$8(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        NextLiveData<Integer> nextLiveDataBl1;
        StartLiveEventViewModel startLiveEventViewModel = ((C1440240nTP) aDListenerS714S0100000_30.l0).M;
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(0);
        }
    }

    public static final void onDismiss$21(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        AnchorStickerWrapperWidget anchorStickerWrapperWidget = (AnchorStickerWrapperWidget) aDListenerS714S0100000_30.l0;
        anchorStickerWrapperWidget.x = false;
        if (anchorStickerWrapperWidget.y) {
            anchorStickerWrapperWidget.I2();
            AnchorStickerWrapperWidget anchorStickerWrapperWidget2 = (AnchorStickerWrapperWidget) aDListenerS714S0100000_30.l0;
            C1448530ngm.LIZ(anchorStickerWrapperWidget2.i, anchorStickerWrapperWidget2.z);
            AnchorStickerWrapperWidget anchorStickerWrapperWidget3 = (AnchorStickerWrapperWidget) aDListenerS714S0100000_30.l0;
            C1448530ngm.LIZ(anchorStickerWrapperWidget3.i, anchorStickerWrapperWidget3.A);
        }
        AnchorStickerWrapperWidget anchorStickerWrapperWidget4 = (AnchorStickerWrapperWidget) aDListenerS714S0100000_30.l0;
        anchorStickerWrapperWidget4.z = null;
        anchorStickerWrapperWidget4.A = null;
    }

    public static final void onDismiss$9(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        PreviewBeautyWidget previewBeautyWidget = (PreviewBeautyWidget) aDListenerS714S0100000_30.l0;
        ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(previewBeautyWidget.q, previewBeautyWidget, PreviewBeautyWidget.f5675t[0])).bl1().postValue(0);
        Integer value = C1437940nPh.LIZ.getValue();
        if (value == null || value.intValue() != 0) {
            RxBus.LIZJ().LIZ(new C1437970nPk(true));
        }
    }

    public static final void onDismiss$15(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        String str;
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_detail");
        map.put("event_belong", "live_take");
        if (InterfaceC1432320nGd.LJIIIZ.LIZ(liveEffectContextFactoryDelegate$Type).booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("status", str);
        interfaceC1433380nILLJII.sendLog("gesture_switch", map);
        ((EffectLiveBroadcastActivityProxy) aDListenerS714S0100000_30.l0).LJIJ();
    }

    public static final void onDismiss$22(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        C1460190nza c1460190nza;
        DataCenter dataCenter = ((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).c;
        if (dataCenter != null) {
            c1460190nza = (C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
        } else {
            c1460190nza = null;
        }
        ToolbarTransformWidgetBehavior toolbarTransformWidgetBehavior = (ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0;
        int i = toolbarTransformWidgetBehavior.i.LIZ;
        if (i != 1 && i != 3 && i != 4) {
            if (i == 2 && c1460190nza != null) {
                c1460190nza.LJIILIIL = false;
            }
        } else if (c1460190nza != null) {
            c1460190nza.LJIILIIL = true;
        }
        DataCenter dataCenter2 = toolbarTransformWidgetBehavior.c;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
        }
        if (((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).i.LIZ == 2) {
            RxBus.LIZJ().LIZ(new C1460290nzk());
        }
        ((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).i.LIZ = 0;
    }

    public static final void onDismiss$23(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        C1460190nza c1460190nza;
        DataCenter dataCenter = ((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).c;
        if (dataCenter != null) {
            c1460190nza = (C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
        } else {
            c1460190nza = null;
        }
        ToolbarTransformWidgetBehavior toolbarTransformWidgetBehavior = (ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0;
        int i = toolbarTransformWidgetBehavior.i.LIZ;
        if (i != 1 && i != 3 && i != 4) {
            if (i == 2 && c1460190nza != null) {
                c1460190nza.LJIILIIL = false;
            }
        } else if (c1460190nza != null) {
            c1460190nza.LJIILIIL = true;
        }
        DataCenter dataCenter2 = toolbarTransformWidgetBehavior.c;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
        }
        if (((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).i.LIZ == 2) {
            RxBus.LIZJ().LIZ(new C1460290nzk());
        }
        ((ToolbarTransformWidgetBehavior) aDListenerS714S0100000_30.l0).i.LIZ = 0;
    }

    public static final void onDismiss$5(ADListenerS714S0100000_30 aDListenerS714S0100000_30, DialogInterface dialogInterface) {
        InterfaceC1445230nbS interfaceC1445230nbS;
        StartLiveScene startLiveScene;
        InterfaceC1445130nbI interfaceC1445130nbI;
        InterfaceC1438010nPo interfaceC1438010nPoLJIILJJIL;
        ILiveCoreExtraCameraListener.ExtraCameraListener extraCameraListener;
        if (!LiveCameraResManager.INST.isLoadedRes()) {
            C1445280nbX.LIZ(1);
            InterfaceC1447900nfl interfaceC1447900nfl = ((C1445720ncF) aDListenerS714S0100000_30.l0).v;
            if (interfaceC1447900nfl != null && (interfaceC1438010nPoLJIILJJIL = interfaceC1447900nfl.LJIILJJIL()) != null) {
                C1445180nbN c1445180nbN = (C1445180nbN) interfaceC1438010nPoLJIILJJIL;
                C2352281Gvn c2352281Gvn = c1445180nbN.LIZ;
                if (c2352281Gvn.b != null && (extraCameraListener = c2352281Gvn.f4935m) != null) {
                    extraCameraListener.onStop("onCloseButtonClick", true);
                    c1445180nbN.LIZ.b.closeRecording();
                }
            }
            InterfaceC1445080nbD interfaceC1445080nbD = ((C1445720ncF) aDListenerS714S0100000_30.l0).f;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (interfaceC1445130nbI = startLiveScene.f5631m) != null) {
                interfaceC1445130nbI.onCloseButtonClick();
            } else {
                if (interfaceC1445080nbD == null || (interfaceC1445230nbS = (InterfaceC1445230nbS) interfaceC1445080nbD.getAbility(InterfaceC1445230nbS.class)) == null) {
                    return;
                }
                interfaceC1445230nbS.finish();
            }
        }
    }
}
