package com.aweme.account.toutiaoauth;

import X.C0VLX;
import X.C0VXD;
import com.aweme.account.thirdservicemanger.BundleActivator;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.bytedance.iac.iacGen.api.IaC;
import kotlin.Lazy;

/* loaded from: classes13.dex */
public final class ToutiaoBundleActivator implements BundleActivator {
    public static ToutiaoBundleActivator LIZ() {
        return new ToutiaoBundleActivator();
    }

    @Override // com.aweme.account.thirdservicemanger.BundleActivator
    public void onStart() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
        if (!C0VLX.LIZ().LIZ("toutiao")) {
            C0VLX.LIZ().LIZJ("toutiao", new BaseTouTiaoAuth() { // from class: X.0VTN
            });
        }
    }
}
