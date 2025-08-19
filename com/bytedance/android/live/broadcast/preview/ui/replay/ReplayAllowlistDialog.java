package com.bytedance.android.live.broadcast.preview.ui.replay;

import X.C1440680nU7;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;

/* loaded from: classes25.dex */
public final class ReplayAllowlistDialog extends AbsStreamAllowlistDialog {
    public static final C1440680nU7 Companion = new Object() { // from class: X.0nU7
    };
    public boolean mIsSecretUser;
    public InterfaceC1162204Zt<Integer> selectedStartLiveVisibility;
    public StartLiveVisibilityContext visibilityContext;

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public boolean getMIsSecretUser() {
        return this.mIsSecretUser;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public InterfaceC1162204Zt<Integer> getSelectedStartLiveVisibility() {
        return this.selectedStartLiveVisibility;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public StartLiveVisibilityContext getVisibilityContext() {
        return this.visibilityContext;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public Boolean hasVIP() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public Integer paidLiveType() {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public void setMIsSecretUser(boolean z) {
        this.mIsSecretUser = z;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public void setSelectedStartLiveVisibility(InterfaceC1162204Zt<Integer> interfaceC1162204Zt) {
        this.selectedStartLiveVisibility = interfaceC1162204Zt;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public void setVisibilityContext(StartLiveVisibilityContext startLiveVisibilityContext) {
        this.visibilityContext = startLiveVisibilityContext;
    }
}
