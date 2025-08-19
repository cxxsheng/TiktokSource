package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Z7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC898670Z7e<CARD_DATA> {
    ExecutorService LIZ();

    void LIZIZ(RecyclerView.ViewHolder viewHolder);

    void LIZJ();

    void LIZLLL(Object obj, Function1 function1, Function1 function12, boolean z);

    C898800Z7r LJ(int i, IndividualBindConfig individualBindConfig, Trigger trigger);

    void LJFF(int i, int i2);

    int LJIILIIL(CARD_DATA card_data);

    List<CARD_DATA> LJIJ(Object obj);

    boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map);

    void LJIL(String str, Function0<Unit> function0);

    int LJJIIJZLJL(Object obj);

    Object LJJIJIIJIL(int i, String str, String str2);
}
