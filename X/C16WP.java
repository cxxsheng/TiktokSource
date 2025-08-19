package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.view.ListEdge;
import com.bytedance.ies.ugc.aweme.dito.view.NestedJudgmentEdge;
import java.util.List;

/* renamed from: X.16WP, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16WP {
    boolean LIZLLL();

    boolean LJFF();

    boolean LJI();

    boolean LJIIJ();

    boolean LJIILIIL();

    NestedJudgmentEdge LJIILJJIL();

    RecyclerView LJIILL(View view);

    List<C16WN> LJIIZILJ();

    void LJIJ();

    void LJJIIJZLJL(RecyclerView recyclerView, ListEdge listEdge, int i);

    View getNestedContainerView();

    View getNestedScrollTarget();

    String getNodeTagWhenNestedScroll();
}
