package X;

import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.scoreboard.ScoreboardMatchManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21089017Xx implements InterfaceC21087517Xi {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final PublishSubject<InterfaceC21087517Xi> LJFF;
    public boolean LJI;
    public final Map<Long, C21089217Xz> LJII;
    public final C21089217Xz LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public final /* synthetic */ ScoreboardMatchManager LJIIL;

    @Override // X.InterfaceC21087517Xi
    public final long LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC21087517Xi
    public final long LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC21087517Xi
    public final long LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC21087517Xi
    public final long getActualFinishTime() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC21087517Xi
    public final C21089217Xz getCreator() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC21087517Xi
    public final String getMiniAppId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21087517Xi
    public final long getRoomId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21087517Xi
    public final long getRoundId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21087517Xi
    public final long getStartTime() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21087517Xi
    public final boolean isFinished() {
        return this.LJI;
    }

    @Override // X.InterfaceC21087517Xi
    public final Collection<InterfaceC21087617Xj> getPlayers() {
        return ((LinkedHashMap) this.LJII).values();
    }

    @Override // X.InterfaceC21087517Xi
    public final Observable<InterfaceC21087517Xi> LIZJ() {
        PublishSubject<InterfaceC21087517Xi> publishSubject = this.LJFF;
        Completable completableIgnoreElements = this.LJIIL.g.ignoreElements();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElements, "ignoreElements(...)");
        return RxUtilKt.takeUntil(publishSubject, completableIgnoreElements);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Round(roundId = ");
        sb.append(this.LIZIZ);
        sb.append(", miniAppId = ");
        sb.append(this.LIZ);
        sb.append(", roomId = ");
        sb.append(this.LIZJ);
        sb.append(", startTime = ");
        sb.append(this.LIZLLL);
        sb.append(", isFinished = ");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish round ");
        sb.append(this.LIZIZ);
        sb.append(", resetTimeout = ");
        sb.append(j);
        sb.append(", actualFinishTime = ");
        sb.append(j2);
        C21223317um.LIZLLL("ScoreboardMatchManager", StringBuilderCache.release(sb));
        this.LJI = true;
        this.LJIIJJI = j;
        this.LJIIJ = j2;
        this.LJFF.onNext(this);
        this.LJFF.onComplete();
    }

    public C21089017Xx(ScoreboardMatchManager scoreboardMatchManager, String miniAppId, long j, long j2, long j3, long j4, long j5, List<? extends InterfaceC21087617Xj> players, long j6) {
        Object next;
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(players, "players");
        this.LJIIL = scoreboardMatchManager;
        this.LIZ = miniAppId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j5;
        PublishSubject<InterfaceC21087517Xi> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(players, 10)), 16));
        for (InterfaceC21087617Xj interfaceC21087617Xj : players) {
            Pair pair = TuplesKt.to(Long.valueOf(interfaceC21087617Xj.getRoomId()), new C21089217Xz(interfaceC21087617Xj.getRoomId(), interfaceC21087617Xj.getScore()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.LJII = linkedHashMap;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C21089217Xz) next).LIZ == j6) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LJIIIIZZ = (C21089217Xz) next;
        this.LJIIIZ = j4;
        C21075717Su.LIZIZ();
    }
}
