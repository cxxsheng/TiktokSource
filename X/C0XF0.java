package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;

/* renamed from: X.0XF0, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XF0<T, VH extends RecyclerView.ViewHolder> {
    public C849740XEz a;

    public long LIZ(T t2) {
        return -1L;
    }

    public abstract void LIZIZ(VH vh, T t2);

    public abstract VH LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void LJ(VH vh) {
    }

    public void LJFF(VH vh) {
    }

    public void LJI(VH vh) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List list) {
        LIZIZ(viewHolder, obj);
    }
}
