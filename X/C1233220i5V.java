package X;

import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233220i5V {
    public static final void LIZ(String key, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!BizDegradeStrategy.LIZ(key)) {
            block.invoke();
        }
    }

    public static final void LIZIZ(String key, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        long jLIZ = C2065907wM.LIZ(key);
        if (jLIZ > 0) {
            BizDegradeStrategy.LIZIZ(jLIZ, key, block);
        } else {
            BizDegradeStrategy.LIZJ(key, block);
        }
    }
}
