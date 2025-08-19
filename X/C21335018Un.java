package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.CommerceApi;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.impl.CommerceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdEntryPreCheckExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdJXExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21335018Un implements C18T0 {
    @Override // X.C18T0
    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
        Object objCreateFailure;
        CommerceApi commerceApiLIZ;
        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
        if (!((Boolean) SplashAdJXExperiment.LIZ.getValue()).booleanValue()) {
            Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CommerceApi.class, false);
            if (serviceFromMap != null) {
                commerceApiLIZ = (CommerceApi) serviceFromMap;
            } else {
                commerceApiLIZ = CommerceImpl.LIZ();
            }
            Intrinsics.checkNotNullExpressionValue(commerceApiLIZ, "getService(...)");
            commerceApiLIZ.getIntegration_control().LIZ.getClass();
        }
        if (((Boolean) SplashAdEntryPreCheckExperiment.LIZ.getValue()).booleanValue() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return new C21330518Su(6, "pad", "pad设备屏蔽开屏");
        }
        try {
            objCreateFailure = Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("awesome_splash_filter_enable", "com/bytedance/ies/ugc/aweme/commercialize/splash/ab/DisableSplashAdSettings", "ExpGroup1", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.dis32", "dis4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (((Boolean) objCreateFailure).booleanValue()) {
            return new C21330518Su(20001, "low_end", "filter 服务端过滤");
        }
        if (C1259390ili.LIZJ()) {
            return new C21330518Su(20002, "trace", "preCheck 测试开关");
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return new C21330518Su(0, "base_model", "preCheck 基本模式");
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return new C21330518Su(20003, "disagree_privacy", "preCheck 用户未同意隐私");
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return new C21330518Su(2, "teenager", "preCheck 未成年人模式");
        }
        return new C21330518Su();
    }
}
