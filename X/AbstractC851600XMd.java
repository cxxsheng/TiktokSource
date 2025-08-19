package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0XMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC851600XMd<DATA, VH extends RecyclerView.ViewHolder> implements C0XMV<VH> {
    public static final AtomicInteger LIZ = new AtomicInteger(0);

    public abstract Object LIZ();

    public abstract int LIZIZ();

    public abstract void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder);

    public abstract RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void LJ(VH vh) {
    }

    @Override // X.C0XMV
    public final boolean onItemClick(int i) {
        return false;
    }
}
