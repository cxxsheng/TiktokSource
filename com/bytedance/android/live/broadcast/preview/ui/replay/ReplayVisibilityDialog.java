package com.bytedance.android.live.broadcast.preview.ui.replay;

import X.C1440670nU6;
import X.C1440680nU7;
import X.C1756906nc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1894107Ng;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ReplayVisibilityDialog extends AbsLiveVisibilityDialog {
    public static final C1440670nU6 Companion = new Object() { // from class: X.0nU6
    };
    public DataCenter dataCenter;
    public boolean mIsSecretUser;
    public InterfaceC1162204Zt<Integer> selectedStartLiveVisibility;
    public StartLiveVisibilityContext visibilityContext;

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public Integer paidLiveType() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void postOpenPaidLivePanelEvent(String enterFromMerge, String manageEnter) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(manageEnter, "manageEnter");
    }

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
    public Boolean hasCreatePaidLivePermission() {
        return Boolean.FALSE;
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

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public DialogFragment createStreamAllowlistDialog(StartLiveVisibilityContext startLiveVisibilityContext, boolean z) {
        C1440680nU7 c1440680nU7 = ReplayAllowlistDialog.Companion;
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = getSelectedStartLiveVisibility();
        c1440680nU7.getClass();
        ReplayAllowlistDialog replayAllowlistDialog = new ReplayAllowlistDialog();
        replayAllowlistDialog.setVisibilityContext(startLiveVisibilityContext);
        replayAllowlistDialog.setMIsSecretUser(z);
        replayAllowlistDialog.setSelectedStartLiveVisibility(selectedStartLiveVisibility);
        return replayAllowlistDialog;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    public void sendVisibleRangeSettingClickLog(String actionType, String currentUserId) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null) {
            interfaceC1894107NgLJFF.sendLog(this.dataCenter, "livesdk_replay_video_visible_range_setting_click", MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", actionType), TuplesKt.to("event_page", "live_replay"), TuplesKt.to("user_id", currentUserId)), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendOnResumeLog(java.util.Map<java.lang.Integer, com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView> r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "settingItemMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "currentUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.07Ng r4 = X.C1756906nc.LJFF()
            if (r4 == 0) goto L53
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r7.dataCenter
            r6 = 3
            kotlin.Pair[] r5 = new kotlin.Pair[r6]
            X.04Zt r0 = r7.getSelectedStartLiveVisibility()
            if (r0 == 0) goto L73
            java.lang.Object r1 = r0.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
        L21:
            r2 = 2
            if (r1 == 0) goto L70
            int r0 = r1.intValue()
            if (r0 != 0) goto L54
            java.lang.String r1 = "all"
        L2c:
            java.lang.String r0 = "visible_range"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r6 = 0
            r5[r6] = r0
            java.lang.String r1 = "event_page"
            java.lang.String r0 = "live_replay"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r5[r0] = r1
            java.lang.String r0 = "user_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r9)
            r5[r2] = r0
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "livesdk_replay_video_visible_range_setting_show"
            r4.sendLog(r3, r0, r2, r1)
        L53:
            return
        L54:
            int r0 = r1.intValue()
            if (r0 != r2) goto L5d
            java.lang.String r1 = "friends"
            goto L2c
        L5d:
            int r0 = r1.intValue()
            if (r0 != r6) goto L66
            java.lang.String r1 = "customize"
            goto L2c
        L66:
            int r1 = r1.intValue()
            r0 = 4
            if (r1 != r0) goto L70
            java.lang.String r1 = "invisible"
            goto L2c
        L70:
            java.lang.String r1 = ""
            goto L2c
        L73:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.ui.replay.ReplayVisibilityDialog.sendOnResumeLog(java.util.Map, java.lang.String):void");
    }
}
