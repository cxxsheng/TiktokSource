package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613120NuV extends RecyclerView.Adapter<C613150NuY> {
    public final List<C02M7> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d0e66, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return new C613150NuY(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C613150NuY holder = (C613150NuY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (((ArrayList) this.a).size() != 0) {
            ArrayList arrayList = (ArrayList) this.a;
            C02M7 vo = (C02M7) arrayList.get(i % arrayList.size());
            holder.getClass();
            Intrinsics.checkNotNullParameter(vo, "vo");
            String str = vo.LIZ;
            if (str != null) {
                holder.a.setText(str);
                TextView textView = holder.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(vo.LIZIZ);
                sb.append(' ');
                textView.setText(StringBuilderCache.release(sb));
            }
        }
    }
}
