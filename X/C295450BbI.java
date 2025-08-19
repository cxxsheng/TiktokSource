package X;

import Y.AComparatorS10S0010000_6;
import Y.AComparatorS60S0000000_6;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295450BbI {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(AbstractC295400BbD abstractC295400BbD) {
        if (abstractC295400BbD instanceof C295420BbF) {
            return 0;
        }
        if (abstractC295400BbD instanceof C295440BbH) {
            return 1;
        }
        if (abstractC295400BbD instanceof C295460BbJ) {
            return 2;
        }
        if (abstractC295400BbD instanceof AbstractC295240Bax) {
            return 3;
        }
        if (abstractC295400BbD instanceof C295430BbG) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int LIZIZ(AbstractC295400BbD abstractC295400BbD) {
        if (abstractC295400BbD instanceof C295420BbF) {
            return 0;
        }
        if (abstractC295400BbD instanceof C295460BbJ) {
            return 1;
        }
        if (abstractC295400BbD instanceof AbstractC295240Bax) {
            return 2;
        }
        if (abstractC295400BbD instanceof C295440BbH) {
            return 3;
        }
        if (abstractC295400BbD instanceof C295430BbG) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int LIZJ(AbstractC295400BbD abstractC295400BbD) {
        if (abstractC295400BbD instanceof C295430BbG) {
            return 0;
        }
        if (abstractC295400BbD instanceof AbstractC295240Bax) {
            return 1;
        }
        if (abstractC295400BbD instanceof C295420BbF) {
            return 2;
        }
        if (abstractC295400BbD instanceof C295440BbH) {
            return 3;
        }
        if (abstractC295400BbD instanceof C295460BbJ) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static List LIZLLL(List providers, boolean z) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(providers, new AComparatorS10S0010000_6(z, 1)), 3), new AComparatorS60S0000000_6(3));
    }
}
