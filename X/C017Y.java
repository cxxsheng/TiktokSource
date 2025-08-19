package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

@ABKey("mall_industry_tab_config")
/* renamed from: X.017Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017Y {

    @Group(isDefault = true, value = "线上")
    public static final C01KR LIZ = new C01KR(4, 1800L);
    public static C01KR LIZIZ;

    public static C01KR LIZ() {
        if (LIZIZ == null) {
            try {
                LIZIZ = (C01KR) ABManager.getInstance().getValueSafely(true, "mall_industry_tab_config", 31744, C01KR.class, LIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal54", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
        C01KR c01kr = LIZIZ;
        if (c01kr == null) {
            return new C01KR(4, 1800L);
        }
        return c01kr;
    }
}
