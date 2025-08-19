package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AG1, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AG1<Item> {
    public static final ArrayList<Object> LJIILL = new ArrayList<>();
    public final C10F1<Item> LIZ;
    public final C1AG6 LIZIZ;
    public final C2180481AFf<Item, ?, ?> LIZJ;
    public C10FE<Item> LIZLLL;
    public C10F6<Item> LJ;
    public C10F7<Item> LJFF;
    public C10F5<Item> LJI;
    public C10KU<Item> LJII;
    public final Map<Integer, C10KU<Item>> LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public final Set<Integer> LJIIJJI;
    public C10FP LJIIL;
    public C10FP LJIILIIL;
    public C10FP LJIILJJIL;

    public C10KU<Item> LIZJ(int i) {
        if (i != -4) {
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        C10KU<Item> c10ku = this.LJIIIIZZ.get(Integer.valueOf(i));
                        if (c10ku == null) {
                            return this.LJII;
                        }
                        return c10ku;
                    }
                    return this.LIZLLL;
                }
                return this.LJ;
            }
            return this.LJFF;
        }
        return this.LJI;
    }

    public int LIZ(int i, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Integer numLIZ = this.LIZIZ.LIZ(i, items);
        if (numLIZ != null) {
            return numLIZ.intValue();
        }
        Integer numLIZIZ = LIZIZ(0, i, items, this.LJIIIIZZ);
        if (numLIZIZ != null) {
            return numLIZIZ.intValue();
        }
        int iLIZJ = this.LIZIZ.LIZJ(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No FluentHolderProvider added that matches position=");
        sb.append(iLIZJ);
        sb.append(" in data source");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public C1AG1(C10F1 viewHolderRegistry, C1AG3 posStrategy, C2180481AFf manager) {
        Intrinsics.checkNotNullParameter(viewHolderRegistry, "viewHolderRegistry");
        Intrinsics.checkNotNullParameter(posStrategy, "posStrategy");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = viewHolderRegistry;
        this.LIZIZ = posStrategy;
        this.LIZJ = manager;
        this.LJIIIIZZ = new LinkedHashMap();
        for (C10KU<Item> provider : viewHolderRegistry.LIZ) {
            if (provider instanceof C10FE) {
                this.LIZLLL = (C10FE) provider;
            } else if (provider instanceof C10F6) {
                this.LJ = (C10F6) provider;
            } else if (provider instanceof C10F7) {
                this.LJFF = (C10F7) provider;
            } else if (provider instanceof C10F5) {
                this.LJI = (C10F5) provider;
            } else if (provider instanceof C10FF) {
                this.LJII = provider;
            } else {
                Map<Integer, C10KU<Item>> providers = this.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(providers, "providers");
                int i = this.LJIIIZ;
                this.LJIIIZ = i + 1;
                if (i != 2147483646) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) providers;
                    if (linkedHashMap.get(Integer.valueOf(i)) == null) {
                        linkedHashMap.put(Integer.valueOf(i), provider);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An FluentHolderProvider is already registered for the viewType = ");
                        sb.append(i);
                        sb.append(". Already registered FluentHolderProvider is ");
                        sb.append(linkedHashMap.get(Integer.valueOf(i)));
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new IllegalArgumentException("The view type = 2147483646 is reserved for fallback holder provider (see setFallbackProvider() ). Please use another view type.");
                }
            }
        }
        if (this.LJII == null) {
            final int i2 = 0;
            this.LJII = new C10FF<Item>(i2) { // from class: X.10FH
                public final Function1<Item, Boolean> LIZ;

                @Override // X.C10KU
                public final boolean LJFF(Object obj) {
                    return this.LIZ.invoke(obj).booleanValue();
                }

                {
                    AFLambdaS377S0000000_19 viewType = AFLambdaS377S0000000_19.get$arr$(104);
                    Intrinsics.checkNotNullParameter(viewType, "viewType");
                    this.LIZ = viewType;
                }

                @Override // X.C10KU
                public final void LIZ(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    View view = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    if (layoutParams.height != 0 || layoutParams.width != 0) {
                        layoutParams.height = 0;
                        layoutParams.width = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }

                @Override // X.C10KU
                public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, C2180481AFf<Item, ?, ?> manager2, int i3) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(manager2, "manager");
                    View view = new View(parent.getContext());
                    view.setId(R.id.jan);
                    SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.ies.fluent.provider.IgnoredItemProvider.createViewHolder()");
                    return new RecyclerView.ViewHolder(view, manager2) { // from class: X.10FG
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(view);
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(manager2, "manager");
                        }
                    };
                }
            };
        }
        this.LIZIZ.LJ(this);
        this.LJIIJJI = new LinkedHashSet();
        C1ADK<?> c1adk = this.LIZJ.LIZLLL;
        this.LJIIL = c1adk.LJII;
        this.LJIILIIL = c1adk.LJIIIIZZ;
        this.LJIILJJIL = c1adk.LJIIIZ;
    }

    public final int LIZLLL(int i, String msg, List items) {
        PagedList pagedList;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int iLIZJ = this.LIZIZ.LIZJ(i);
        if (items instanceof PagedList) {
            PagedList pagedList2 = (PagedList) items;
            if (!pagedList2.LJIIJJI() && !this.LJIIJ) {
                pagedList2.LJIIL(iLIZJ);
                return iLIZJ;
            }
        }
        Boolean boolValueOf = null;
        if (!(items instanceof C02ZA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadAround(");
            sb.append(i);
            sb.append(", ");
            sb.append(msg);
            sb.append(") -- ");
            sb.append((Object) items.getClass().getSimpleName());
            sb.append(", ");
            if ((items instanceof PagedList) && (pagedList = (PagedList) items) != null) {
                boolValueOf = Boolean.valueOf(pagedList.LJIIJJI());
            }
            sb.append(boolValueOf);
            sb.append(", ");
            sb.append(this.LJIIJ);
            sb.append(", ");
            sb.append(iLIZJ);
            StringBuilderCache.release(sb);
            this.LJIIJJI.add(Integer.valueOf(i));
            return iLIZJ;
        }
        items.getClass();
        throw null;
    }

    public final Integer LIZIZ(int i, int i2, List items, Map providers) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(providers, "providers");
        int iLIZJ = this.LIZIZ.LIZJ(i2);
        int size = providers.size() + i;
        if (i < size) {
            while (true) {
                int i3 = i + 1;
                Object obj = ((LinkedHashMap) providers).get(Integer.valueOf(i));
                Intrinsics.checkNotNull(obj);
                if (((C10KU) obj).LJFF(items.get(iLIZJ))) {
                    return Integer.valueOf(i);
                }
                if (i3 >= size) {
                    break;
                }
                i = i3;
            }
        }
        if (this.LJII != null) {
            return 2147483646;
        }
        return null;
    }

    public void LJ(List<? extends Item> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int itemViewType = holder.getItemViewType();
        if (itemViewType != -4) {
            if (itemViewType != -3) {
                if (itemViewType != -2) {
                    if (itemViewType != -1) {
                        int iLIZLLL = LIZLLL(i, "bind", items);
                        C10KU<Item> c10kuLIZJ = LIZJ(holder.getItemViewType());
                        if (c10kuLIZJ != null) {
                            c10kuLIZJ.LJI(items, iLIZLLL, holder, payloads);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("No provider found for item at position = ");
                        sb.append(iLIZLLL);
                        sb.append(" for viewType = ");
                        sb.append(holder.getItemViewType());
                        throw new NullPointerException(StringBuilderCache.release(sb));
                    }
                    C10FE<Item> c10fe = this.LIZLLL;
                    Intrinsics.checkNotNull(c10fe);
                    List<Object> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.LJIIL);
                    listMutableListOf.addAll(0, payloads);
                    c10fe.LJI(items, i, holder, listMutableListOf);
                    return;
                }
                C10F6<Item> c10f6 = this.LJ;
                Intrinsics.checkNotNull(c10f6);
                List<Object> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(this.LJIIL);
                listMutableListOf2.addAll(payloads);
                c10f6.LJI(items, i, holder, listMutableListOf2);
                return;
            }
            C10F7<Item> c10f7 = this.LJFF;
            Intrinsics.checkNotNull(c10f7);
            List<Object> listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(this.LJIILIIL);
            listMutableListOf3.addAll(payloads);
            c10f7.LJI(items, i, holder, listMutableListOf3);
            return;
        }
        C10F5<Item> c10f5 = this.LJI;
        Intrinsics.checkNotNull(c10f5);
        List<Object> listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(this.LJIILJJIL);
        listMutableListOf4.addAll(payloads);
        c10f5.LJI(items, i, holder, listMutableListOf4);
    }
}
