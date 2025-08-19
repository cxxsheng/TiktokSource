package com.aweme.account.wxauth;

import X.C0VLX;
import X.C0VXD;
import com.aweme.account.thirdservicemanger.BundleActivator;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.bytedance.iac.iacGen.api.IaC;
import kotlin.Lazy;

/* loaded from: classes13.dex */
public final class WXBundleActivator implements BundleActivator {
    public static WXBundleActivator LIZ() {
        return new WXBundleActivator();
    }

    @Override // com.aweme.account.thirdservicemanger.BundleActivator
    public void onStart() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
        if (!C0VLX.LIZ().LIZ("weixin")) {
            C0VLX.LIZ().LIZJ("weixin", new WXAuth());
        }
    }
}
