package X;

import Y.ACListenerS42S0100000_4;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941890aVc extends RecyclerView.Adapter<BannerViewHolder> {
    public final InterfaceC941710aVK a;
    public final Map<String, IBannerViewHolderFactory> b;
    public final List<IBannerViewHolderFactory> c;
    public InterfaceC941860aVZ d;
    public InterfaceC2221808gP e;
    public final WeakHashMap<BannerViewHolder, Unit> f;
    public List<? extends BannerData> g;
    public boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.h) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        BannerViewHolder holder = (BannerViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onViewRecycled();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        BannerViewHolder holder = (BannerViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onAttach();
        this.f.put(holder, Unit.INSTANCE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        BannerViewHolder holder = (BannerViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetach();
        this.f.remove(holder);
    }

    public C941890aVc(DuxBanner bannerOperator) {
        Intrinsics.checkNotNullParameter(bannerOperator, "bannerOperator");
        this.a = bannerOperator;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.b = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.f = new WeakHashMap<>();
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.h = true;
        C941900aVd factory = C941910aVe.h;
        Intrinsics.checkNotNullParameter(factory, "factory");
        linkedHashMap.put("_stub", factory);
        arrayList.add(factory);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String holderKey;
        if (!((ArrayList) this.c).isEmpty()) {
            if (this.g.isEmpty()) {
                C941900aVd c941900aVd = C941910aVe.h;
                holderKey = "_stub";
            } else {
                List<? extends BannerData> list = this.g;
                holderKey = list.get(i % list.size()).getHolderKey();
            }
            return CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.c, ((LinkedHashMap) this.b).get(holderKey));
        }
        throw new IllegalStateException("Register your BannerViewHolder into the Banner ~ ");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!((ArrayList) this.c).isEmpty()) {
            BannerViewHolder bannerViewHolderNewInstance = ((IBannerViewHolderFactory) ((ArrayList) this.c).get(i)).newInstance(parent);
            bannerViewHolderNewInstance.setBannerOperator(this.a);
            return bannerViewHolderNewInstance;
        }
        throw new IllegalStateException("Register your BannerViewHolder into the Banner ~ ");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BannerViewHolder holder = (BannerViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = this.h;
        int size = this.g.size();
        if (z) {
            if (size <= 0) {
                size = 1;
            }
            i %= size;
        }
        if (this.g.isEmpty()) {
            holder.onBind(i, new BannerData() { // from class: X.0aVf
                @Override // com.bytedance.dux.banner.BannerData
                public final String getHolderKey() {
                    C941900aVd c941900aVd = C941910aVe.h;
                    return "_stub";
                }
            });
            return;
        }
        BannerData bannerData = this.g.get(i);
        if (bannerData instanceof InterfaceC941870aVa) {
            ((InterfaceC941870aVa) bannerData).LIZ(this.d);
        }
        this.a.LIZLLL(holder);
        holder.onBind(i, bannerData);
        holder.itemView.setTag(R.id.boi, Integer.valueOf(i));
        if (holder.itemView.hasOnClickListeners()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0100000_4(this, 68));
    }
}
