package X;

import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sidebar.templateui.banner.SideBarInfiniteBanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551070Lcc extends RecyclerView.Adapter<AbstractC547750LTm> {
    public final InterfaceC547740LTl a;
    public final Map<String, InterfaceC551080Lcd> b;
    public final List<InterfaceC551080Lcd> c;
    public final WeakHashMap<AbstractC547750LTm, Unit> d;
    public List<C547770LTo> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC547750LTm holder = (AbstractC547750LTm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetach();
        this.d.remove(holder);
    }

    public C551070Lcc(SideBarInfiniteBanner bannerOperator) {
        Intrinsics.checkNotNullParameter(bannerOperator, "bannerOperator");
        this.a = bannerOperator;
        this.b = new LinkedHashMap();
        this.c = new ArrayList();
        this.d = new WeakHashMap<>();
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!((ArrayList) this.c).isEmpty()) {
            this.e.get(i).getClass();
            C551090Lce c551090Lce = C547760LTn.i;
            return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.c, ((LinkedHashMap) this.b).get("common_lynx"));
        }
        throw new IllegalStateException("Register your BannerViewHolder into the Banner ~ ");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        LiveData<Integer> selectedFakePosition;
        AbstractC547750LTm holder = (AbstractC547750LTm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC547740LTl interfaceC547740LTl = holder.b;
        if (interfaceC547740LTl != null && (selectedFakePosition = interfaceC547740LTl.getSelectedFakePosition()) != null) {
            selectedFakePosition.observeForever(holder.e);
        }
        this.d.put(holder, Unit.INSTANCE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC547750LTm holder = (AbstractC547750LTm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.e.isEmpty()) {
            C547770LTo data = this.e.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            holder.c = i;
            holder.onBind(data);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!((ArrayList) this.c).isEmpty()) {
            C547760LTn c547760LTnNewInstance = ((InterfaceC551080Lcd) ((ArrayList) this.c).get(i)).newInstance(parent);
            c547760LTnNewInstance.b = this.a;
            return c547760LTnNewInstance;
        }
        throw new IllegalStateException("Register your BannerViewHolder into the Banner ~ ");
    }
}
