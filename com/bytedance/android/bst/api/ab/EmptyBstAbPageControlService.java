package com.bytedance.android.bst.api.ab;

/* loaded from: classes47.dex */
public final class EmptyBstAbPageControlService implements IBstAbPageControl {
    @Override // com.bytedance.android.bst.api.ab.IBstAbPageControl
    public boolean isBstBindEnable(String str) {
        return false;
    }

    @Override // com.bytedance.android.bst.api.ab.IBstAbPageControl
    public boolean isOriginReportEnable(String str) {
        return true;
    }
}
