package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.degrade.experiment.BizDegradeConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.jvm.JvmStatic;

@ABKey("biz_degrade_exp")
/* renamed from: X.0jfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294060jfd {
    public static final C1294060jfd LIZ = new C1294060jfd();

    @Group(isDefault = true)
    public static final BizDegradeConfig LIZIZ = new BizDegradeConfig();

    @JvmStatic
    public static final BizDegradeConfig LIZ() {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        BizDegradeConfig bizDegradeConfig = LIZIZ;
        BizDegradeConfig bizDegradeConfig2 = (BizDegradeConfig) iABParcelWrapperServiceLIZ.LIZ(C1294060jfd.class, BizDegradeConfig.class, bizDegradeConfig, false);
        if (bizDegradeConfig2 == null && (bizDegradeConfig2 = (BizDegradeConfig) ABManager.getInstance().getValueSafely(true, "biz_degrade_exp", 31744, BizDegradeConfig.class, bizDegradeConfig)) == null) {
            return bizDegradeConfig;
        }
        return bizDegradeConfig2;
    }
}
