package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ae1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188381Ae1 {
    public static DspPlaylist LIZ(String str, final boolean z) {
        if (Intrinsics.areEqual(str, "dsp_recommend")) {
            return new RecommendPlaylist();
        }
        if (Intrinsics.areEqual(str, "my_music")) {
            PlayMode playMode = PlayMode.LIST_LOOP;
            CollectionPlaylist collectionPlaylist = new CollectionPlaylist(0, playMode);
            Lazy lazy = MusicKVUtils.LIZ;
            collectionPlaylist.LJIILL(C2189431Afi.LJ(((Number) MusicKVUtils.LIZLLL("KEY_MODE", Integer.valueOf(playMode.ordinal()))).intValue()));
            return collectionPlaylist;
        }
        if (Intrinsics.areEqual(str, "collection_recommend")) {
            DspPlaylist dspPlaylist = new DspPlaylist() { // from class: X.1Adp
                public final String LJIIJ;
                public int LJIIJJI;
                public PlayMode LJIIL;
                public final C2189241AfP LJIILIIL;
                public final C2188251Ado LJIILJJIL;

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final DspDataLoader LJI() {
                    return this.LJIILJJIL;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final PlayMode LJIIIZ() {
                    return this.LJIIL;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final C2189241AfP LJIIJJI() {
                    return this.LJIILIIL;
                }

                @Override // X.InterfaceC2195061Aon
                public final int getCurrentIndex() {
                    return this.LJIIJJI;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
                public final String getId() {
                    return this.LJIIJ;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [X.1Ado] */
                {
                    PlayMode playMode2 = PlayMode.LIST_LOOP;
                    Intrinsics.checkNotNullParameter(playMode2, "playMode");
                    this.LJIIJ = "";
                    this.LJIIJJI = 0;
                    this.LJIIL = playMode2;
                    this.LJIILIIL = C2189241AfP.LJ;
                    this.LJIILJJIL = new DspDataLoader() { // from class: X.1Ado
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
                            LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                            Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                            return observableJust;
                        }
                    };
                }

                @Override // X.InterfaceC2195061Aon
                public final void LIZ(int i) {
                    this.LJIIJJI = i;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final void LJIILL(PlayMode playMode2) {
                    Intrinsics.checkNotNullParameter(playMode2, "<set-?>");
                    this.LJIIL = playMode2;
                }
            };
            Lazy lazy2 = MusicKVUtils.LIZ;
            dspPlaylist.LJIILL(C2189431Afi.LJ(((Number) MusicKVUtils.LIZLLL("KEY_MODE", Integer.valueOf(PlayMode.LIST_LOOP.ordinal()))).intValue()));
            return dspPlaylist;
        }
        if (Intrinsics.areEqual(str, "others_music")) {
            CollectionPlaylist collectionPlaylist2 = new CollectionPlaylist(z) { // from class: X.1Adv
                public final String LJIILL;
                public int LJIILLIIL;
                public PlayMode LJIIZILJ;
                public final boolean LJIJ;
                public final C2189241AfP LJIJI;

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final PlayMode LJIIIZ() {
                    return this.LJIIZILJ;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final C2189241AfP LJIIJJI() {
                    return this.LJIJI;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final boolean LJIIL() {
                    return this.LJIJ;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, X.InterfaceC2195061Aon
                public final int getCurrentIndex() {
                    return this.LJIILLIIL;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
                public final String getId() {
                    return this.LJIILL;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, X.InterfaceC2195061Aon
                public final void LIZ(int i) {
                    this.LJIILLIIL = i;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.CollectionPlaylist, com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
                public final void LJIILL(PlayMode playMode2) {
                    Intrinsics.checkNotNullParameter(playMode2, "<set-?>");
                    this.LJIIZILJ = playMode2;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    PlayMode playMode2 = PlayMode.LIST_LOOP;
                    Intrinsics.checkNotNullParameter(playMode2, "playMode");
                    super(0, playMode2);
                    this.LJIILL = "";
                    this.LJIILLIIL = 0;
                    this.LJIIZILJ = playMode2;
                    this.LJIJ = z;
                    this.LJIJI = C2189241AfP.LJFF;
                }
            };
            Lazy lazy3 = MusicKVUtils.LIZ;
            collectionPlaylist2.LJIILL(C2189431Afi.LJ(((Number) MusicKVUtils.LIZLLL("KEY_MODE", Integer.valueOf(PlayMode.LIST_LOOP.ordinal()))).intValue()));
            return collectionPlaylist2;
        }
        if (Intrinsics.areEqual(str, "song_list")) {
            SongListPlaylist songListPlaylist = new SongListPlaylist(0);
            Lazy lazy4 = MusicKVUtils.LIZ;
            songListPlaylist.LJIILL(C2189431Afi.LJ(((Number) MusicKVUtils.LIZLLL("KEY_MODE", Integer.valueOf(PlayMode.LIST_LOOP.ordinal()))).intValue()));
            return songListPlaylist;
        }
        if (Intrinsics.areEqual(str, C2189241AfP.LJIIJ.LIZ)) {
            return new LunaDailyMixPlaylist();
        }
        return null;
    }
}
