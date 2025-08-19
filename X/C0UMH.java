package X;

import com.ss.android.ugc.aweme.pizza_impl.data.InternalFetchType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UMH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UMH {
    public static final C0UMM LIZ(InternalFetchType internalFetchType, final String msg) {
        Intrinsics.checkNotNullParameter(internalFetchType, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = C0UMG.LIZ[internalFetchType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new C0UMM(msg) { // from class: X.0UMK
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("get_strategies", msg);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                    };
                }
                throw new NoWhenBranchMatchedException();
            }
            return new C0UMM(msg) { // from class: X.0UMI
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("get_component", msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }
            };
        }
        return new C0UMM(msg) { // from class: X.0UMJ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("get_components", msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        };
    }
}
