package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.view.ListEdge;
import com.bytedance.locallife.dito.view.NestedJudgmentEdge;
import java.util.List;

/* renamed from: X.16WQ, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16WQ {
    boolean LIZLLL();

    boolean LJFF();

    boolean LJI();

    boolean LJIIJ();

    boolean LJIILIIL();

    NestedJudgmentEdge LJIILJJIL();

    RecyclerView LJIILL(View view);

    List<C16WO> LJIIZILJ();

    void LJIJ();

    void LJJI(RecyclerView recyclerView, ListEdge listEdge, int i);

    View getNestedContainerView();

    View getNestedScrollTarget();

    String getNodeTagWhenNestedScroll();
}
