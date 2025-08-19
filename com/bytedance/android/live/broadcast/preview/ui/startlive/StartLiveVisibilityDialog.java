package com.bytedance.android.live.broadcast.preview.ui.startlive;

import X.C0B9B;
import X.C1440690nU8;
import X.C1440700nU9;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityRange;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog;
import com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartLiveVisibilityDialog extends AbsLiveVisibilityDialog {
    public static final C1440690nU8 Companion = new Object() { // from class: X.0nU8
    };
    public PreviewWidgetContext dataContext;
    public boolean mIsSecretUser;
    public InterfaceC1162204Zt<Integer> selectedStartLiveVisibility;
    public StartLiveViewModel startLiveViewModel;
    public StartLiveVisibilityContext visibilityContext;

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public boolean getMIsSecretUser() {
        return this.mIsSecretUser;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public InterfaceC1162204Zt<Integer> getSelectedStartLiveVisibility() {
        return this.selectedStartLiveVisibility;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public StartLiveVisibilityContext getVisibilityContext() {
        return this.visibilityContext;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public Integer paidLiveType() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFl1;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtFl1 = startLiveViewModel.Fl1()) != null) {
            return interfaceC1162204ZtFl1.getValue();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean hasCreatePaidLivePermission() {
        /*
            r2 = this;
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r2.dataContext
            r1 = 1
            if (r0 == 0) goto L3a
            X.04Zy r0 = r0.kl1()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r0
            if (r0 == 0) goto L3a
            X.0o4z r0 = r0.u1
            if (r0 == 0) goto L3a
            boolean r0 = r0.LIZ()
            if (r0 != r1) goto L3a
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r0 = r2.startLiveViewModel
            if (r0 == 0) goto L38
            X.04Zt r0 = r0.dm1()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
        L2d:
            boolean r0 = com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils.LIZLLL(r0)
            if (r0 == 0) goto L3a
        L33:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L38:
            r0 = 0
            goto L2d
        L3a:
            r1 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.ui.startlive.StartLiveVisibilityDialog.hasCreatePaidLivePermission():java.lang.Boolean");
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void setMIsSecretUser(boolean z) {
        this.mIsSecretUser = z;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void setSelectedStartLiveVisibility(InterfaceC1162204Zt<Integer> interfaceC1162204Zt) {
        this.selectedStartLiveVisibility = interfaceC1162204Zt;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void setVisibilityContext(StartLiveVisibilityContext startLiveVisibilityContext) {
        this.visibilityContext = startLiveVisibilityContext;
    }

    private final void logPaidLiveEntranceShow(String str) {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_visible_range_paid_show", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", str), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void postOpenPaidLivePanelEvent(String enterFromMerge, String manageEnter) {
        InterfaceC1616790s4A<C0B9B> interfaceC1616790s4AHl1;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(manageEnter, "manageEnter");
        PreviewWidgetContext previewWidgetContext = this.dataContext;
        if (previewWidgetContext != null && (interfaceC1616790s4AHl1 = previewWidgetContext.hl1()) != null) {
            interfaceC1616790s4AHl1.LIZ(new C0B9B(enterFromMerge, manageEnter));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public DialogFragment createStreamAllowlistDialog(StartLiveVisibilityContext startLiveVisibilityContext, boolean z) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        C1440700nU9 c1440700nU9 = StreamAllowlistDialog.Companion;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        boolean mIsSecretUser = getMIsSecretUser();
        c1440700nU9.getClass();
        StreamAllowlistDialog streamAllowlistDialog = new StreamAllowlistDialog();
        streamAllowlistDialog.startLiveViewModel = startLiveViewModel;
        streamAllowlistDialog.setVisibilityContext(startLiveVisibilityContext);
        streamAllowlistDialog.setMIsSecretUser(mIsSecretUser);
        if (startLiveViewModel != null) {
            interfaceC1162204ZtRl1 = startLiveViewModel.Rl1();
        } else {
            interfaceC1162204ZtRl1 = null;
        }
        streamAllowlistDialog.setSelectedStartLiveVisibility(interfaceC1162204ZtRl1);
        return streamAllowlistDialog;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void sendVisibleRangeSettingClickLog(String actionType, String currentUserId) {
        LiveMode value;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_media_room", str);
        pairArr[1] = TuplesKt.to("user_id", currentUserId);
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        pairArr[3] = TuplesKt.to("visible_range", actionType);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_visible_range_setting_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void sendOnResumeLog(Map<Integer, StartLiveVisibilityItemView> settingItemMap, String currentUserId) {
        LiveMode value;
        String str;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Intrinsics.checkNotNullParameter(settingItemMap, "settingItemMap");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        Integer value2 = null;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_media_room", str);
        pairArr[1] = TuplesKt.to("user_id", currentUserId);
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtRl1 = startLiveViewModel2.Rl1()) != null) {
            value2 = interfaceC1162204ZtRl1.getValue();
        }
        pairArr[3] = TuplesKt.to("visible_range", StartLiveVisibilityRange.LIZIZ(value2, getMIsSecretUser()));
        iLiveLoggerLIZLLL.sendLog("livesdk_live_visible_range_setting_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        if (settingItemMap.containsKey(7)) {
            logPaidLiveEntranceShow(currentUserId);
        }
    }
}
