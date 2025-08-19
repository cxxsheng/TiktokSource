package com.bytedance.android.annie.api.bridge;

/* loaded from: classes25.dex */
public interface IShareInfoProvider {
    ShareInfo getShareInfo();

    void injectShareInfo(ShareInfo shareInfo);

    void refreshFromShare();
}
