package com.bytedance.android.livesdk.chatroom.ui.decoration.legacy;

import X.C0BK1;
import X.C0BK5;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1480460oWH;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C1921907Xy;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C296610BdA;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class RoomDecorationListDialog extends Dialog implements C0BK5 {
    public boolean isViewValid;
    public C296610BdA mAdapter;
    public RecyclerView mDecorateList;
    public C1480460oWH mRoomDecorationList;

    public void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__onStop$___twin___() {
        super.onStop();
        this.isViewValid = false;
    }

    private void initView() {
        this.mDecorateList = (RecyclerView) findViewById(R.id.fs1);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.isViewValid = true;
        getRoomDecorationList();
    }

    private void getRoomDecorationList() {
        C1480460oWH c1480460oWH = this.mRoomDecorationList;
        if (c1480460oWH == null) {
            getRoomDecorationListFailed(new Throwable("mRoomDecorationList is null "));
        } else {
            getRoomDecorationListSuccess(c1480460oWH);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RoomDecorationListDialog roomDecorationListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomDecorationListDialog, false);
        }
        roomDecorationListDialog.com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RoomDecorationListDialog roomDecorationListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomDecorationListDialog, true);
        }
        roomDecorationListDialog.com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RoomDecorationListDialog roomDecorationListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(roomDecorationListDialog, false);
        }
        roomDecorationListDialog.com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog__onStop$___twin___();
    }

    private void getRoomDecorationListFailed(Throwable th) {
        if (!this.isViewValid) {
            return;
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private void getRoomDecorationListSuccess(C1480460oWH c1480460oWH) {
        if (!this.isViewValid) {
            return;
        }
        if (this.mAdapter == null) {
            this.mAdapter = new C296610BdA(c1480460oWH, this);
            SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), 3, 1);
            sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0Bd0
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int itemViewType;
                    C296610BdA c296610BdA = this.LIZ.mAdapter;
                    if (c296610BdA == null || ((itemViewType = c296610BdA.getItemViewType(i)) != 1 && itemViewType != 2)) {
                        return 1;
                    }
                    return 3;
                }
            });
            this.mDecorateList.setLayoutManager(sSGridLayoutManager);
            this.mDecorateList.setAdapter(this.mAdapter);
        }
        C296610BdA c296610BdA = this.mAdapter;
        ((ArrayList) c296610BdA.a).clear();
        c296610BdA.LLLLIL(c1480460oWH);
        c296610BdA.notifyDataSetChanged();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_decoration_legacy_RoomDecorationListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3a9d);
        Window window = getWindow();
        if (window != null) {
            if (C1621630sBy.LJJIIZI()) {
                window.setLayout(-1, -2);
                window.setGravity(80);
            } else {
                window.setLayout(C1621630sBy.LIZJ(392.0f), -1);
                window.setGravity(5);
                if (Build.BRAND.toLowerCase().equals("xiaomi") && DigHoleScreenUtil.LIZIZ(getContext(), C1621630sBy.LJJIIZI(), false)) {
                    View viewFindViewById = findViewById(R.id.container);
                    ((FrameLayout.LayoutParams) viewFindViewById.getLayoutParams()).topMargin = C1621630sBy.LIZJ(40.0f);
                    viewFindViewById.requestLayout();
                }
            }
        }
        initView();
    }

    @Override // X.C0BK5
    public void onSelected(RoomDecoration roomDecoration) {
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1921907Xy.LIZ(linkedHashMap, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
        linkedHashMap.put("prop_id", String.valueOf(roomDecoration.getId()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_prop_select", linkedHashMap, Room.class);
        dismiss();
        RxBus.LIZJ().LIZ(new C0BK1(roomDecoration));
    }

    public RoomDecorationListDialog(Context context, int i, C1480460oWH c1480460oWH) {
        super(context, i);
        this.mRoomDecorationList = c1480460oWH;
    }
}
