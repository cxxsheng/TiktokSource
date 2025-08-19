package X;

import com.bytedance.android.sdk.bdticketguard.AttestationLocalException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Vop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813440Vop {
    public static final void LIZ(Function0 function0, boolean z) {
        if (z) {
            return;
        }
        Pair pair = (Pair) function0.invoke();
        throw new AttestationLocalException(((Number) pair.getFirst()).intValue(), (String) pair.getSecond(), null);
    }
}
