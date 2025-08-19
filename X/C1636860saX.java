package X;

import Y.AActionS592S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0saX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636860saX implements C07VH {
    public final InterfaceC1642330sjM a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0sPz] */
    public final C1630320sPz LIZ() {
        C21078917Ua c21078917Ua = new C21078917Ua("VoteApiClient", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentVote ");
        sb.append("enter_room");
        c21078917Ua.LIZ(StringBuilderCache.release(sb));
        C1635690sYe c1635690sYe = C1635690sYe.LIZ;
        long id = this.a.k6().getId();
        c1635690sYe.getClass();
        Observable observableFlatMap = C1635690sYe.LIZ(id, "enter_room").flatMap(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(37), 5));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        Maybe maybeDoOnComplete = RxUtilKt.LJ(observableFlatMap).firstElement().doOnComplete(new AActionS592S0100000_32(c21078917Ua, 44));
        AFLambdaS390S0000000_32.get$arr$(38);
        C1636870saY c1636870saY = new C1636870saY(c21078917Ua);
        maybeDoOnComplete.getClass();
        ObjectHelper.requireNonNull(c1636870saY, "onEvent is null");
        return new AbstractC1629590sOo<T, T>(maybeDoOnComplete, c1636870saY) { // from class: X.0sPz
            public final BiConsumer<? super T, ? super Throwable> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.LIZLLL(new C1630330sQ0(interfaceC1629370sOS, this.b));
            }

            {
                this.b = c1636870saY;
            }
        };
    }

    public final Single LIZIZ() {
        C21078917Ua c21078917Ua = new C21078917Ua("VoteApiClient", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentVoteType ");
        sb.append("click");
        c21078917Ua.LIZ(StringBuilderCache.release(sb));
        C1635690sYe c1635690sYe = C1635690sYe.LIZ;
        long id = this.a.k6().getId();
        c1635690sYe.getClass();
        Observable map = C1635690sYe.LIZ(id, "click").map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(39), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Single singleSingleOrError = RxUtilKt.LJ(map).singleOrError();
        AFLambdaS390S0000000_32.get$arr$(36);
        Single singleDoOnEvent = singleSingleOrError.doOnEvent(new C1636870saY(c21078917Ua));
        Intrinsics.checkNotNullExpressionValue(singleDoOnEvent, "doOnEvent(...)");
        return singleDoOnEvent;
    }

    public C1636860saX(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
    }
}
