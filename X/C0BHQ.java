package X;

import android.widget.Filter;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BHQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHQ extends Filter {
    public final /* synthetic */ C0BHO LIZ;

    public C0BHQ(C0BHO c0bho) {
        this.LIZ = c0bho;
    }

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String strValueOf = String.valueOf(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (strValueOf.length() == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZ.a);
            filterResults.values = arrayList;
            return filterResults;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) this.LIZ.a).iterator();
        while (it.hasNext()) {
            IAssetsModel iAssetsModel = (IAssetsModel) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iAssetsModel.getId());
            sb.append(iAssetsModel.getName());
            if (StringsKt__StringsKt.contains$default((CharSequence) StringBuilderCache.release(sb), (CharSequence) strValueOf, false, 2, (Object) null)) {
                arrayList2.add(iAssetsModel);
            }
        }
        filterResults.values = arrayList2;
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        List list;
        if (filterResults != null && filterResults.values != null) {
            Object obj = filterResults.values;
            if (TypeIntrinsics.isMutableList(obj) && (list = (List) obj) != null && (!list.isEmpty())) {
                ((ArrayList) this.LIZ.b).clear();
                ((ArrayList) this.LIZ.b).addAll(list);
            } else {
                ((ArrayList) this.LIZ.b).clear();
            }
        }
        this.LIZ.notifyDataSetChanged();
    }
}
