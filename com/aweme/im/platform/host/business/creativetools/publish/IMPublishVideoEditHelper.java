package com.aweme.im.platform.host.business.creativetools.publish;

import X.C0LC3;
import X.C543160LBv;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMPublishVideoEditHelper {
    public final Activity LIZ;
    public final C543160LBv LIZIZ;
    public final C0LC3 LIZJ;

    public final void LIZ() {
        ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this, 0);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(this, (IMPublishVideoEditHelper) aLambdaS896S0100000_12, (Function1<? super IComposerService, Unit>) 0));
    }

    public static String LIZIZ(Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            objCreateFailure = GsonUtil.toJson(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.creativetools.pu.IMPublishVideoEditHelper", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public IMPublishVideoEditHelper(Activity activity, C543160LBv params, C0LC3 c0lc3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = activity;
        this.LIZIZ = params;
        this.LIZJ = c0lc3;
    }
}
