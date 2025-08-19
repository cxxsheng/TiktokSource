package X;

import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;

/* renamed from: X.0kfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332570kfk extends RecyclerView.OnScrollListener {
    public int a;
    public int b;
    public final int[] c = new int[2];
    public final int d = ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop();
    public C1332580kfl e;

    public final boolean LLJJIJIL(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() != 1) {
                return false;
            }
            return true;
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || ((StaggeredGridLayoutManager) layoutManager).getOrientation() != 1) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            LLJJJIL(recyclerView, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(androidx.recyclerview.widget.RecyclerView r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1332570kfk.LLJJJIL(androidx.recyclerview.widget.RecyclerView, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int scrollState = recyclerView.getScrollState();
        if (this.e == null) {
            this.e = new C1332580kfl();
        }
        if (scrollState == 0) {
            C1332580kfl c1332580kfl = this.e;
            if (c1332580kfl.LIZ != scrollState || c1332580kfl.LIZIZ != i || c1332580kfl.LIZJ != i2) {
                c1332580kfl.LIZ = scrollState;
                c1332580kfl.LIZIZ = i;
                c1332580kfl.LIZJ = i2;
                if (DynamicCoverSettings.shouldUseDynamicCover(AppContextManager.INSTANCE.getApplicationContext())) {
                    if (LLJJIJIL(recyclerView)) {
                        i = i2;
                    }
                    if (Math.abs(i) <= this.d) {
                        LLJJJIL(recyclerView, false);
                    }
                }
            }
        }
    }
}
