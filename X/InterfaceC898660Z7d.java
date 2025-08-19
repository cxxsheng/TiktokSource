package X;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Z7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC898660Z7d<MODEL> {
    int LJIILIIL(MODEL model);

    List<MODEL> LJIJ(Object obj);

    boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map);

    void LJIL(String str, Function0<Unit> function0);

    InterfaceC889970Yoy LJJII(RecyclerView.ViewHolder viewHolder);

    int LJJIIJZLJL(Object obj);

    Object LJJIJIIJIL(int i, String str, String str2);

    boolean LLILLIZIL();

    C0Z84 T();

    FragmentActivity getActivity();

    InterfaceC2295641Emd<?> getAdapter();

    String getPageName();

    RecyclerView getRecyclerView();

    InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder);

    int l();

    void m(RecyclerView.ViewHolder viewHolder, Object obj);
}
