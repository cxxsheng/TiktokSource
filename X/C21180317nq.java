package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21180317nq implements InterfaceC21180817nv {
    public final InterfaceC21180817nv LIZ;
    public final C21075617St LIZIZ;
    public final Function1<C21190417pT, Boolean> LIZJ;
    public C21075617St LIZLLL;

    @Override // X.InterfaceC21180817nv
    public final AbstractC21185717oi LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC21180817nv
    public final Long LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC21180817nv
    public final Observable LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC21180817nv
    public final Observable<Long> LIZ(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!this.LIZJ.invoke(request).booleanValue()) {
            Observable<Long> observableDoOnComplete = this.LIZ.LIZ(request).doOnComplete(new AActionS602S0100000_43(this, 28));
            Intrinsics.checkNotNullExpressionValue(observableDoOnComplete, "doOnComplete(...)");
            return observableDoOnComplete;
        }
        C21075617St c21075617StLIZIZ = C21075717Su.LIZIZ();
        C21075617St c21075617St = (C21075617St) RangesKt___RangesKt.coerceAtLeast(c21075617StLIZIZ.LIZJ(this.LIZLLL), C21075617St.g);
        if (c21075617St.compareTo(this.LIZIZ) < 0) {
            Long lLIZJ = this.LIZ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateBalance hit cache, reason = ");
            sb.append(request.LIZ);
            sb.append(", timeSinceLastUpdate = ");
            sb.append(c21075617St);
            sb.append(", ttl = ");
            sb.append(this.LIZIZ);
            C21223317um.LIZLLL("Incentive/CachingBalanceProvider", StringBuilderCache.release(sb));
            if (lLIZJ != null) {
                Observable<Long> observableJust = Observable.just(lLIZJ);
                Intrinsics.checkNotNull(observableJust);
                return observableJust;
            }
            Observable<Long> observableEmpty = Observable.empty();
            Intrinsics.checkNotNull(observableEmpty);
            return observableEmpty;
        }
        this.LIZLLL = c21075617StLIZIZ;
        Observable<Long> observableDoOnComplete2 = this.LIZ.LIZ(request).doOnComplete(new AActionS602S0100000_43(this, 29));
        Intrinsics.checkNotNullExpressionValue(observableDoOnComplete2, "doOnComplete(...)");
        return observableDoOnComplete2;
    }

    public C21180317nq(C21075617St ttl, AObjectS332S0100000_43 isCacheable) {
        C21189417pJ downstream = C21189417pJ.LIZ;
        Intrinsics.checkNotNullParameter(downstream, "downstream");
        Intrinsics.checkNotNullParameter(ttl, "ttl");
        Intrinsics.checkNotNullParameter(isCacheable, "isCacheable");
        this.LIZ = downstream;
        this.LIZIZ = ttl;
        this.LIZJ = isCacheable;
        this.LIZLLL = C21075617St.g;
    }
}
