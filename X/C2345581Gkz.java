package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryViewHolder;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS22S0202000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345581Gkz extends RecyclerView.Adapter<CategoryViewHolder> {
    public final Context a;
    public final ECEventHistoryMap b;
    public final String c;
    public final InterfaceC2345951Gla d;
    public final C622090OLk e;
    public List<PromotionCategory> f;
    public Function2<? super PromotionCategory, ? super Integer, Unit> g;
    public int h;
    public CategoryViewHolder i;
    public int j;
    public final Set<String> k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    public final PromotionCategory LLLLJI() {
        Object next;
        Iterator<T> it = this.f.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PromotionCategory) next).getSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (PromotionCategory) next;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        CategoryViewHolder holder = (CategoryViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        try {
            this.b.doActionIfNotContains("livesdk_list_tab_show", this.f.get(holder.getAdapterPosition()).getUniqueIndex(), new ALambdaS576S0200000_51(this, holder, 19));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat7", "ovatt1twi", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CategoryViewHolder(new C2345731GlE(this.a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CategoryViewHolder holder = (CategoryViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            int adapterPosition = holder.getAdapterPosition();
            if (this.f.get(adapterPosition).getSelected()) {
                this.i = holder;
                this.h = adapterPosition;
            }
            if (adapterPosition == 0 && this.i == null) {
                this.i = holder;
                this.h = 0;
            }
            PromotionCategory promotionCategory = (PromotionCategory) CollectionsKt___CollectionsKt.getOrNull(this.f, adapterPosition);
            if (promotionCategory != null && promotionCategory.getEnhanceType() > 0) {
                this.k.add(promotionCategory.getUniqueIndex());
            }
            holder.h2(this.f.get(adapterPosition), this.j, this.c, this.d, new ALambdaS22S0202000_51(this, adapterPosition, holder, i, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.cat.cat7", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        CategoryViewHolder holder = (CategoryViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) payloads);
        if (objFirstOrNull != null && (objFirstOrNull instanceof C2346621Gmf)) {
            holder.a.LIZJ(((C2346621Gmf) objFirstOrNull).LIZ);
        } else {
            super.onBindViewHolder(holder, i, payloads);
        }
    }

    public final void LLLLIL(final boolean z, final List<PromotionCategory> list, int i, final Boolean bool) {
        final PromotionCategory promotionCategory = list.get(i);
        AsyncTaskKt.asyncEventWithoutLibra("ECLiveListTabShowClickEvent", new Runnable() { // from class: X.1Gki
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                boolean z2;
                int size;
                String str2;
                Boolean bool2;
                boolean z3 = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_list_tab_");
                sb.append("");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                if (z3) {
                    str = "show";
                } else {
                    str = "click";
                }
                sb2.append(str);
                C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb2), BaseParamsKt.orEmpty(this.e));
                String id = promotionCategory.getId();
                if (id.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    id = null;
                }
                String str3 = "0";
                if (id == null) {
                    id = "0";
                }
                c622230OLy.LIZJ("live_tab_id", id);
                c622230OLy.LIZJ("tab_rank", String.valueOf(list.indexOf(promotionCategory) + 1));
                List<String> promotionIds = promotionCategory.getPromotionIds();
                if (promotionIds != null) {
                    size = promotionIds.size();
                } else {
                    size = 0;
                }
                c622230OLy.LIZ(size, "product_cnt");
                c622230OLy.LIZ(promotionCategory.getTabRow(), "tab_row");
                String categoryType = promotionCategory.getCategoryType();
                if (categoryType.length() <= 0) {
                    categoryType = "0";
                }
                c622230OLy.LIZJ("tab_type", categoryType);
                if (!promotionCategory.isResorted()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                c622230OLy.LIZJ("is_resorted", str2);
                c622230OLy.LIZJ("tab_name", promotionCategory.getName());
                String uniqueIndex = promotionCategory.getUniqueIndex();
                if (uniqueIndex.length() <= 0) {
                    uniqueIndex = "0";
                }
                c622230OLy.LIZJ("tab_unique_index", uniqueIndex);
                if (!z && (bool2 = bool) != null) {
                    if (bool2.booleanValue()) {
                        str3 = ProfileManager.VERSION;
                    }
                    c622230OLy.LIZJ("is_current_tab", str3);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("a1.b0715.c19983.d579112_i");
                sb3.append(list.indexOf(promotionCategory));
                c622230OLy.LJII(StringBuilderCache.release(sb3));
            }
        });
    }

    public C2345581Gkz(Context context, ECEventHistoryMap eventMap, int i, String str, InterfaceC2345951Gla interfaceC2345951Gla, C622090OLk c622090OLk) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.a = context;
        this.b = eventMap;
        this.c = str;
        this.d = interfaceC2345951Gla;
        this.e = c622090OLk;
        this.f = new ArrayList();
        this.j = i;
        this.k = new LinkedHashSet();
    }
}
