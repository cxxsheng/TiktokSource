package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DTM, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DTM extends AbstractC2258921DMx<MusicBuzModel> {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4698t = 0;
    public int k;
    public final InterfaceC2260511DTa l;

    /* renamed from: m, reason: collision with root package name */
    public final C08NG f4699m;
    public MusicEditMobParams n;
    public C1DU3 o;
    public RecyclerView p;
    public int q;
    public int r;
    public boolean s;

    public int LLLLLLLLLL(int i) {
        return i;
    }

    public final void LLLLLILLIL() {
        LLLLLLLLL(-1, false);
        this.q = -1;
        this.r = -1;
    }

    public final MusicBuzModel LLLLLJLJLL() {
        List<T> list = this.i;
        if (list != 0) {
            return (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, this.q);
        }
        return null;
    }

    public final void LLLLLJIL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i = this.r;
        if (i < 0) {
            return;
        }
        RecyclerView recyclerView = this.p;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) {
            MusicUIPackImageTextView musicUIPackImageTextView = ((C1DTD) viewHolderFindViewHolderForAdapterPosition).d;
            if (musicUIPackImageTextView != null) {
                musicUIPackImageTextView.LJI(false);
                return;
            }
            return;
        }
        notifyItemChanged(this.r);
    }

    public final MusicBuzModel LLLLLLJ(int i) {
        List<T> list = this.i;
        if (list != 0) {
            LLLLLLLLLL(i);
            return (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        MusicPlayingAnimationView musicPlayingAnimationView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C1DTD) && (musicPlayingAnimationView = ((C1DTD) holder).r) != null) {
            musicPlayingAnimationView.LIZIZ();
        }
    }

    public final int LLLLLL(String str) {
        List<T> list = this.i;
        if (list != 0) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((MusicBuzModel) it.next()).getMusic().getMid(), str)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final void LLLLLLLLL(int i, boolean z) {
        int i2 = this.q;
        this.q = i;
        if (i2 >= 0 && i2 < getItemCount()) {
            notifyItemChanged(i2);
        }
        int itemCount = getItemCount();
        int i3 = this.q;
        if (i3 >= 0 && i3 < itemCount) {
            notifyItemChanged(i3);
        }
    }

    public final void LLLLLLL(int i, boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MusicUIPackImageTextView musicUIPackImageTextView;
        LLLLLJIL();
        this.r = i;
        if (z && i >= 0) {
            RecyclerView recyclerView = this.p;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) && (musicUIPackImageTextView = ((C1DTD) viewHolderFindViewHolderForAdapterPosition).d) != null) {
                musicUIPackImageTextView.LJI(true);
            }
        }
    }

    public C1DTM(int i, int i2, InterfaceC2260511DTa musicPanelListConfig, C08NG itemClickListener) {
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.k = i;
        this.l = musicPanelListConfig;
        this.f4699m = itemClickListener;
        this.n = new MusicEditMobParams.Builder().LIZ();
        this.q = -1;
        this.r = -1;
        this.s = true;
    }
}
