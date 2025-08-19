package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab;

import X.C0XF0;
import X.C270690AcS;
import X.C655290PgK;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C849740XEz;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC655620Pgr;
import X.InterfaceC655990PhS;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.SongListItemViewHolder;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class WantListenSearchOuterCallback implements InterfaceC655620Pgr {
    public final InterfaceC655600Pgp LIZ;
    public final InterfaceC271390Ada LIZIZ;
    public final InterfaceC655010Pfs LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Map<Long, Boolean> LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC655620Pgr
    public final void A8() {
    }

    @Override // X.InterfaceC655620Pgr
    public final String Qe() {
        return null;
    }

    @Override // X.InterfaceC655620Pgr
    public final Function1<C849740XEz, Unit> Re() {
        return null;
    }

    @Override // X.InterfaceC655620Pgr
    public final void U4() {
    }

    @Override // X.InterfaceC655620Pgr
    public final boolean Ue() {
        return true;
    }

    @Override // X.InterfaceC655620Pgr
    public final InterfaceC655600Pgp Te() {
        return this.LIZ;
    }

    @Override // X.InterfaceC655620Pgr
    public final void Pe() {
        ((LinkedHashMap) this.LJ).clear();
        this.LIZLLL.invoke();
    }

    @Override // X.InterfaceC655620Pgr
    public final C0XF0<MusicPanel, RecyclerView.ViewHolder> We() {
        final InterfaceC655600Pgp interfaceC655600Pgp = this.LIZ;
        final InterfaceC271390Ada interfaceC271390Ada = this.LIZIZ;
        final InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        return new C655290PgK(new InterfaceC655990PhS(interfaceC655600Pgp, interfaceC271390Ada, interfaceC655010Pfs) { // from class: X.0PgG
            public final InterfaceC655600Pgp LIZ;
            public final InterfaceC271390Ada LIZIZ;
            public final InterfaceC655010Pfs LIZJ;

            @Override // X.InterfaceC655990PhS
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJFF(Context context, MusicPanel musicPanel, SongListItemViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC655990PhS
            public final int LIZ() {
                return C1621630sBy.LJ(R.color.__res_0x7f06226d);
            }

            @Override // X.InterfaceC655990PhS
            public final String LJ() {
                return C1621630sBy.LJJIII(R.string.__res_0x7f119f37);
            }

            @Override // X.InterfaceC655990PhS
            public final String LIZIZ() {
                InterfaceC655600Pgp interfaceC655600Pgp2 = this.LIZ;
                if (interfaceC655600Pgp2 != null) {
                    return interfaceC655600Pgp2.b41();
                }
                return null;
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LIZLLL() {
                MutableLiveData<C271010Acy> mutableLiveDataFe1;
                C271010Acy value;
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                    return Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJIZ(MusicPanel musicPanel) {
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.LJJIZ(musicPanel);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJI(MusicPanel musicPanel) {
                long jLJIILIIL;
                boolean zLJFF;
                KtvMusic music;
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    jLJIILIIL = music.LJIILIIL();
                } else {
                    jLJIILIIL = 0;
                }
                InterfaceC269870Ab8 interfaceC269870Ab8 = C269880Ab9.LIZ;
                if (interfaceC269870Ab8 != null) {
                    zLJFF = interfaceC269870Ab8.LJFF(jLJIILIIL);
                } else {
                    zLJFF = false;
                }
                return !zLJFF;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJIJIL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZIZ;
                if (interfaceC271390Ada2 != null) {
                    interfaceC271390Ada2.LJJIJIL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJJJIZL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZIZ;
                if (interfaceC271390Ada2 != null) {
                    interfaceC271390Ada2.LJJJJIZL(music, favoriteCallback);
                }
            }

            {
                this.LIZ = interfaceC655600Pgp;
                this.LIZIZ = interfaceC271390Ada;
                this.LIZJ = interfaceC655010Pfs;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJIIIIZZ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.hl0(context, musicPanel, viewHolder);
                }
            }
        });
    }

    @Override // X.InterfaceC655620Pgr
    public final Function1<C655670Pgw, Unit> Ve(DialogLoadingView dialogLoadingView) {
        return new ALambdaS488S0200000_15(this, dialogLoadingView, 76);
    }

    @Override // X.InterfaceC655620Pgr
    public final void Se(CommonSongListView commonSongListView) {
        ((LinkedHashMap) this.LJ).clear();
        ((C655690Pgy) this.LJFF.getValue()).LIZIZ(commonSongListView, new C270690AcS(this.LJ, FirstLevelTab.WantListenTab, this.LIZ, this.LIZJ));
    }

    public WantListenSearchOuterCallback(InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, Function0<Unit> exitSearchCallback) {
        Intrinsics.checkNotNullParameter(exitSearchCallback, "exitSearchCallback");
        this.LIZ = interfaceC655600Pgp;
        this.LIZIZ = interfaceC271390Ada;
        this.LIZJ = interfaceC655010Pfs;
        this.LIZLLL = exitSearchCallback;
        this.LJ = new LinkedHashMap();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(156));
    }
}
