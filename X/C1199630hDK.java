package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.share.holder.ShareViewHolder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199630hDK extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public PhotoEnterModel a;
    public InterfaceC1199710hDS b;
    public final List<InterfaceC1199770hDY> c = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= ((ArrayList) this.c).size()) {
            return -1;
        }
        return ((InterfaceC1199770hDY) ((ArrayList) this.c).get(i)).LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof InterfaceC1199650hDM) {
            ((InterfaceC1199650hDM) holder).LJFF(holder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof InterfaceC1199650hDM) {
            ((InterfaceC1199650hDM) holder).LJI(holder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof InterfaceC1199650hDM) {
            ((InterfaceC1199650hDM) holder).onViewRecycled(holder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof InterfaceC1199650hDM) && i < ((ArrayList) this.c).size()) {
            ((InterfaceC1199650hDM) holder).LLILZLL((InterfaceC1199770hDY) ((ArrayList) this.c).get(i), i, this.a, this.b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        ShareViewHolder shareViewHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC1199660hDN interfaceC1199660hDN = (InterfaceC1199660hDN) ((LinkedHashMap) C0UX9.LIZ).get(Integer.valueOf(i));
        if (interfaceC1199660hDN != null && (shareViewHolderLIZ = interfaceC1199660hDN.LIZ(parent)) != null) {
            return shareViewHolderLIZ;
        }
        final View view = new View(parent.getContext());
        return new RecyclerView.ViewHolder(view) { // from class: X.0hDO
        };
    }
}
