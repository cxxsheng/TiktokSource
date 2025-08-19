package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19334610dp<T> extends AbsBizAdapterWrapper<T> {
    public final InterfaceC19334510do<T> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19334610dp(InterfaceC19334510do<T> mBizHost) {
        super(mBizHost);
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        this.e = mBizHost;
        this.b.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver(this) { // from class: X.10dn
            public final /* synthetic */ C19334610dp<T> LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                int iLLLLIL = this.LIZ.LLLLIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChanged: cacheItemCount=");
                sb.append(this.LIZ.c);
                sb.append(", adapterItemCount=");
                sb.append(iLLLLIL);
                C192315105m.LIZJ(StringBuilderCache.release(sb));
                AbsBizAdapterWrapper absBizAdapterWrapper = this.LIZ;
                absBizAdapterWrapper.c = iLLLLIL;
                absBizAdapterWrapper.notifyDataSetChanged();
            }

            {
                this.LIZ = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                Pair pairLLLLJI = AbsBizAdapterWrapper.LLLLJI(this.LIZ.c, i, i2);
                if (pairLLLLJI != null) {
                    this.LIZ.notifyItemRangeChanged(((Number) pairLLLLJI.getFirst()).intValue(), ((Number) pairLLLLJI.getSecond()).intValue());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeInserted: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                sb.append(", cacheItemCount=");
                sb.append(this.LIZ.c);
                sb.append(", isBizFooterShowing=");
                sb.append(this.LIZ.d);
                sb.append(", mBizHost.getBizFooterHideCount()=");
                sb.append(this.LIZ.e.LJIIL());
                C192315105m.LIZJ(StringBuilderCache.release(sb));
                C19334610dp<T> c19334610dp = this.LIZ;
                if (c19334610dp.d || c19334610dp.e.LJIIL() <= 0 || i <= this.LIZ.c) {
                    Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                    AbsBizAdapterWrapper absBizAdapterWrapper = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onItemRangeInserted: cacheItemCount=");
                    sb2.append(absBizAdapterWrapper.c);
                    sb2.append(", it.second=");
                    sb2.append(((Number) pair.getSecond()).intValue());
                    C192315105m.LIZJ(StringBuilderCache.release(sb2));
                    absBizAdapterWrapper.c += ((Number) pair.getSecond()).intValue();
                    absBizAdapterWrapper.notifyItemRangeInserted(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                Pair pair;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeRemoved: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                sb.append(", cacheItemCount=");
                sb.append(this.LIZ.c);
                sb.append(", isBizFooterShowing=");
                sb.append(this.LIZ.d);
                sb.append(", mBizHost.getBizFooterHideCount()=");
                sb.append(this.LIZ.e.LJIIL());
                C192315105m.LIZJ(StringBuilderCache.release(sb));
                C19334610dp<T> c19334610dp = this.LIZ;
                int i3 = c19334610dp.c;
                if (!c19334610dp.d && c19334610dp.e.LJIIL() > 0) {
                    if (i <= i3) {
                        if (i + i2 > i3) {
                            pair = new Pair(Integer.valueOf(i), Integer.valueOf((i3 - i) + i2));
                        } else {
                            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    } else {
                        return;
                    }
                } else {
                    pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                }
                AbsBizAdapterWrapper absBizAdapterWrapper = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onItemRangeRemoved: cacheItemCount=");
                sb2.append(absBizAdapterWrapper.c);
                sb2.append(", it.second=");
                sb2.append(((Number) pair.getSecond()).intValue());
                C192315105m.LIZJ(StringBuilderCache.release(sb2));
                absBizAdapterWrapper.c -= ((Number) pair.getSecond()).intValue();
                absBizAdapterWrapper.notifyItemRangeRemoved(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C19334610dp<T> c19334610dp = this.LIZ;
                if (!c19334610dp.d && c19334610dp.e.LJIIL() > 0) {
                    AbsBizAdapterWrapper absBizAdapterWrapper = this.LIZ;
                    int i4 = absBizAdapterWrapper.c;
                    if (i >= i4) {
                        if (i2 < i4) {
                            absBizAdapterWrapper.b.notifyItemInserted(i2);
                            return;
                        } else {
                            absBizAdapterWrapper.getClass();
                            return;
                        }
                    }
                    if (i2 >= i4) {
                        absBizAdapterWrapper.b.notifyItemRemoved(i);
                        return;
                    } else {
                        absBizAdapterWrapper.notifyItemMoved(i, i2);
                        return;
                    }
                }
                this.LIZ.notifyItemMoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                Pair pairLLLLJI = AbsBizAdapterWrapper.LLLLJI(this.LIZ.c, i, i2);
                if (pairLLLLJI != null) {
                    this.LIZ.notifyItemRangeChanged(((Number) pairLLLLJI.getFirst()).intValue(), ((Number) pairLLLLJI.getSecond()).intValue(), obj);
                }
            }
        });
    }
}
