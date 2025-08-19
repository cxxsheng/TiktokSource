package X;

import android.os.SystemClock;
import com.bytedance.android.live.browser.schema.core.RedirectRuleCreator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F50, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F50 {
    public static C2305221F4z LIZIZ(C1C0R ruleSpec, C2305161F4t strategyRegister) {
        Intrinsics.checkNotNullParameter(ruleSpec, "ruleSpec");
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        return new C2305221F4z(ruleSpec, new C1F51(SystemClock.uptimeMillis(), ruleSpec.LIZ(), TimeUnit.SECONDS), new C2305141F4r(new RedirectRuleCreator(ruleSpec, strategyRegister)));
    }

    public static C2305221F4z LIZ(C1C0R ruleSpec, C2305161F4t strategyRegister, long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(ruleSpec, "ruleSpec");
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        return new C2305221F4z(ruleSpec, new C1F51(SystemClock.uptimeMillis(), j, timeUnit), new C2305141F4r(new RedirectRuleCreator(ruleSpec, strategyRegister)));
    }
}
