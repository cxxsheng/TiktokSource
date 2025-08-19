package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelGridFilterPageFragment;

/* renamed from: X.10Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248610Cb extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ PadChannelGridFilterPageFragment LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        C10BA c10ba = this.LIZ.f11494t;
        if (c10ba != null && c10ba.getItemViewType(i) >= 10000) {
            return 1;
        }
        return this.LIZIZ;
    }

    public C19248610Cb(PadChannelGridFilterPageFragment padChannelGridFilterPageFragment, int i) {
        this.LIZ = padChannelGridFilterPageFragment;
        this.LIZIZ = i;
    }
}
