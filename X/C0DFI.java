package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.feed.adapter.IgnorePosPagerSnapHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import java.util.ArrayList;

/* renamed from: X.0DFI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFI {
    public RecyclerView LIZ;
    public ProductFeedViewModel LIZIZ;
    public boolean LIZJ = true;
    public final IgnorePosPagerSnapHelper LIZLLL = new IgnorePosPagerSnapHelper();
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZ(int i) {
        IgnorePosPagerSnapHelper ignorePosPagerSnapHelper = this.LIZLLL;
        ((ArrayList) ignorePosPagerSnapHelper.LIZ).clear();
        ((ArrayList) ignorePosPagerSnapHelper.LIZ).add(Integer.valueOf(i));
    }
}
