package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699340uDJ implements AppBarLayout.OnOffsetChangedListener {
    public final /* synthetic */ C1699310uDG a;

    public C1699340uDJ(C1699310uDG c1699310uDG) {
        this.a = c1699310uDG;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        float top;
        RecyclerView recyclerViewJV;
        MixStruct mixStructZk1;
        MixStatusStruct mixStatusStruct;
        Boolean bool;
        C1699310uDG c1699310uDG = this.a;
        if (i == c1699310uDG.LJJJJJ) {
            return;
        }
        if (i == 0 && (bool = c1699310uDG.LJJJJJL) != null) {
            Intrinsics.checkNotNull(bool);
            c1699310uDG.LIZ(bool.booleanValue());
        }
        C1699310uDG c1699310uDG2 = this.a;
        c1699310uDG2.LJJJJJ = i;
        ViewGroup viewGroup = c1699310uDG2.LJJIIJZLJL;
        int height = c1699310uDG2.LJIIJJI.getHeight();
        if (height > 0 && c1699310uDG2.LJIIJJI.getTop() < (-c1699310uDG2.LJJJJJ)) {
            if (c1699310uDG2.LJIIJJI.getBottom() <= (-c1699310uDG2.LJJJJJ)) {
                top = 1.0f;
            } else {
                top = (r1 - c1699310uDG2.LJIIJJI.getTop()) / height;
            }
        } else {
            top = 0.0f;
        }
        viewGroup.setAlpha(top);
        C1699310uDG c1699310uDG3 = this.a;
        if (c1699310uDG3.LJJJI.getVisibility() != 8) {
            C1699210uD6 c1699210uD6H2 = c1699310uDG3.LJ.H2();
            int iLIZIZ = 0;
            if (c1699210uD6H2 != null && (mixStructZk1 = c1699210uD6H2.Zk1()) != null && (mixStatusStruct = mixStructZk1.status) != null && mixStatusStruct.isCollected() == 1 && c1699310uDG3.LJJIJIL.getVisibility() == 8 && C1214150hak.LIZ(c1699310uDG3.LJJJI) == (-c1699310uDG3.LIZIZ())) {
                return;
            }
            int height2 = c1699310uDG3.LJJJ.getHeight();
            if (height2 > 0 && c1699310uDG3.LJJIZ.getTop() < (-c1699310uDG3.LJJJJJ)) {
                iLIZIZ = c1699310uDG3.LJJIZ.getBottom() <= (-c1699310uDG3.LJJJJJ) ? c1699310uDG3.LIZIZ() : (int) (((r1 - c1699310uDG3.LJJIZ.getTop()) / height2) * c1699310uDG3.LIZIZ());
            }
            CompilationListFragment compilationListFragment = c1699310uDG3.LIZLLL;
            if (compilationListFragment != null && (recyclerViewJV = compilationListFragment.JV()) != null) {
                recyclerViewJV.setPadding(recyclerViewJV.getPaddingLeft(), recyclerViewJV.getPaddingTop(), recyclerViewJV.getPaddingRight(), iLIZIZ);
            }
            C1214150hak.LJFF(c1699310uDG3.LJJJI, (-c1699310uDG3.LIZIZ()) + iLIZIZ);
        }
    }
}
