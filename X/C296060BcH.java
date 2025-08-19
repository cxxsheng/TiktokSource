package X;

import Y.AComparatorS10S0010000_6;
import Y.AComparatorS60S0000000_6;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296060BcH {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(AbstractC296050BcG abstractC296050BcG) {
        if (abstractC296050BcG instanceof C296030BcE) {
            return 0;
        }
        if (abstractC296050BcG instanceof C296080BcJ) {
            return 1;
        }
        if (abstractC296050BcG instanceof C296110BcM) {
            return 2;
        }
        if (abstractC296050BcG instanceof AbstractC296070BcI) {
            return 3;
        }
        if (abstractC296050BcG instanceof C296040BcF) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int LIZIZ(AbstractC296050BcG abstractC296050BcG) {
        if (abstractC296050BcG instanceof C296030BcE) {
            return 0;
        }
        if (abstractC296050BcG instanceof C296110BcM) {
            return 1;
        }
        if (abstractC296050BcG instanceof AbstractC296070BcI) {
            return 2;
        }
        if (abstractC296050BcG instanceof C296080BcJ) {
            return 3;
        }
        if (abstractC296050BcG instanceof C296040BcF) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int LIZJ(AbstractC296050BcG abstractC296050BcG) {
        if (abstractC296050BcG instanceof C296040BcF) {
            return 0;
        }
        if (abstractC296050BcG instanceof AbstractC296070BcI) {
            return 1;
        }
        if (abstractC296050BcG instanceof C296030BcE) {
            return 2;
        }
        if (abstractC296050BcG instanceof C296080BcJ) {
            return 3;
        }
        if (abstractC296050BcG instanceof C296110BcM) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static List LIZLLL(List providers, boolean z) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(providers, new AComparatorS10S0010000_6(z, 0)), 3), new AComparatorS60S0000000_6(2));
    }
}
