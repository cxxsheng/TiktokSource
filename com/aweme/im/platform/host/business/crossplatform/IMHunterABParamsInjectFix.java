package com.aweme.im.platform.host.business.crossplatform;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_hunter_ab_params_inject_fix")
/* loaded from: classes.dex */
public final class IMHunterABParamsInjectFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMHunterABParamsInjectFix$enable$2) new Function0<Boolean>() { // from class: com.aweme.im.platform.host.business.crossplatform.IMHunterABParamsInjectFix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = IMHunterABParamsInjectFix.LIZ;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_hunter_ab_params_inject_fix", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.cro1.IMHunterABParamsInjectFix$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy2 = IMHunterABParamsInjectFix.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
