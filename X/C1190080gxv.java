package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190080gxv extends RecyclerView.Adapter<C1190120gxz> {
    public final List<DeconstructEntity> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        Drawable drawable;
        InterfaceC1189960gxj interfaceC1189960gxj;
        C1190120gxz holder = (C1190120gxz) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup viewGroup = holder.b;
        DeconstructEntity deconstructEntity = holder.j;
        if (deconstructEntity != null && deconstructEntity.getSelected()) {
            drawable = (Drawable) holder.g.getValue();
        } else {
            drawable = (Drawable) holder.h.getValue();
        }
        viewGroup.setBackground(drawable);
        C1189990gxm c1189990gxm = holder.l;
        if (c1189990gxm != null && (interfaceC1189960gxj = c1189990gxm.g) != null) {
            interfaceC1189960gxj.LJ(holder.k);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1190110gxy holder = (AbstractC1190110gxy) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((DeconstructEntity) ((ArrayList) this.a).get(i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1190120gxz(context);
    }
}
