package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.utils.RecentMusicHelper;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DTJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DTJ extends C1DTM {
    public final RecentMusicHelper u;
    public final Map<String, Boolean> v;

    @Override // X.AbstractC2258921DMx, X.C1D2B
    public final int getBasicItemCount() {
        if (C2381809Ev.LIZ(this.i)) {
            int i = C2260721DTv.a;
            return 9;
        }
        return super.getBasicItemCount();
    }

    @Override // X.C1D2B
    public final int getBasicItemViewType(int i) {
        if (C2381809Ev.LIZ(this.i)) {
            return 1;
        }
        return 2;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<T> list;
        MusicBuzModel musicBuzModel;
        Music music;
        String mid;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1DTD) {
            int adapterPosition = holder.getAdapterPosition();
            Collection collection = this.i;
            if (collection != null && !collection.isEmpty() && (list = this.i) != 0 && (musicBuzModel = (MusicBuzModel) list.get(adapterPosition)) != null && (music = musicBuzModel.getMusic()) != null && (mid = music.getMid()) != null) {
                if (((LinkedHashMap) this.v).get(mid) == null || Intrinsics.areEqual(((LinkedHashMap) this.v).get(mid), Boolean.FALSE)) {
                    this.v.put(mid, Boolean.TRUE);
                    C1DSB.LJIIIIZZ(this.n, mid, this.u.LIZIZ(mid), "recent", adapterPosition + 1, null, null, null);
                    C1DU3 c1du3 = this.o;
                    if (c1du3 != null) {
                        this.u.LIZIZ(mid);
                        c1du3.LLILLJJLI("recent");
                    }
                }
            }
        }
    }

    @Override // X.C1D2B
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MusicBuzModel musicBuzModel;
        boolean z;
        if (viewHolder instanceof C1DTD) {
            List<T> list = this.i;
            AbstractC1390720mBX abstractC1390720mBX = null;
            if (list != 0) {
                musicBuzModel = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                musicBuzModel = null;
            }
            C1DTD c1dtd = (C1DTD) viewHolder;
            int i2 = this.q;
            boolean z2 = true;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            int i3 = this.k;
            int i4 = this.r;
            if (i2 == i4 || i4 != i) {
                z2 = false;
            }
            boolean z3 = this.s;
            Object objLJ = this.l.LJ();
            if (objLJ instanceof AbstractC1390720mBX) {
                abstractC1390720mBX = (AbstractC1390720mBX) objLJ;
            }
            c1dtd.h2(musicBuzModel, z, i3, z2, z3, null, false, abstractC1390720mBX);
        }
    }

    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        Context context = null;
        if (i == 1) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            return new C2260721DTv(C2260671DTq.LIZ(layoutInflaterFrom, viewGroup));
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
        return new C1DTD(C1DT1.LIZ(layoutInflaterFrom2, viewGroup), this.l, this.f4699m, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DTJ(RecentMusicHelper recentMusicManager, int i, int i2, InterfaceC2260511DTa musicPanelListConfig, C08NG itemClickListener) {
        super(i, i2, musicPanelListConfig, itemClickListener);
        Intrinsics.checkNotNullParameter(recentMusicManager, "recentMusicManager");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.u = recentMusicManager;
        this.v = new LinkedHashMap();
    }
}
