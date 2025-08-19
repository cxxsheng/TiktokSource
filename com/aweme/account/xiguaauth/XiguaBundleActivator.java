package com.aweme.account.xiguaauth;

import X.C0VLX;
import com.aweme.account.thirdservicemanger.BundleActivator;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;

/* loaded from: classes13.dex */
public final class XiguaBundleActivator implements BundleActivator {
    public static XiguaBundleActivator LIZ() {
        return new XiguaBundleActivator();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.aweme.account.thirdservicemanger.BundleActivator
    public void onStart() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
            if (!C0VLX.LIZ().LIZ("video_article")) {
                C0VLX.LIZ().LIZJ("video_article", new XiguaAuth());
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
