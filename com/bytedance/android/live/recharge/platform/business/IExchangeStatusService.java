package com.bytedance.android.live.recharge.platform.business;

import X.InterfaceC1458510nws;
import io.reactivex.Observable;

/* loaded from: classes39.dex */
public interface IExchangeStatusService extends InterfaceC1458510nws {
    Observable<Integer> fetchExchangeStatus(int i);

    int getAutoExchangeStatus();

    boolean isExchangeStatusUnsync();

    void syncExchangeStatus(int i, boolean z);
}
