package Y;

import X.AbstractC1436640nNb;
import X.AbstractC1444760nah;
import X.C0WD9;
import X.C0XNL;
import X.C1423070n1i;
import X.C1428340nAD;
import X.C1431860nFt;
import X.C1432260nGX;
import X.C1434920nKp;
import X.C1434930nKq;
import X.C1435400nLb;
import X.C1443590nYo;
import X.C1443600nYp;
import X.C1443760nZ5;
import X.C1444670naY;
import X.C1444680naZ;
import X.C1452940nnt;
import X.C1457430nv8;
import X.C2359291HGy;
import X.C280670AsY;
import X.InterfaceC1426770n7g;
import X.InterfaceC1431790nFm;
import X.InterfaceC1434980nKv;
import X.InterfaceC1436650nNc;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.headset.HeadsetController;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewInteractModeChooserWidget;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustAdapter;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.StickerPanelIntroductionPage;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACListenerS30S0300000_30 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$0(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$1(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$2(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$3(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$3(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$4(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$4(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$6(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS30S0300000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0300000_30.class.getName());
            LIZ$5(aCListenerS30S0300000_30, view);
        }
    }

    public static final void onClick$5(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        InterfaceC1434980nKv interfaceC1434980nKv;
        final C1434920nKp c1434920nKp = (C1434920nKp) aCListenerS30S0300000_30.l0;
        final Sticker sticker = (Sticker) aCListenerS30S0300000_30.l1;
        final C1434930nKq c1434930nKq = (C1434930nKq) aCListenerS30S0300000_30.l2;
        c1434920nKp.a.LIZIZ(sticker.getRealId(), sticker.getTagsUpdatedAt(), new IUpdateTagListener() { // from class: X.0nKs
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
            public final void onFinally() {
                C1434920nKp c1434920nKp2 = c1434920nKp;
                Sticker sticker2 = sticker;
                final C1434930nKq c1434930nKq2 = c1434930nKq;
                c1434920nKp2.getClass();
                c1434920nKp2.LLLLIL(sticker2, new IIsTagNeedUpdatedListener() { // from class: X.0nKu
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedNotUpdate() {
                        c1434930nKq2.e.setVisibility(8);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedUpdate() {
                        c1434930nKq2.e.setVisibility(0);
                    }
                });
            }
        });
        Sticker sticker2 = c1434920nKp.d;
        if (sticker2 != null && sticker2.equals(sticker)) {
            InterfaceC1434980nKv interfaceC1434980nKv2 = c1434920nKp.c;
            if (interfaceC1434980nKv2 != null) {
                interfaceC1434980nKv2.LIZ(Boolean.FALSE, c1434920nKp.d);
            }
            c1434920nKp.d = null;
            c1434920nKp.notifyDataSetChanged();
            return;
        }
        if (!c1434920nKp.a.H4(sticker)) {
            c1434920nKp.f = sticker;
            c1434920nKp.a.E4(c1434920nKp, sticker, C1431860nFt.LIZIZ);
        } else {
            Sticker sticker3 = c1434920nKp.d;
            if (sticker3 != null && sticker3.getId() != sticker.getId() && (interfaceC1434980nKv = c1434920nKp.c) != null) {
                interfaceC1434980nKv.LIZ(Boolean.FALSE, c1434920nKp.d);
            }
            c1434920nKp.d = sticker;
            InterfaceC1434980nKv interfaceC1434980nKv3 = c1434920nKp.c;
            if (interfaceC1434980nKv3 != null) {
                interfaceC1434980nKv3.LIZ(Boolean.TRUE, sticker);
            }
        }
        c1434920nKp.LLLLJI(sticker);
        c1434920nKp.notifyDataSetChanged();
    }

    public static void LIZ$0(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        boolean zLJJLL;
        String simpleName;
        ShareInfo shareInfo;
        C1423070n1i c1423070n1i = ((JSBridgeManager) ((IJSBridgeManager) aCListenerS30S0300000_30.l0)).LJIJI;
        FragmentParamVoNew mFragmentParamsNew = ((AnnieFragment) aCListenerS30S0300000_30.l1).getMFragmentParamsNew();
        if (mFragmentParamsNew != null) {
            zLJJLL = mFragmentParamsNew.LJJLL();
        } else {
            zLJJLL = false;
        }
        FragmentActivity activity = ((AnnieFragment) aCListenerS30S0300000_30.l1).getActivity();
        String bizKey = ((AnnieCard) aCListenerS30S0300000_30.l2).getBizKey();
        c1423070n1i.getClass();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        if (activity != null && (shareInfo = c1423070n1i.LIZ) != null) {
            if (zLJJLL) {
                ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJJJIZL(shareInfo, activity);
            } else {
                ((C0WD9) Annie.LJIIIZ(C0WD9.class, bizKey)).LLIIJI(shareInfo, activity);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.AnnieFragment$bindAnnieCardCallbackNew$1$1$onJSBridgeCreated$1", "com_bytedance_android_annie_container_fragment_AnnieFragment$bindAnnieCardCallbackNew$1$1$onJSBridgeCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        C1457430nv8 c1457430nv8 = ((HeadsetController) aCListenerS30S0300000_30.l0).LJ;
        String simpleName = null;
        if (c1457430nv8 != null) {
            c1457430nv8.LJI(1001, null, false);
        }
        C1452940nnt.LIZIZ(MessageSource.HEAD_SET);
        ((RoomCenterDialog) aCListenerS30S0300000_30.l1).dismiss();
        ((HeadsetController) aCListenerS30S0300000_30.l0).LIZ("livesdk_earphones_suggest_click", (HashMap) aCListenerS30S0300000_30.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.hea23.HeadsetController$showHeadsetTip$1$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_headset_HeadsetController$showHeadsetTip$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        String simpleName;
        String currentUserIdStr;
        InterfaceC1445080nbD interfaceC1445080nbD;
        C280670AsY c280670AsYLIZIZ;
        C1443760nZ5 c1443760nZ5;
        String currentUserIdStr2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        PropertyOwner propertyOwner = ((PreviewAudioInteractModeViewModel) aCListenerS30S0300000_30.l0).b;
        T t2 = propertyOwner.c;
        AudioInteractMode audioInteractMode = ((C1443600nYp) aCListenerS30S0300000_30.l1).LIZ;
        if (t2 != audioInteractMode) {
            propertyOwner.LIZJ(audioInteractMode);
            PreviewInteractModeChooserWidget previewInteractModeChooserWidget = (PreviewInteractModeChooserWidget) aCListenerS30S0300000_30.l2;
            AudioInteractMode audioInteractMode2 = (AudioInteractMode) ((PreviewAudioInteractModeViewModel) aCListenerS30S0300000_30.l0).b.c;
            previewInteractModeChooserWidget.getClass();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User2 = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User2.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_takepage_play_icon_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", currentUserIdStr), TuplesKt.to("live_type", C1444670naY.LIZJ(previewInteractModeChooserWidget.Jg().gl1().getValue())), TuplesKt.to("function_type", C1444670naY.LIZIZ(audioInteractMode2))), new Object[0]);
            PreviewInteractModeChooserWidget previewInteractModeChooserWidget2 = (PreviewInteractModeChooserWidget) aCListenerS30S0300000_30.l2;
            PreviewAudioInteractModeViewModel previewAudioInteractModeViewModel = (PreviewAudioInteractModeViewModel) aCListenerS30S0300000_30.l0;
            if (previewInteractModeChooserWidget2.Jg().gl1().getValue() == LiveMode.AUDIO && previewAudioInteractModeViewModel.b.c == AudioInteractMode.Chorus) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService2 == null || (interfaceC1485280oe3User = iUserService2.user()) == null || (currentUserIdStr2 = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr2 = "";
                }
                linkedHashMap.put("user_id", currentUserIdStr2);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_chorus_icon_click", linkedHashMap, Room.class);
            }
            if (C1443590nYo.LIZ(((PreviewInteractModeChooserWidget) aCListenerS30S0300000_30.l2).Ah()) && (interfaceC1445080nbD = ((PreviewInteractModeChooserWidget) aCListenerS30S0300000_30.l2).f) != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (c1443760nZ5 = (C1443760nZ5) c280670AsYLIZIZ.getAbility(C1443760nZ5.class)) != null) {
                AbstractC1444760nah source = C1444680naZ.LIZ(((C1443600nYp) aCListenerS30S0300000_30.l1).LIZ);
                Intrinsics.checkNotNullParameter(source, "source");
                c1443760nZ5.b.LIZJ(source);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewInteractModeChooserWidget$initView$1$1", "com_bytedance_android_live_broadcast_widget_PreviewInteractModeChooserWidget$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        String simpleName;
        List<Sticker> subStickers;
        int adapterPosition = ((AbstractC1436640nNb) aCListenerS30S0300000_30.l0).getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < ((ArrayList) ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).c).size()) {
            List<String> list = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).b).LIZIZ().getLiveComposerPresenter().H4((Sticker) ((ArrayList) ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).c).get(adapterPosition)) && ((subStickers = ((Sticker) ((ArrayList) ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).c).get(adapterPosition)).getSubStickers()) == null || !(!subStickers.isEmpty()) || !((Boolean) ((Function1) aCListenerS30S0300000_30.l2).invoke(((ArrayList) ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).c).get(adapterPosition))).booleanValue())) {
                int adapterPosition2 = ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).d + (((AbstractC1436640nNb) aCListenerS30S0300000_30.l0).getAdapterPosition() - adapterPosition);
                if (adapterPosition2 >= 0 && adapterPosition2 < ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).getItemCount()) {
                    ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).notifyItemChanged(adapterPosition2);
                }
                LiveColorAdjustAdapter liveColorAdjustAdapter = (LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1;
                liveColorAdjustAdapter.d = adapterPosition;
                InterfaceC1436650nNc interfaceC1436650nNc = liveColorAdjustAdapter.e;
                if (interfaceC1436650nNc != null) {
                    interfaceC1436650nNc.LIZ((Sticker) ((ArrayList) liveColorAdjustAdapter.c).get(adapterPosition));
                }
                InterfaceC1436650nNc interfaceC1436650nNc2 = ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).e;
                if (interfaceC1436650nNc2 != null) {
                    interfaceC1436650nNc2.LIZIZ();
                }
                ((LiveColorAdjustAdapter) aCListenerS30S0300000_30.l1).notifyItemChanged(((AbstractC1436640nNb) aCListenerS30S0300000_30.l0).getAdapterPosition());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ava3.LiveColorAdjustAdapter$onBindBeautyItemViewHolder$2", "com_bytedance_android_live_effect_avadjust_LiveColorAdjustAdapter$onBindBeautyItemViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        String simpleName;
        View view2;
        Context context;
        String str;
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(((Sticker.EffectTipsInfo) aCListenerS30S0300000_30.l0).LIZ()) && (view2 = ((LiveStickerDialog) aCListenerS30S0300000_30.l1).getView()) != null && (context = view2.getContext()) != null) {
            LiveStickerDialog liveStickerDialog = (LiveStickerDialog) aCListenerS30S0300000_30.l1;
            Sticker.EffectTipsInfo effectTipsInfo = (Sticker.EffectTipsInfo) aCListenerS30S0300000_30.l0;
            Sticker sticker = (Sticker) aCListenerS30S0300000_30.l2;
            String strAppendParams = liveStickerDialog.appendParams(effectTipsInfo.LIZ(), sticker);
            InterfaceC1431790nFm interfaceC1431790nFm = liveStickerDialog.commonAbility;
            if (interfaceC1431790nFm != null) {
                interfaceC1431790nFm.LLIIII(context, strAppendParams);
            }
            if (C1428340nAD.LIZIZ(liveStickerDialog.liveEffectScene)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C1432260nGX.LJFF(sticker, "click", str);
            liveStickerDialog.dismiss();
        } else if (!((Sticker.EffectTipsInfo) aCListenerS30S0300000_30.l0).getSubTipList().isEmpty()) {
            StickerPanelIntroductionPage stickerPanelIntroductionPage = (StickerPanelIntroductionPage) ((LiveStickerDialog) aCListenerS30S0300000_30.l1)._$_findCachedViewById(R.id.l6a);
            if (stickerPanelIntroductionPage != null) {
                Sticker.EffectTipsInfo effectTipsInfo2 = (Sticker.EffectTipsInfo) aCListenerS30S0300000_30.l0;
                stickerPanelIntroductionPage.setTitle(effectTipsInfo2.getTipTitle());
                stickerPanelIntroductionPage.setIntroductionInfoList(effectTipsInfo2.getSubTipList());
            }
            View view_$_findCachedViewById = ((LiveStickerDialog) aCListenerS30S0300000_30.l1)._$_findCachedViewById(R.id.l6a);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            if (((Sticker) aCListenerS30S0300000_30.l2) != null && !C1428340nAD.LIZ(((LiveStickerDialog) aCListenerS30S0300000_30.l1).liveEffectScene)) {
                C1432260nGX.LJIILJJIL((Sticker) aCListenerS30S0300000_30.l2, ((LiveStickerDialog) aCListenerS30S0300000_30.l1).page);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerDialog$showHint$1", "com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog$showHint$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS30S0300000_30 aCListenerS30S0300000_30, View view) {
        StickerPanelIntroductionPage stickerPanelIntroductionPage;
        View view2;
        Context context;
        String str;
        String effectId;
        String resourceId;
        String simpleName = null;
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(((Sticker.EffectTipsInfo) ((Ref.ObjectRef) aCListenerS30S0300000_30.l0).element).LIZ()) && (view2 = ((LiveStickerDialogV2) aCListenerS30S0300000_30.l1).getView()) != null && (context = view2.getContext()) != null) {
            LiveStickerDialogV2 liveStickerDialogV2 = (LiveStickerDialogV2) aCListenerS30S0300000_30.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS30S0300000_30.l0;
            Sticker sticker = (Sticker) aCListenerS30S0300000_30.l2;
            StickerDialogUIViewModel stickerDialogUIViewModel = liveStickerDialogV2.stickerDialogUIViewModel;
            if (stickerDialogUIViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
                stickerDialogUIViewModel = null;
            }
            String url = ((Sticker.EffectTipsInfo) objectRef.element).LIZ();
            stickerDialogUIViewModel.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            if (url.length() != 0) {
                Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                if (sticker != null) {
                    effectId = sticker.getEffectId();
                } else {
                    effectId = null;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("effect_id", effectId);
                if (sticker != null) {
                    resourceId = sticker.getResourceId();
                } else {
                    resourceId = null;
                }
                url = builderAppendQueryParameter.appendQueryParameter("resource_id", resourceId).build().toString();
                Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
            }
            InterfaceC1431790nFm interfaceC1431790nFm = stickerDialogUIViewModel.g;
            if (interfaceC1431790nFm != null) {
                interfaceC1431790nFm.LLIIII(context, url);
            }
            if (C1428340nAD.LIZIZ(liveStickerDialogV2.liveEffectScene)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C1432260nGX.LJFF(sticker, "click", str);
            liveStickerDialogV2.hide();
        } else if (!((Sticker.EffectTipsInfo) ((Ref.ObjectRef) aCListenerS30S0300000_30.l0).element).getSubTipList().isEmpty()) {
            View view3 = ((LiveStickerDialogV2) aCListenerS30S0300000_30.l1).getView();
            if (view3 != null && (stickerPanelIntroductionPage = (StickerPanelIntroductionPage) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.l6a)) != null) {
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aCListenerS30S0300000_30.l0;
                stickerPanelIntroductionPage.setTitle(((Sticker.EffectTipsInfo) objectRef2.element).getTipTitle());
                stickerPanelIntroductionPage.setIntroductionInfoList(((Sticker.EffectTipsInfo) objectRef2.element).getSubTipList());
                stickerPanelIntroductionPage.setVisibility(0);
            }
            Sticker sticker2 = (Sticker) aCListenerS30S0300000_30.l2;
            if (sticker2 != null) {
                C1432260nGX.LJIILJJIL(sticker2, ((LiveStickerDialogV2) aCListenerS30S0300000_30.l1).liveEffectScene.getPage());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0300000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogV2$updateHintView$2$1", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_LiveStickerDialogV2$updateHintView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS30S0300000_30(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
