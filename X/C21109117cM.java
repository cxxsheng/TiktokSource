package X;

import X.InterfaceC289520BGh;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.17cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21109117cM<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> {
    public final List<C21109217cN<STATE, ?, ?>> LIZ = new ArrayList();

    public final void LIZ(Function2 function2, Function2 function22, RecyclerView recyclerView, Function1 function1) {
        ((ArrayList) this.LIZ).add(new C21109217cN(function2, function22, recyclerView, function1));
    }
}
