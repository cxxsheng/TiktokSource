package com.bytedance.android.live.broadcast.preview.ui.startlive;

import X.C1440700nU9;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;

/* loaded from: classes25.dex */
public final class StreamAllowlistDialog extends AbsStreamAllowlistDialog {
    public static final C1440700nU9 Companion = new Object() { // from class: X.0nU9
    };
    public boolean mIsSecretUser;
    public InterfaceC1162204Zt<Integer> selectedStartLiveVisibility;
    public StartLiveViewModel startLiveViewModel;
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
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtQl1 = startLiveViewModel.ql1()) != null) {
            return interfaceC1162204ZtQl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog
    public Integer paidLiveType() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFl1;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtFl1 = startLiveViewModel.Fl1()) != null) {
            return interfaceC1162204ZtFl1.getValue();
        }
        return null;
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
