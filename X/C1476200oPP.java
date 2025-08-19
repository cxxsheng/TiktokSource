package X;

import Y.AActionS591S0100000_30;
import io.reactivex.Completable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476200oPP {
    public static final Completable LIZ(Completable completable, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(completable, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Completable completableMergeArray = Completable.mergeArray(completable, Completable.complete().doOnComplete(new AActionS591S0100000_30((Function0) action, 28)));
        Intrinsics.checkNotNullExpressionValue(completableMergeArray, "mergeArray(...)");
        return completableMergeArray;
    }
}
