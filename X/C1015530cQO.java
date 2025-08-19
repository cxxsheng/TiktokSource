package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015530cQO {
    public static AbstractC1015550cQQ LIZ(int i, String value) {
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        if (i != 0) {
            if (i == 1 && (num = NumberOperationKt.toInt(value)) != null) {
                return new C1015520cQN(num.intValue());
            }
            return null;
        }
        return new C1015540cQP(value);
    }
}
