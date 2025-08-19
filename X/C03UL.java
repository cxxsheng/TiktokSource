package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.GrouponAtmosphereExpression;
import com.ss.ugc.aweme.GrouponPriceInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UL {
    public static final GrouponAtmosphereExpression LIZ(GrouponPriceInfo grouponPriceInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(grouponPriceInfo, "<this>");
        if (grouponPriceInfo.isGet()) {
            return grouponPriceInfo.getAtmosphereExpressionR();
        }
        String atmosphereExpressionS = grouponPriceInfo.getAtmosphereExpressionS();
        if (atmosphereExpressionS != null) {
            try {
                grouponPriceInfo.setAtmosphereExpressionR((GrouponAtmosphereExpression) GsonUtil.fromJson(atmosphereExpressionS, GrouponAtmosphereExpression.class));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.str14.gro12", "gatmexp8", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                new StringBuilder();
                CrashlyticsWrapper.log(6, "GrouponPriceInfo", O.C(grouponPriceInfo.getAtmosphereExpressionS(), " : ", thM1869exceptionOrNullimpl.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        grouponPriceInfo.setGet(true);
        return grouponPriceInfo.getAtmosphereExpressionR();
    }
}
