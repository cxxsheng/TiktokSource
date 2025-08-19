package X;

import android.util.SparseIntArray;
import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.0OBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619610OBw extends RecyclerView.RecycledViewPool {
    public final RecyclerView.RecycledViewPool LIZ;
    public final SparseIntArray LIZIZ;
    public final SparseIntArray LIZJ;

    public C619610OBw() {
        this(new RecyclerView.RecycledViewPool());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void clear() throws IOException {
        int size = this.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.LIZIZ.keyAt(i);
            RecyclerView.ViewHolder recycledView = this.LIZ.getRecycledView(iKeyAt);
            while (recycledView != null) {
                destroyViewHolder(recycledView);
                recycledView = this.LIZ.getRecycledView(iKeyAt);
            }
        }
        this.LIZIZ.clear();
        super.clear();
    }

    public C619610OBw(RecyclerView.RecycledViewPool recycledViewPool) {
        this.LIZIZ = new SparseIntArray();
        this.LIZJ = new SparseIntArray();
        this.LIZ = recycledViewPool;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(int i) {
        int i2;
        RecyclerView.ViewHolder recycledView = this.LIZ.getRecycledView(i);
        if (recycledView != null && this.LIZIZ.indexOfKey(i) >= 0 && (i2 = this.LIZIZ.get(i)) > 0) {
            this.LIZIZ.put(i, i2 - 1);
        }
        return recycledView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void destroyViewHolder(RecyclerView.ViewHolder viewHolder) throws IOException {
        KeyEvent.Callback callback = viewHolder.itemView;
        if (callback instanceof Closeable) {
            try {
                ((Closeable) callback).close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ext4.InnerRecycledViewPool", "destroyViewHolder", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (viewHolder instanceof Closeable) {
            try {
                ((Closeable) viewHolder).close();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ext4.InnerRecycledViewPool", "destroyViewHolder", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void putRecycledView(RecyclerView.ViewHolder viewHolder) throws IOException {
        int i;
        int itemViewType = viewHolder.getItemViewType();
        if (this.LIZJ.indexOfKey(itemViewType) < 0) {
            this.LIZJ.put(itemViewType, 20);
            setMaxRecycledViews(itemViewType, 20);
        }
        if (this.LIZIZ.indexOfKey(itemViewType) >= 0) {
            i = this.LIZIZ.get(itemViewType);
        } else {
            i = 0;
        }
        if (this.LIZJ.get(itemViewType) > i) {
            this.LIZ.putRecycledView(viewHolder);
            this.LIZIZ.put(itemViewType, i + 1);
        } else {
            destroyViewHolder(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void setMaxRecycledViews(int i, int i2) throws IOException {
        RecyclerView.ViewHolder recycledView = this.LIZ.getRecycledView(i);
        while (recycledView != null) {
            destroyViewHolder(recycledView);
            recycledView = this.LIZ.getRecycledView(i);
        }
        this.LIZJ.put(i, i2);
        this.LIZIZ.put(i, 0);
        this.LIZ.setMaxRecycledViews(i, i2);
    }
}
