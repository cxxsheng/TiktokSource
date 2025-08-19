package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallIndustryMultiTabConfigModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

@ABKey("mall_industry_multi_tab_config")
/* renamed from: X.017a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3231017a {

    @Group(isDefault = true, value = "线上")
    public static final MallIndustryMultiTabConfigModel LIZ = new MallIndustryMultiTabConfigModel(300, 300, true, false, 10);
    public static MallIndustryMultiTabConfigModel LIZIZ;

    public static MallIndustryMultiTabConfigModel LIZ() {
        if (LIZIZ == null) {
            try {
                LIZIZ = (MallIndustryMultiTabConfigModel) ABManager.getInstance().getValueSafely(true, "mall_industry_multi_tab_config", 31744, MallIndustryMultiTabConfigModel.class, LIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.MallIndustryMultiTabConfig", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
        MallIndustryMultiTabConfigModel mallIndustryMultiTabConfigModel = LIZIZ;
        if (mallIndustryMultiTabConfigModel == null) {
            return new MallIndustryMultiTabConfigModel(300L, 300L, true, false, 10);
        }
        return mallIndustryMultiTabConfigModel;
    }
}
