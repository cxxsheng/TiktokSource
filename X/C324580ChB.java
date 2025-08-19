package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ChB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324580ChB implements ISlcAdapterListener {
    public final CopyOnWriteArrayList<ISlcAdapterListener> LIZ = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterListener
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        Iterator<ISlcAdapterListener> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onViewRecycled(viewHolder);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterListener
    public final void LIZ(RecyclerView.ViewHolder viewHolder, int i) {
        Iterator<ISlcAdapterListener> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(viewHolder, i);
        }
    }
}
