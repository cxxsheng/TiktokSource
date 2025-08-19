package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC983720bb5 extends IAbility {
    int HC0();

    List<Integer> IX0();

    int J6();

    Map<String, String> Je();

    void LJLZ(RecyclerView.OnScrollListener onScrollListener);

    int Lw0(int i);

    void Ny(boolean z);

    void cg1(Integer num, List list);

    void cu(int i);

    C983430bac getViewModel();

    List<InterfaceC983900bbN> ha();

    List<FeedTabInfo> o7();

    InterfaceC983250baK oe0(int i);

    int re0();

    void removeScrollListener(RecyclerView.OnScrollListener onScrollListener);
}
