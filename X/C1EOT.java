package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;

/* renamed from: X.1EOT, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EOT extends RecyclerView.OnScrollListener {
    public int a = -1;
    public long b = -1;
    public final LinkedHashMap<Long, Long> c = new LinkedHashMap<>();
    public final LinkedHashMap<Long, Long> d = new LinkedHashMap<>();
    public final LinkedHashMap<Long, Long> e = new LinkedHashMap<>();
    public final /* synthetic */ C1EOS f;

    public abstract int LLJJJJ(boolean z);

    public abstract void LLJJJJLIIL();

    public int[] LLJJJIL() {
        return new int[]{-1, -1};
    }

    public final Room LLJJJJJIL() {
        FeedItem feedItemLLLLLZIL = this.f.b.LLLLLZIL(this.a);
        if (feedItemLLLLLZIL != null && feedItemLLLLLZIL.type == 1) {
            return (Room) feedItemLLLLLZIL.item;
        }
        return null;
    }

    public void reset() {
        this.a = -1;
        this.b = -1L;
        ViewGroup viewGroup = this.f.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        this.f.LIZIZ();
    }

    public void LLJJIJIL(int[] iArr) {
        C1EOS c1eos = this.f;
        if (c1eos.h) {
            boolean z = c1eos.i;
        }
    }

    public C1EOT(C1EOS c1eos) {
        this.f = c1eos;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && this.f.h) {
            LLJJJJ(true);
            LLJJIJIL(LLJJJIL());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        ViewGroup viewGroup = this.f.d;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            return;
        }
        LLJJJJLIIL();
    }
}
