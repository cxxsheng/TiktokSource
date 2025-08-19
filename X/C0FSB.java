package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSB, reason: invalid class name */
/* loaded from: classes54.dex */
public class C0FSB extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Map<Class<?>, C0FSD<?, ?>> a = new LinkedHashMap();
    public final Map<Class<?>, Integer> b = new LinkedHashMap();
    public final Map<Integer, C0FSD<?, ?>> c = new LinkedHashMap();
    public final List<C0FSH> d = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.b).get(((ArrayList) this.d).get(i).getClass());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C0FSC c0fsc;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C0FSC) && (c0fsc = (C0FSC) holder) != null) {
            c0fsc.h2((C0FSH) ((ArrayList) this.d).get(i));
        }
    }

    public final void LLLLIL(Class dataType, C394310FRi binder) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(binder, "binder");
        this.a.put(dataType, binder);
        this.c.put(Integer.valueOf(this.b.size()), binder);
        Map<Class<?>, Integer> map = this.b;
        map.put(dataType, Integer.valueOf(map.size()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        C0FSC c0fscLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C0FSD c0fsd = (C0FSD) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (c0fsd != null && (c0fscLIZ = c0fsd.LIZ(parent)) != null) {
            return c0fscLIZ;
        }
        final Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0FSC<C0FSG>(context) { // from class: X.0FSE
            @Override // X.C0FSC
            public final void h2(C0FSH data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new View(context));
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }
}
