package com.bytedance.android.live.room.discovery;

import X.C04YG;
import X.C0CMU;
import X.C0XNL;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1394760mI3;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorPerfMonitorDialog extends IAnchorPerMonitorDialog implements View.OnClickListener {
    public ArrayAdapter<String> adapter;
    public int curLevelMic;
    public int curLevelNet;
    public int curLevelTemp;
    public DataCenter dataCenter;
    public AnchorPerfMonitorDialogDetail dialogDetail;
    public final Map<Integer, Drawable> drawableCache;
    public boolean enableMic;
    public boolean hasStartCountDown;
    public InterfaceC639450Ovs liveStream;
    public CountDownTimer punishCountDownTimer;
    public List<String> records;
    public List<? extends CharSequence> recordsSpan;
    public Room room;

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    public void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog__onClick$___twin___(View view) {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3911;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final ArrayAdapter<String> getAdapter() {
        return this.adapter;
    }

    public final int getCurLevelMic() {
        return this.curLevelMic;
    }

    public final int getCurLevelNet() {
        return this.curLevelNet;
    }

    public final int getCurLevelTemp() {
        return this.curLevelTemp;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final AnchorPerfMonitorDialogDetail getDialogDetail() {
        return this.dialogDetail;
    }

    public final boolean getEnableMic() {
        return this.enableMic;
    }

    public final List<String> getRecords() {
        return this.records;
    }

    public final List<CharSequence> getRecordsSpan() {
        return this.recordsSpan;
    }

    public final Room getRoom() {
        return this.room;
    }

    private final void initDialogUI() {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(this, 64));
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        CountDownTimer countDownTimer = this.punishCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.hasStartCountDown = false;
        AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail = this.dialogDetail;
        if (anchorPerfMonitorDialogDetail != null) {
            anchorPerfMonitorDialogDetail.dismiss();
        }
    }

    public final InterfaceC639450Ovs getLiveStream() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (liveStream = roomContextLIZLLL.getLiveStream()) == null) {
            return null;
        }
        return liveStream.getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        judgeIfNeedStartCountDown();
        updateRecord();
        switchMicStatus(this.curLevelMic, true);
        switchNetStatus(this.curLevelNet);
        switchTempStatus(this.curLevelTemp);
    }

    private final void judgeIfNeedStartCountDown() {
        ILinkServiceExternal iLinkServiceExternal;
        C0CMU pkService;
        Long lValueOf;
        if (!this.hasStartCountDown && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (pkService = iLinkServiceExternal.getPkService()) != null && (lValueOf = Long.valueOf(pkService.Ec())) != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue > 0) {
                startCountDown(jLongValue);
            }
        }
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void updateRecord() {
        ArrayAdapter<CharSequence> adapter;
        List<String> listSubList;
        if (!isShowing()) {
            return;
        }
        if (!this.records.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.pp7));
            ArrayAdapter<String> arrayAdapter = this.adapter;
            if (arrayAdapter != null) {
                arrayAdapter.clear();
            }
            ArrayAdapter<String> arrayAdapter2 = this.adapter;
            if (arrayAdapter2 != null) {
                if (this.records.size() > 1) {
                    listSubList = this.records.subList(0, 2);
                } else {
                    listSubList = this.records.subList(0, 1);
                }
                arrayAdapter2.addAll(listSubList);
            }
            ArrayAdapter<String> arrayAdapter3 = this.adapter;
            if (arrayAdapter3 != null) {
                arrayAdapter3.notifyDataSetChanged();
            }
            AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail = this.dialogDetail;
            if (anchorPerfMonitorDialogDetail != null && (adapter = anchorPerfMonitorDialogDetail.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.pp7));
    }

    public final void setAdapter(ArrayAdapter<String> arrayAdapter) {
        this.adapter = arrayAdapter;
    }

    public final void setCurLevelMic(int i) {
        this.curLevelMic = i;
    }

    public final void setCurLevelNet(int i) {
        this.curLevelNet = i;
    }

    public final void setCurLevelTemp(int i) {
        this.curLevelTemp = i;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setDialogDetail(AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail) {
        this.dialogDetail = anchorPerfMonitorDialogDetail;
    }

    public final void setEnableMic(boolean z) {
        this.enableMic = z;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        super.show();
        DialogLancet.injectIfEnable(iAnchorPerMonitorDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iAnchorPerMonitorDialog);
        C1254790ieI.LIZ(iAnchorPerMonitorDialog);
    }

    public final void setRecords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.records = list;
    }

    public final void setRecordsSpan(List<? extends CharSequence> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recordsSpan = list;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        Intrinsics.checkNotNull(iAnchorPerMonitorDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iAnchorPerMonitorDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iAnchorPerMonitorDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iAnchorPerMonitorDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iAnchorPerMonitorDialog);
        } else {
            ModalEventMonitor.record(3, iAnchorPerMonitorDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iAnchorPerMonitorDialog);
        }
    }

    private final void startCountDown(long j) {
        CountDownTimer countDownTimer = this.punishCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        final long j2 = j * 1000;
        CountDownTimer countDownTimer2 = new CountDownTimer(j2) { // from class: X.05J8
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                long j4 = j3 / 1000;
                TextView textView = (TextView) this.LIZ.findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1151a1, Integer.valueOf((int) j4)));
                }
            }
        };
        this.punishCountDownTimer = countDownTimer2;
        android_os_CountDownTimer_fork_by_transmit_start(countDownTimer2);
        this.hasStartCountDown = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPerfMonitorDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.curLevelTemp = -1;
        this.curLevelNet = -1;
        this.curLevelMic = -1;
        this.records = new ArrayList();
        this.recordsSpan = new ArrayList();
        this.drawableCache = new LinkedHashMap();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iAnchorPerMonitorDialog);
        if (iAnchorPerMonitorDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((iAnchorPerMonitorDialog instanceof BottomSheetDialog) || (iAnchorPerMonitorDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (iAnchorPerMonitorDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(iAnchorPerMonitorDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(iAnchorPerMonitorDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iAnchorPerMonitorDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(iAnchorPerMonitorDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
                c2252541CzJ.LJIIIIZZ(iAnchorPerMonitorDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(iAnchorPerMonitorDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(iAnchorPerMonitorDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        Integer numValueOf;
        float fT;
        super.onCreate(bundle);
        initDialogUI();
        View viewFindViewById = findViewById(R.id._24o_res_0x7f0abce0);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 490));
        }
        View viewFindViewById2 = findViewById(R.id.h1g);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 491));
        }
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) findViewById(R.id.ase);
        if (adjustPercentBar != null) {
            adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061d63), C1621630sBy.LJ(R.color.__res_0x7f061d58), C1621630sBy.LJ(R.color.__res_0x7f061d63));
        }
        AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) findViewById(R.id.ase);
        if (adjustPercentBar2 != null) {
            adjustPercentBar2.LIZ();
        }
        AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) findViewById(R.id.ase);
        if (adjustPercentBar3 != null) {
            adjustPercentBar3.LIZLLL(100, 1, 100, true);
        }
        AdjustPercentBar adjustPercentBar4 = (AdjustPercentBar) findViewById(R.id.ase);
        if (adjustPercentBar4 != null) {
            InterfaceC639450Ovs liveStream = getLiveStream();
            if (liveStream != null) {
                fT = liveStream.t();
            } else {
                fT = 0.01f;
            }
            adjustPercentBar4.setPercent((int) (fT * 100));
        }
        TextView textView = (TextView) findViewById(R.id.lp_);
        if (textView != null) {
            AdjustPercentBar adjustPercentBar5 = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar5 != null) {
                numValueOf = Integer.valueOf(adjustPercentBar5.getPercent());
            } else {
                numValueOf = null;
            }
            textView.setText(String.valueOf(numValueOf));
        }
        AdjustPercentBar adjustPercentBar6 = (AdjustPercentBar) findViewById(R.id.ase);
        if (adjustPercentBar6 != null) {
            adjustPercentBar6.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nt9
                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i2) {
                    TextView textView2 = (TextView) this.LIZ.findViewById(R.id.lp_);
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(i2));
                    }
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i2) {
                    InterfaceC639450Ovs liveStream2 = this.LIZ.getLiveStream();
                    if (liveStream2 != null) {
                        liveStream2.N(i2 / 100.0f);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Room room = this.LIZ.getRoom();
                    if (room != null) {
                        linkedHashMap.put("room_id", String.valueOf(room.getId()));
                        linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                    }
                    linkedHashMap.put("status", String.valueOf(i2));
                    C2359291HGy.LIZLLL().sendLog("livesdk_quality_sound_click", linkedHashMap, new Object[0]);
                }
            });
        }
        this.adapter = new ArrayAdapter<>(getContext(), R.layout.__res_0x7f0d37a1);
        ListView listView = (ListView) findViewById(R.id.list);
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.adapter);
        }
        View viewFindViewById3 = findViewById(R.id.wci);
        int i2 = 0;
        if (viewFindViewById3 != null) {
            if (this.enableMic) {
                i = 0;
            } else {
                i = 8;
            }
            viewFindViewById3.setVisibility(i);
        }
        View viewFindViewById4 = findViewById(R.id.pdf);
        if (viewFindViewById4 != null) {
            if (!this.enableMic) {
                i2 = 8;
            }
            viewFindViewById4.setVisibility(i2);
        }
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchNetStatus(int i) {
        this.curLevelNet = i;
        if (!isShowing()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ImageView imageView = (ImageView) findViewById(R.id.kx4);
                        if (imageView != null) {
                            loadDrawable(imageView, R.drawable.__res_0x7f086a97);
                        }
                        TextView textView = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
                        if (textView != null) {
                            textView.setText("当前未连接网络");
                        }
                        TextView textView2 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
                        if (textView2 != null) {
                            textView2.setText("请检查网络状态");
                            return;
                        }
                        return;
                    }
                    return;
                }
                ImageView imageView2 = (ImageView) findViewById(R.id.kx4);
                if (imageView2 != null) {
                    loadDrawable(imageView2, R.drawable.__res_0x7f086a9d);
                }
                TextView textView3 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
                if (textView3 != null) {
                    textView3.setText("Wi-Fi/移动网络不佳");
                }
                TextView textView4 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
                if (textView4 == null) {
                    return;
                }
                textView4.setText("建议切换网络");
                return;
            }
            ImageView imageView3 = (ImageView) findViewById(R.id.kx4);
            if (imageView3 != null) {
                loadDrawable(imageView3, R.drawable.__res_0x7f086a9b);
            }
            TextView textView5 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
            if (textView5 != null) {
                textView5.setText("Wi-Fi/移动网络波动");
            }
            TextView textView6 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
            if (textView6 == null) {
                return;
            }
            textView6.setText("可能影响开播，请检查网络状态");
            return;
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.kx4);
        if (imageView4 != null) {
            loadDrawable(imageView4, R.drawable.__res_0x7f086a99);
        }
        TextView textView7 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
        if (textView7 != null) {
            textView7.setText("Wi-Fi/移动网络良好");
        }
        TextView textView8 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
        if (textView8 == null) {
            return;
        }
        textView8.setText("建议不要频繁切换网络");
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchTempStatus(int i) {
        this.curLevelTemp = i;
        if (!isShowing()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView imageView = (ImageView) findViewById(R.id.kyl);
                    if (imageView != null) {
                        loadDrawable(imageView, R.drawable.__res_0x7f086bd0);
                    }
                    TextView textView = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
                    if (textView != null) {
                        textView.setText("设备发热严重");
                    }
                    TextView textView2 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
                    if (textView2 != null) {
                        textView2.setText("设备发热严重，建议采取降温措施");
                        return;
                    }
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) findViewById(R.id.kyl);
            if (imageView2 != null) {
                loadDrawable(imageView2, R.drawable.__res_0x7f086bd2);
            }
            TextView textView3 = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
            if (textView3 != null) {
                textView3.setText("设备发热明显");
            }
            TextView textView4 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
            if (textView4 == null) {
                return;
            }
            textView4.setText("设备发热，可能影响开播，建议采取降温措施");
            return;
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.kyl);
        if (imageView3 != null) {
            loadDrawable(imageView3, R.drawable.__res_0x7f086bd1);
        }
        TextView textView5 = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
        if (textView5 != null) {
            textView5.setText("设备温度正常");
        }
        TextView textView6 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
        if (textView6 == null) {
            return;
        }
        textView6.setText("建议适时检查，保障流畅开播");
    }

    public static void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnchorPerfMonitorDialog anchorPerfMonitorDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorPerfMonitorDialog, view);
        } else {
            OperateMonitor.onClick(view, anchorPerfMonitorDialog.getClass().getName());
            com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorPerfMonitorDialog, view);
        }
    }

    private final void loadDrawable(ImageView imageView, int i) {
        if (!this.drawableCache.containsKey(Integer.valueOf(i))) {
            this.drawableCache.put(Integer.valueOf(i), C1621630sBy.LJIIJJI(i));
        }
        imageView.setImageDrawable(this.drawableCache.get(Integer.valueOf(i)));
    }

    public static void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnchorPerfMonitorDialog anchorPerfMonitorDialog, View view) {
        String simpleName;
        anchorPerfMonitorDialog.com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anchorPerfMonitorDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.AnchorPerfMonitorDialog", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchMicStatus(int i, boolean z) {
        C0CMU pkService;
        this.curLevelMic = i;
        if (!isShowing()) {
            return;
        }
        if (i != 5) {
            if (i != 6) {
                if (i != 7) {
                    if (i != 8) {
                        if (!this.enableMic) {
                            return;
                        }
                        ImageView imageView = (ImageView) findViewById(R.id.kx2);
                        if (imageView != null) {
                            loadDrawable(imageView, R.drawable.__res_0x7f086a71);
                        }
                        TextView textView = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                        if (textView != null) {
                            textView.setText("音频状态正常");
                        }
                        TextView textView2 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                        if (textView2 != null) {
                            textView2.setText("适当的音量可以保障观众观看体验");
                        }
                        View viewFindViewById = findViewById(R.id.pdf);
                        if (viewFindViewById != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewFindViewById);
                            return;
                        }
                        return;
                    }
                    View viewFindViewById2 = findViewById(R.id.wci);
                    if (viewFindViewById2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
                        return;
                    }
                    return;
                }
                ImageView imageView2 = (ImageView) findViewById(R.id.kx2);
                if (imageView2 != null) {
                    loadDrawable(imageView2, R.drawable.__res_0x7f086a6b);
                }
                TextView textView3 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                if (textView3 != null) {
                    textView3.setText("无声音输出");
                }
                TextView textView4 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView4 != null) {
                    textView4.setText("建议检查音频设置");
                }
                View viewFindViewById3 = findViewById(R.id.pdf);
                if (viewFindViewById3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewFindViewById3);
                    return;
                }
                return;
            }
            ImageView imageView3 = (ImageView) findViewById(R.id.kx2);
            if (imageView3 != null) {
                loadDrawable(imageView3, R.drawable.__res_0x7f086a6d);
            }
            TextView textView5 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
            if (textView5 != null) {
                textView5.setText("音频音量过大");
            }
            TextView textView6 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
            if (textView6 != null) {
                textView6.setText("建议调低音量或调整麦克风距离");
            }
            View viewFindViewById4 = findViewById(R.id.pdf);
            if (viewFindViewById4 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById4);
                return;
            }
            return;
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.kx2);
        if (imageView4 != null) {
            loadDrawable(imageView4, R.drawable.__res_0x7f086a6f);
        }
        TextView textView7 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
        if (textView7 != null) {
            textView7.setText("已设置静音");
        }
        TextView textView8 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
        if (textView8 != null) {
            textView8.setText("请前往连线设置取消静音");
        }
        View viewFindViewById5 = findViewById(R.id.wci);
        if (viewFindViewById5 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewFindViewById5);
        }
        View viewFindViewById6 = findViewById(R.id.pdf);
        if (viewFindViewById6 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById6);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null && pkService.Ec() > 0) {
            judgeIfNeedStartCountDown();
            ImageView imageView5 = (ImageView) findViewById(R.id.kx2);
            if (imageView5 != null) {
                loadDrawable(imageView5, R.drawable.__res_0x7f086a70);
            }
            TextView textView9 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
            if (textView9 != null) {
                textView9.setText("已被系统静音");
            }
        }
    }
}
