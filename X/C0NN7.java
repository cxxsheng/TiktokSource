package X;

import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NN7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NN7 extends AbstractC596810NMe {
    public final List<C0NN9> LIZ = new ArrayList();
    public final C0NN8 LIZIZ = new C0NNG() { // from class: X.0NN8
        @Override // X.C0NNG, X.C0NNF
        public final void LIZ(C0NN9 playable) {
            C0NN9 c0nn9;
            Intrinsics.checkNotNullParameter(playable, "playable");
            super.LIZ(playable);
            C0NN7 c0nn7 = this.LIZ;
            int i = 0;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new PlayAbleType[]{PlayAbleType.MAIN_IMAGE, PlayAbleType.VIDEO});
            Iterator it = ((ArrayList) c0nn7.LIZ).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), playable)) {
                    if (i == -1) {
                        return;
                    }
                    do {
                        i++;
                        if (i >= ((ArrayList) c0nn7.LIZ).size()) {
                            return;
                        } else {
                            c0nn9 = (C0NN9) ((ArrayList) c0nn7.LIZ).get(i);
                        }
                    } while (!listListOf.contains(c0nn9.LJLJJLL()));
                    c0nn9.LIZLLL();
                    return;
                }
                i++;
            }
        }
    };
    public final Map<PlayAbleType, Integer> LIZJ;
    public final Map<PlayAbleType, Integer> LIZLLL;

    @Override // X.AbstractC596810NMe
    public final void LIZLLL() {
    }

    @Override // X.AbstractC596810NMe
    public final void LIZJ() {
        LJFF();
    }

    @Override // X.AbstractC596810NMe
    public final List<C0NN9> LIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZ);
    }

    @Override // X.AbstractC596810NMe
    public final void LIZIZ() {
        Iterator<C0NN9> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().pausePlay();
        }
    }

    @Override // X.AbstractC596810NMe
    public final void LJFF() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C0NN9 c0nn9 = (C0NN9) it.next();
            c0nn9.stopPlay();
            c0nn9.U1(null);
        }
        ((ArrayList) this.LIZ).clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NN8] */
    public C0NN7() {
        PlayAbleType playAbleType = PlayAbleType.SELL_POINT;
        Integer numValueOf = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
        this.LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(PlayAbleType.VIDEO, 1), TuplesKt.to(PlayAbleType.MAIN_IMAGE, 1), TuplesKt.to(playAbleType, numValueOf), TuplesKt.to(PlayAbleType.OTHER, numValueOf));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PlayAbleType playAbleType2 : PlayAbleType.values()) {
            linkedHashMap.put(playAbleType2, 0);
        }
        this.LIZLLL = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC596810NMe
    public final void LJ(List<? extends C0NN9> playableList, List<? extends C0NN9> excludedPlayableList) {
        Intrinsics.checkNotNullParameter(playableList, "playableList");
        Intrinsics.checkNotNullParameter(excludedPlayableList, "excludedPlayableList");
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZ).addAll(playableList);
        Iterator it = ((LinkedHashMap) this.LIZLLL).keySet().iterator();
        while (it.hasNext()) {
            this.LIZLLL.put(it.next(), 0);
        }
        for (C0NN9 c0nn9 : excludedPlayableList) {
            if (c0nn9.isPlaying()) {
                this.LIZLLL.put(c0nn9.LJLJJLL(), Integer.valueOf(C337620D5h.LJI((Integer) ((LinkedHashMap) this.LIZLLL).get(c0nn9.LJLJJLL())) + 1));
            }
        }
        Iterator<T> it2 = excludedPlayableList.iterator();
        while (it2.hasNext()) {
            ((C0NN9) it2.next()).U1(this.LIZIZ);
        }
        for (C0NN9 c0nn92 : playableList) {
            c0nn92.U1(this.LIZIZ);
            if (!excludedPlayableList.contains(c0nn92) && !c0nn92.isPlaying()) {
                PlayAbleType playAbleTypeLJLJJLL = c0nn92.LJLJJLL();
                int iLJI = C337620D5h.LJI(this.LIZJ.get(playAbleTypeLJLJJLL));
                if (C337620D5h.LJI((Integer) ((LinkedHashMap) this.LIZLLL).get(playAbleTypeLJLJJLL)) < iLJI) {
                    this.LIZLLL.put(playAbleTypeLJLJJLL, Integer.valueOf(iLJI + 1));
                    c0nn92.LIZLLL();
                }
            }
        }
    }
}
