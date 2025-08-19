package com.bytedance.android.live.broadcast.view;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreviewAddPoiNotifyDialog extends Dialog {
    public void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PreviewAddPoiNotifyDialog previewAddPoiNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewAddPoiNotifyDialog, false);
        }
        previewAddPoiNotifyDialog.com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PreviewAddPoiNotifyDialog previewAddPoiNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewAddPoiNotifyDialog, true);
        }
        previewAddPoiNotifyDialog.com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PreviewAddPoiNotifyDialog previewAddPoiNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewAddPoiNotifyDialog, false);
        }
        previewAddPoiNotifyDialog.com_bytedance_android_live_broadcast_view_PreviewAddPoiNotifyDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAddPoiNotifyDialog(Context context) {
        super(context, R.style.__res_0x7f120c1d);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3868, (ViewGroup) null));
    }
}
