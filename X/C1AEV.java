package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.fluent2.adapter.UIStatusData;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEV<Item> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public final InterfaceC2180411AEy<Item> b;
    public final C2180391AEw<Item, ?, ?> c;
    public final InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> d;
    public final InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> e;
    public boolean f;
    public C1ADX g;
    public final ArrayList<UIStatusData> h;
    public final C1AFA i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size = this.h.size();
        if (size <= 1) {
            return size;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("header data list size is ");
        sb.append(size);
        sb.append(", except 0 or 1");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> LLLLJI(int i) {
        if (i == -2) {
            InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> interfaceC2180211AEe = this.e;
            Intrinsics.checkNotNull(interfaceC2180211AEe);
            return interfaceC2180211AEe;
        }
        InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> interfaceC2180211AEe2 = this.d;
        Intrinsics.checkNotNull(interfaceC2180211AEe2);
        return interfaceC2180211AEe2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.i.LIZJ(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.size() == 0) {
            if (this.e == null) {
                return 0;
            }
            return -2;
        }
        if (this.d == null) {
            return 0;
        }
        return -3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1AFA c1afa = this.i;
        c1afa.getClass();
        c1afa.LIZJ = recyclerView;
        if (!c1afa.LIZLLL) {
            c1afa.LIZ(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return LLLLJI(holder.getItemViewType()).LJII(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLJI(holder.getItemViewType()).LJFF(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLJI(holder.getItemViewType()).LJI(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLJI(holder.getItemViewType()).onViewRecycled(holder);
    }

    public final void LLLLIL(UIStatusData uIStatusData) {
        if (uIStatusData == UIStatusData.ENTER || uIStatusData == UIStatusData.PREPEND) {
            if (this.h.isEmpty()) {
                this.h.add(uIStatusData);
                notifyItemRangeInserted(0, 1);
            } else {
                if (this.h.size() == 1) {
                    this.h.set(0, uIStatusData);
                    notifyItemRangeChanged(0, 1);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("headerList change error with ");
                sb.append(uIStatusData);
                sb.append(' ');
                sb.append(this.h);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LLLLL(UIStatusData uIStatusData) {
        if ((uIStatusData != UIStatusData.ENTER && uIStatusData != UIStatusData.PREPEND) || this.h.isEmpty()) {
            return;
        }
        if (this.h.size() == 1 && this.h.get(0) == uIStatusData) {
            this.h.clear();
            notifyItemRangeRemoved(0, 1);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("headerList remove error with ");
        sb.append(uIStatusData);
        sb.append(' ');
        sb.append(this.h);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return LLLLJI(i).LJIIIIZZ(parent, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1ADX c1adx;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == -2) {
            c1adx = this.g;
        } else {
            c1adx = null;
        }
        LLLLJI(holder.getItemViewType()).LIZ(holder, c1adx, this.c);
        this.i.LIZIZ(i, holder);
    }

    public C1AEV(LifecycleOwner lifecycleOwner, LogConfig logConfig, ListCache cache, C1AE8 fluentUIConfig, C2180391AEw manager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(fluentUIConfig, "fluentUIConfig");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = lifecycleOwner;
        this.b = cache;
        this.c = manager;
        this.d = null;
        InterfaceC2180211AEe<Item, ?> interfaceC2180211AEe = fluentUIConfig.LJFF;
        InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> interfaceC2180211AEe2 = interfaceC2180211AEe instanceof InterfaceC2180211AEe ? interfaceC2180211AEe : null;
        this.e = interfaceC2180211AEe2;
        this.f = true;
        ArrayList<UIStatusData> arrayList = new ArrayList<>();
        this.h = arrayList;
        this.i = new C1AFA(fluentUIConfig, cache);
        this.f = cache.size() == 0;
        C1AFJ<C1AFH> c1afj = cache.LJFF;
        Executor executor = C1AE2.LIZIZ;
        c1afj.LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEQ
            @Override // X.C1AFQ
            public final void update(Object obj) {
                boolean z;
                C1AEV this$0 = this.LIZ;
                C1AFH c1afh = (C1AFH) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.b.size() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this$0.f) {
                    Object obj2 = null;
                    if (this$0.d != null) {
                        if (this$0.e != null) {
                            if (z) {
                                C1ADX c1adx = this$0.g;
                                if (c1adx instanceof C1ADH) {
                                    if (c1afh != null) {
                                        obj2 = c1afh.LIZ;
                                    }
                                    if (!(obj2 instanceof C2180021ADl)) {
                                        this$0.g = new C1ADG(((C1ADH) c1adx).LIZ);
                                    }
                                }
                                this$0.LLLLIL(UIStatusData.ENTER);
                            } else {
                                this$0.LLLLIL(UIStatusData.PREPEND);
                            }
                        } else if (z) {
                            this$0.LLLLL(UIStatusData.PREPEND);
                        } else {
                            this$0.LLLLIL(UIStatusData.PREPEND);
                        }
                    } else if (this$0.e != null) {
                        if (z) {
                            C1ADX c1adx2 = this$0.g;
                            if (c1adx2 instanceof C1ADH) {
                                if (c1afh != null) {
                                    obj2 = c1afh.LIZ;
                                }
                                if (!(obj2 instanceof C2180021ADl)) {
                                    this$0.g = new C1ADG(((C1ADH) c1adx2).LIZ);
                                }
                            }
                            this$0.LLLLIL(UIStatusData.ENTER);
                        } else {
                            this$0.LLLLL(UIStatusData.ENTER);
                        }
                    }
                    this$0.f = z;
                }
            }
        });
        if (interfaceC2180211AEe2 != null) {
            this.g = manager.LIZJ().LIZ();
            manager.getStatus().LIZIZ(AFLambdaS405S0000000_46.get$arr$(4)).LIZJ(AFLambdaS405S0000000_46.get$arr$(5)).LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AER
                @Override // X.C1AFQ
                public final void update(Object obj) {
                    C1AEV this$0 = this.LIZ;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.g = (C1ADX) obj;
                    if (this$0.f) {
                        this$0.LLLLIL(UIStatusData.ENTER);
                    }
                }
            });
        }
        if (logConfig != null) {
            C1AFD.LIZ(this, logConfig, "FluentHeaderAdapter");
        }
        if (cache.LIZJ.isEmpty() && interfaceC2180211AEe2 != null) {
            arrayList.add(UIStatusData.ENTER);
        } else {
            cache.size();
        }
    }
}
