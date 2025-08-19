package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC878390YRe {
    public final SearchSquareAdapter<?> LIZ;

    public abstract void LJFF(List<? extends Object> list, int i, RecyclerView.ViewHolder viewHolder, List<Object> list2);

    public abstract RecyclerView.ViewHolder LJI(ViewGroup viewGroup);

    static {
        Intrinsics.checkNotNull(C878400YRf.class.getSimpleName());
    }

    public AbstractC878390YRe(SearchSquareAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = adapter;
    }

    public final int LJ(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = (ArrayList) this.LIZ.LLLLJI().LJFF.getValue();
        if (CollectionUtils.isEmpty(arrayList)) {
            return -1;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(item, arrayList.get(i))) {
                return i;
            }
        }
        return -1;
    }
}
