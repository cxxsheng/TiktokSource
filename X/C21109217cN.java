package X;

import X.InterfaceC289520BGh;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.17cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21109217cN<SUPER_STATE extends MVIState<?>, ITEM_STATE extends MVIState<?>, ITEM_ACTION extends InterfaceC289520BGh> {
    public final Function2<C21105317bk<SUPER_STATE>, SUPER_STATE, InterfaceC21118117do<SUPER_STATE, ITEM_STATE>> LIZ;
    public final Function2<ViewGroup, Integer, BaseMVIListItem<ITEM_STATE, ?>> LIZIZ;
    public final RecyclerView LIZJ;
    public final Function1<Function2<? super ViewGroup, ? super Integer, ? extends BaseMVIListItem<ITEM_STATE, ITEM_ACTION>>, C21111617cl<ITEM_STATE>> LIZLLL;

    public C21109217cN(Function2 function2, Function2 function22, RecyclerView recyclerView, Function1 function1) {
        this.LIZ = function2;
        this.LIZIZ = function22;
        this.LIZJ = recyclerView;
        this.LIZLLL = function1;
    }
}
