package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQQ, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YQQ<DATA, CREATE_PARAM, BIND_PARAM> {
    public abstract boolean LIZ(DATA data, List<DATA> list, int i);

    public void LIZIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public abstract void LIZJ(DATA data, List<DATA> list, int i, RecyclerView.ViewHolder viewHolder, BIND_PARAM bind_param);

    public abstract RecyclerView.ViewHolder LIZLLL(ViewGroup viewGroup, int i, CREATE_PARAM create_param);

    public void LJ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public void LJFF(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void LJI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void LJII(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }
}
