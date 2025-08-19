package com.bytedance.android.live.soloktv.karaokestation.view;

import X.C0XF0;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C655920PhL;
import X.C849740XEz;
import X.InterfaceC655600Pgp;
import X.InterfaceC655620Pgr;
import X.InterfaceC655910PhK;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSongListItemViewHolder;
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
public final class SoloKtvSearchOuterCallback implements InterfaceC655620Pgr {
    public final Function0<Unit> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Map<Long, Boolean> LJFF;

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
    public final void Pe() {
        ((LinkedHashMap) this.LJFF).clear();
        this.LIZ.invoke();
    }

    @Override // X.InterfaceC655620Pgr
    public final InterfaceC655600Pgp Te() {
        SoloKtvOrderSongDataContext.e.getClass();
        return SoloKtvOrderSongDataContext.Companion.LIZJ();
    }

    @Override // X.InterfaceC655620Pgr
    public final C0XF0<MusicPanel, RecyclerView.ViewHolder> We() {
        return new C655920PhL(new InterfaceC655910PhK() { // from class: X.0PgU
            @Override // X.InterfaceC655910PhK
            public final void LJJJJI() {
            }

            @Override // X.InterfaceC655910PhK
            public final int LIZ() {
                return C1621630sBy.LJ(R.color.__res_0x7f06226d);
            }

            @Override // X.InterfaceC655910PhK
            public final String LJJJIL() {
                return (String) C668970Q5s.LLJJJIL.getValue(null, C668970Q5s.LIZ[144]);
            }

            @Override // X.InterfaceC655910PhK
            public final String LIZIZ() {
                InterfaceC655600Pgp interfaceC655600Pgp = (InterfaceC655600Pgp) this.LIZ.LIZLLL.getValue();
                if (interfaceC655600Pgp != null) {
                    return interfaceC655600Pgp.b41();
                }
                return null;
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJIZ(MusicPanel musicPanel) {
                InterfaceC270890Acm interfaceC270890Acm = (InterfaceC270890Acm) this.LIZ.LJ.getValue();
                if (interfaceC270890Acm != null) {
                    interfaceC270890Acm.LJJIZ(musicPanel);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJ(MusicPanel music, C655900PhJ favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.LIZ.LIZJ.getValue();
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.LJJIJIL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJI(MusicPanel music, C655900PhJ favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.LIZ.LIZJ.getValue();
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.LJJJJIZL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJJ(Context context, MusicPanel musicPanel, SoloKtvSongListItemViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.LIZ.LIZJ.getValue();
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.Di(context, musicPanel, viewHolder);
                }
            }
        });
    }

    @Override // X.InterfaceC655620Pgr
    public final Function1<C655670Pgw, Unit> Ve(DialogLoadingView dialogLoadingView) {
        return new ALambdaS488S0200000_15(this, dialogLoadingView, 50);
    }

    @Override // X.InterfaceC655620Pgr
    public final void Se(CommonSongListView commonSongListView) {
        ((LinkedHashMap) this.LJFF).clear();
        ((C655690Pgy) this.LIZIZ.getValue()).LIZIZ(commonSongListView, new SoloKtvSearchItemExposureListener(this.LJFF));
    }

    public SoloKtvSearchOuterCallback(Function0<Unit> exitSearchCallback) {
        Intrinsics.checkNotNullParameter(exitSearchCallback, "exitSearchCallback");
        this.LIZ = exitSearchCallback;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(111));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(109));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(110));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(108));
        this.LJFF = new LinkedHashMap();
    }
}
