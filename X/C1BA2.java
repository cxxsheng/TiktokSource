package X;

import com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy;
import com.ss.android.ugc.aweme.c2page.common.exp.C2CardCommonRule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BA2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BA2 {
    public static C1BA0 LIZIZ() {
        return new C1BA0(C2CoverStrategy.DEFAULT, 1.3333334f, 0.75f);
    }

    public static C1BA0 LIZ(C1BA0 c1ba0) {
        C2CardCommonRule c2CardCommonRule;
        Intrinsics.checkNotNullParameter(c1ba0, "default");
        int i = C149800az.LIZ;
        if (i == 1) {
            c2CardCommonRule = C2CardCommonRule.Max43Limit;
        } else if (i == 2) {
            c2CardCommonRule = C2CardCommonRule.Max43Adaption;
        } else {
            c2CardCommonRule = C2CardCommonRule.Default;
        }
        if (c2CardCommonRule == C2CardCommonRule.Max43Limit) {
            return LIZIZ();
        }
        if (c2CardCommonRule == C2CardCommonRule.Max43Adaption) {
            return new C1BA0(C2CoverStrategy.ADAPTION, 1.3333334f, 0.75f);
        }
        return c1ba0;
    }
}
