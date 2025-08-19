package X;

import android.widget.Filter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BHT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHT extends Filter {
    public final /* synthetic */ C0BHU LIZ;

    public C0BHT(C0BHU c0bhu) {
        this.LIZ = c0bhu;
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
            C0BHW c0bhw = (C0BHW) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0bhw.LIZ);
            sb.append(": ");
            sb.append(c0bhw.LIZIZ);
            sb.append(": ");
            sb.append(c0bhw.LIZJ);
            sb.append("kb");
            if (StringsKt__StringsKt.contains$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString(), (CharSequence) strValueOf, false, 2, (Object) null)) {
                arrayList2.add(c0bhw);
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
