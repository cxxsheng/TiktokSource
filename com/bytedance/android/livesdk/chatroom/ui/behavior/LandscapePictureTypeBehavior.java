package com.bytedance.android.livesdk.chatroom.ui.behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C07BA;
import X.C0C7G;
import X.C0XNL;
import X.C1673506aA;
import X.C1770006pj;
import X.C1875507Gc;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LandscapePicTypeSettingDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapePictureTypeBehavior implements C078W {
    public final Room a;
    public LandscapePicTypeSettingDialog b;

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
        return C1770006pj.LJJI;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        Boolean boolLIZ = LivePluginProperties.LIVE_LANDSCAPE_PIC_TYPE_SETTING_RED_DOT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public LandscapePictureTypeBehavior(Room room) {
        this.a = room;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, LandscapePictureTypeBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        LIZIZ("livesdk_picture_fit_setting_show", null);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        LandscapePicTypeSettingDialog landscapePicTypeSettingDialog = this.b;
        if (landscapePicTypeSettingDialog != null) {
            landscapePicTypeSettingDialog.dismiss();
            this.b = null;
        }
    }

    public static void LIZ(LandscapePictureTypeBehavior landscapePictureTypeBehavior, View view) {
        Window window;
        LandscapePicTypeSettingDialog landscapePicTypeSettingDialog;
        Context context;
        landscapePictureTypeBehavior.getClass();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_LANDSCAPE_PIC_TYPE_SETTING_RED_DOT;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        String simpleName = null;
        landscapePictureTypeBehavior.LIZIZ("livesdk_picture_fit_setting", null);
        if (landscapePictureTypeBehavior.b == null) {
            if (view != null && (context = view.getContext()) != null) {
                landscapePicTypeSettingDialog = new LandscapePicTypeSettingDialog(context, new ALambdaS887S0100000_3(landscapePictureTypeBehavior, 459));
            } else {
                landscapePicTypeSettingDialog = null;
            }
            landscapePictureTypeBehavior.b = landscapePicTypeSettingDialog;
        }
        LandscapePicTypeSettingDialog landscapePicTypeSettingDialog2 = landscapePictureTypeBehavior.b;
        if (landscapePicTypeSettingDialog2 != null && (window = landscapePicTypeSettingDialog2.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        LandscapePicTypeSettingDialog landscapePicTypeSettingDialog3 = landscapePictureTypeBehavior.b;
        if (landscapePicTypeSettingDialog3 != null && !landscapePicTypeSettingDialog3.isShowing()) {
            landscapePictureTypeBehavior.LIZIZ("livesdk_picture_fit_setting_button_show", C1875507Gc.LIZIZ(null));
            LandscapePicTypeSettingDialog landscapePicTypeSettingDialog4 = landscapePictureTypeBehavior.b;
            if (landscapePicTypeSettingDialog4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(landscapePicTypeSettingDialog4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(landscapePictureTypeBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.beh.LandscapePictureTypeBehavior", "com_bytedance_android_livesdk_chatroom_ui_behavior_LandscapePictureTypeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(String str, String str2) {
        String currentUserIdStr;
        String ownerUserIdString;
        String str3;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[8];
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        LiveMode streamType = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        pairArr[0] = TuplesKt.to("user_id", currentUserIdStr);
        Room room = this.a;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        pairArr[2] = TuplesKt.to("room_orientation", C2359291HGy.LJII);
        pairArr[3] = TuplesKt.to("enter_method", filter.getMap().get("enter_method"));
        pairArr[4] = TuplesKt.to("enter_from_merge", filter.getMap().get("enter_from_merge"));
        Room room2 = this.a;
        if (room2 != null) {
            streamType = room2.getStreamType();
        }
        pairArr[5] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
        pairArr[6] = TuplesKt.to("picture_type", str2);
        if (C1875507Gc.LJFF()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[7] = TuplesKt.to("is_sandwich", str3);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }
}
