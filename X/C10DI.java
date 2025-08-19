package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelSecondPageFragment;

/* renamed from: X.10DI, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10DI extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ PadChannelSecondPageFragment LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        C10BA c10ba = this.LIZ.f11494t;
        if (c10ba != null && c10ba.getItemViewType(i) >= 100000) {
            return 1;
        }
        return this.LIZIZ;
    }

    public C10DI(PadChannelSecondPageFragment padChannelSecondPageFragment, int i) {
        this.LIZ = padChannelSecondPageFragment;
        this.LIZIZ = i;
    }
}
