package com.aweme.account.weiboauth;

import X.C0VLX;
import X.C0VXD;
import com.aweme.account.thirdservicemanger.BundleActivator;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.bytedance.iac.iacGen.api.IaC;
import kotlin.Lazy;

/* loaded from: classes13.dex */
public final class WeiboBundleActivator implements BundleActivator {
    public static WeiboBundleActivator LIZ() {
        return new WeiboBundleActivator();
    }

    @Override // com.aweme.account.thirdservicemanger.BundleActivator
    public void onStart() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
        if (!C0VLX.LIZ().LIZ("sina_weibo")) {
            C0VLX.LIZ().LIZJ("sina_weibo", new WeiboAuth());
        }
    }
}
