package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateTriggerType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974460bM9 {
    public static AbstractC974560bMJ LIZ(PrecreateTriggerType precreateTriggerType, C781840Uex c781840Uex) {
        Intrinsics.checkNotNullParameter(precreateTriggerType, "precreateTriggerType");
        int i = C974420bM5.LIZ[precreateTriggerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new C974510bME(c781840Uex);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new C974520bMF(c781840Uex);
        }
        return new C974530bMG(c781840Uex);
    }
}
