package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.child.page.PadChildrenGridTabFragment;

/* renamed from: X.10DO, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10DO extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ PadChildrenGridTabFragment LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        C10BA c10ba = this.LIZ.f11494t;
        if (c10ba != null && c10ba.getItemViewType(i) >= 100000) {
            return 1;
        }
        return this.LIZIZ;
    }

    public C10DO(PadChildrenGridTabFragment padChildrenGridTabFragment, int i) {
        this.LIZ = padChildrenGridTabFragment;
        this.LIZIZ = i;
    }
}
