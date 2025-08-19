package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1304430jwM<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<T> a = new ArrayList();
    public final List<T> b = new ArrayList();
    public int c = 3;
    public final ArrayList<RecyclerView.ViewHolder> d = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public final void LLLLIL(int i) {
        this.c = i;
        if (((ArrayList) this.a).size() > 0) {
            ((ArrayList) this.b).clear();
            int size = ((ArrayList) this.a).size();
            int i2 = this.c;
            if (size > i2) {
                ((ArrayList) this.b).addAll(((ArrayList) this.a).subList(0, i2));
            } else {
                ((ArrayList) this.b).addAll(this.a);
            }
            notifyDataSetChanged();
        }
    }
}
