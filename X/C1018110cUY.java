package X;

import android.view.ViewGroup;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0cUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1018110cUY<T> {
    public static final List<Object> LIZIZ = Collections.emptyList();
    public final RenamedSparseArrayCompat<AbstractC1018040cUR<T>> LIZ = new RenamedSparseArrayCompat<>();

    public final AbstractC1018040cUR<T> LIZJ(int i) {
        return this.LIZ.get(i, null);
    }

    public final void LIZIZ(AbstractC1018040cUR abstractC1018040cUR) {
        int size = this.LIZ.size();
        while (this.LIZ.get(size) != null) {
            size++;
            if (size == 2147483646) {
                throw new IllegalArgumentException("Oops, we are very close to Integer.MAX_VALUE. It seems that there are no more free and unused view type integers left to add another AdapterDelegate.");
            }
        }
        LIZ(size, abstractC1018040cUR);
    }

    public final void LIZ(int i, AbstractC1018040cUR abstractC1018040cUR) {
        if (abstractC1018040cUR != null) {
            if (i != 2147483646) {
                if (this.LIZ.get(i) == null) {
                    this.LIZ.put(i, abstractC1018040cUR);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An AdapterDelegate is already registered for the viewType = ");
                sb.append(i);
                sb.append(". Already registered AdapterDelegate is ");
                sb.append(this.LIZ.get(i));
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new IllegalArgumentException("The view type = 2147483646 is reserved for fallback adapter delegate (see setFallbackDelegate() ). Please use another view type.");
        }
        throw new NullPointerException("AdapterDelegate is null!");
    }

    public final int LIZLLL(int i, Object obj) {
        if (obj != null) {
            int size = this.LIZ.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.LIZ.valueAt(i2).LIZ(i, obj)) {
                    return this.LIZ.keyAt(i2);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No AdapterDelegate added that matches position=");
            sb.append(i);
            sb.append(" delegates=");
            sb.append(this.LIZ);
            sb.append(" items=");
            sb.append(obj);
            throw new NullPointerException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("Items datasource is null!");
    }

    public final RecyclerView.ViewHolder LJFF(ViewGroup viewGroup, int i) {
        AbstractC1018040cUR<T> abstractC1018040cURLIZJ = LIZJ(i);
        if (abstractC1018040cURLIZJ != null) {
            RecyclerView.ViewHolder viewHolderLIZJ = abstractC1018040cURLIZJ.LIZJ(viewGroup);
            if (viewHolderLIZJ != null) {
                return viewHolderLIZJ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ViewHolder returned from AdapterDelegate ");
            sb.append(abstractC1018040cURLIZJ);
            sb.append(" for ViewType =");
            sb.append(i);
            sb.append(" is null!");
            throw new NullPointerException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No AdapterDelegate added for ViewType ");
        sb2.append(i);
        throw new NullPointerException(StringBuilderCache.release(sb2));
    }

    public final void LJ(int i, RecyclerView.ViewHolder viewHolder, Object obj, List list) {
        AbstractC1018040cUR<T> abstractC1018040cURLIZJ = LIZJ(viewHolder.getItemViewType());
        if (abstractC1018040cURLIZJ != null) {
            if (list == null) {
                list = LIZIZ;
            }
            abstractC1018040cURLIZJ.LIZIZ(i, viewHolder, obj, list);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No delegate found for item at position = ");
            sb.append(i);
            sb.append(" for viewType = ");
            sb.append(viewHolder.getItemViewType());
            throw new NullPointerException(StringBuilderCache.release(sb));
        }
    }
}
