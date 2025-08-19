package com.aweme.account.qqauth;

import X.C0VLX;
import X.C0VXD;
import com.aweme.account.thirdservicemanger.BundleActivator;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.bytedance.iac.iacGen.api.IaC;
import kotlin.Lazy;

/* loaded from: classes13.dex */
public final class QQBundleActivator implements BundleActivator {
    public static QQBundleActivator LIZ() {
        return new QQBundleActivator();
    }

    @Override // com.aweme.account.thirdservicemanger.BundleActivator
    public void onStart() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
        if (!C0VLX.LIZ().LIZ("qzone_sns")) {
            C0VLX.LIZ().LIZJ("qzone_sns", new QQAuth());
        }
    }
}
