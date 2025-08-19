package X;

import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ake, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192491Ake extends DspPlaylist {
    public C2189241AfP LJIIJ = C2189241AfP.LJIIIIZZ;
    public final C2188371Ae0 LJIIJJI = new DspDataLoader() { // from class: X.1Ae0
        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            Observable<List<C2194581Ao1>> observableJust = Observable.just(this.LJ.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            InterfaceC2188361Adz interfaceC2188361Adz = this.LJ.LJI;
            if (interfaceC2188361Adz != null) {
                interfaceC2188361Adz.loadMore(new Object[0]);
            }
            Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
    };
    public PlayMode LJIIL = PlayMode.LIST_LOOP;
    public int LJIILIIL;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIILIIL = i;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIL = playMode;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.LIZIZ.size() - LJIILIIL(dataSource) <= 3) {
            return true;
        }
        return false;
    }

    public final void LJIJ(String id) {
        String id2;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<C2194581Ao1> it = LIZIZ().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                C2194581Ao1 next = it.next();
                if (next != null) {
                    id2 = next.getId();
                } else {
                    id2 = null;
                }
                if (Intrinsics.areEqual(id2, id)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        this.LJIILIIL = i;
    }

    public final void LJIIZILJ(MDLunaDataSource mDLunaDataSource) {
        String id;
        if (mDLunaDataSource != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            String str = mDLunaDataSource.LJFF;
            if (str != null) {
                if (!this.LJFF.contains(str)) {
                    this.LJFF.add(str);
                    LJII().add(mDLunaDataSource);
                    copyOnWriteArrayList.add(mDLunaDataSource);
                } else {
                    return;
                }
            }
            LJIILLIIL(mDLunaDataSource);
            if (!copyOnWriteArrayList.isEmpty()) {
                if (LJIIIZ() == PlayMode.SHUFFLE) {
                    if (LJIIIIZZ().LIZ == null) {
                        LIZ(0);
                        Object objRemove = copyOnWriteArrayList.remove(0);
                        Collections.shuffle(copyOnWriteArrayList);
                        copyOnWriteArrayList.add(0, objRemove);
                    } else {
                        Iterator<C2194581Ao1> it = this.LIZJ.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                String id2 = it.next().getId();
                                C2194581Ao1 c2194581Ao1 = LJIIIIZZ().LIZ;
                                if (c2194581Ao1 != null) {
                                    id = c2194581Ao1.getId();
                                } else {
                                    id = null;
                                }
                                if (Intrinsics.areEqual(id2, id)) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        LIZ(i);
                        copyOnWriteArrayList.addAll(new CopyOnWriteArrayList(this.LIZJ.subList(getCurrentIndex() + 1, this.LIZJ.size())));
                        Collections.shuffle(copyOnWriteArrayList);
                        copyOnWriteArrayList.addAll(0, new CopyOnWriteArrayList(this.LIZJ.subList(0, getCurrentIndex() + 1)));
                        this.LIZJ.clear();
                    }
                }
                this.LIZJ.addAll(copyOnWriteArrayList);
            }
        }
    }
}
