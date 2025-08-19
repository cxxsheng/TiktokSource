package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0lMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1359170lMe {
    public final int LIZ;
    public final Function2<? super ViewGroup, ? super Function0<Unit>, ? extends RecyclerView.ViewHolder> LIZIZ;
    public final Function2<? super RecyclerView.ViewHolder, ? super CommonUiState, Unit> LIZJ;
    public final Function1<? super C1359240lMl, Unit> LIZLLL;

    public C1359170lMe(int i, Function1 function1, int i2) {
        i = (i2 & 1) != 0 ? 4 : i;
        function1 = (i2 & 8) != 0 ? null : function1;
        this.LIZ = i;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = function1;
    }
}
