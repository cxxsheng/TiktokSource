package com.bytedance.android.livehostapi.business;

import X.C1G9D;
import com.bytedance.android.live.base.IService;

/* loaded from: classes47.dex */
public interface IHostWallet extends IService, C1G9D, IHostWalletForSaas {
    String getCJAppId();

    String getCJMerchantId();

    boolean isFinancialVisible();
}
