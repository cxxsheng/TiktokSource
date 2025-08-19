package com.bytedance.android.ec.common.api;

/* loaded from: classes7.dex */
public interface IECPendantStateService {
    void addPendantStateListener(String str, IECPendantStateListener iECPendantStateListener);

    IECPendantStateListener getPendantStateListener(String str);

    IECPendantStateListener removePendantStateListener(String str);
}
