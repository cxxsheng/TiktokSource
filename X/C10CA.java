package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.adapter.PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.10CA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CA extends C10B4 {
    public Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> S;
    public OScrollStateHelper T;
    public final C2204321B8x U;
    public final Lazy V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public ArrayList<InterfaceC2383809Fp> f3886X;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList<InterfaceC2383809Fp> f3887Y;
    public final RunnableC1761210vp6 Z;

    @Override // X.C10BA
    public final RecyclerView.ItemDecoration LLLLLZ() {
        return new RecyclerView.ItemDecoration() { // from class: X.10A3
            public int a;
            public int b;
            public int c;
            public boolean d;
            public final SparseArray<Integer> e = new SparseArray<>();

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                boolean z;
                int i;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (!this.d) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    C815570VsG c815570VsG = DuxWindowAdaptManager.LJIIIZ().LIZIZ;
                    this.b = c815570VsG.LIZJ;
                    this.c = c815570VsG.LIZIZ;
                    this.d = true;
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view) - this.f.E;
                DuxWindowAdaptManager.INSTANCE.getClass();
                int iFloatValue = (int) C192414109h.LIZJ(DuxWindowAdaptManager.LJIIIZ()).getFirst().floatValue();
                int i2 = DuxWindowAdaptManager.LJI(null).LIZJ / this.f.G;
                if (childAdapterPosition >= 0) {
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = this.f.G;
                    }
                    int i3 = childAdapterPosition % this.f.G;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.e.get(i3) == null) {
                        SparseArray<Integer> sparseArray = this.e;
                        if (z) {
                            i = this.b;
                            this.a = i2 - (iFloatValue + i);
                        } else {
                            i = this.c - this.a;
                            this.a = i2 - (iFloatValue + i);
                        }
                        sparseArray.put(i3, Integer.valueOf(i));
                    }
                    Integer num = this.e.get(i3);
                    if (num != null) {
                        outRect.left = num.intValue();
                    }
                    if (itemCount - childAdapterPosition > this.f.G) {
                        outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
            }
        };
    }

    @Override // X.C10BA
    public final void LLLLZI() {
        super.LLLLZI();
        QmiHandler.removeCallbacks2(this.L, this.Z);
    }

    @Override // X.C10B4, X.C09H8
    public final List<String> getAwemeIdList() {
        ArrayList arrayList = new ArrayList();
        ArrayList<InterfaceC2383809Fp> arrayList2 = this.f3886X;
        if (arrayList2 != null) {
            Iterator<InterfaceC2383809Fp> it = arrayList2.iterator();
            while (it.hasNext()) {
                InterfaceC2383809Fp next = it.next();
                if (next instanceof C10CD) {
                    arrayList.add(C1695730u7U.LJJI(((C10CD) next).getPreviewInfo().LIZ()));
                }
            }
        }
        return arrayList;
    }

    @Override // X.C10B4, X.C10BA, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        ArrayList<C19244910Aq> sectionList;
        ChannelPageResponse channelPageResponse = this.A;
        int size = 0;
        if (channelPageResponse == null || (sectionList = channelPageResponse.getSectionList()) == null || sectionList.isEmpty()) {
            return 0;
        }
        int size2 = sectionList.size();
        ArrayList<InterfaceC2383809Fp> arrayList = this.f3886X;
        if (arrayList != null) {
            size = arrayList.size();
        }
        return size2 + size;
    }

    public final void LLLZ() {
        if (!this.x.isComputingLayout() && this.x.getScrollState() == 0) {
            int itemCount = getItemCount();
            this.f3886X = this.f3887Y;
            int itemCount2 = getItemCount();
            if (itemCount2 >= itemCount) {
                notifyItemRangeInserted(itemCount, itemCount2 - itemCount);
            } else {
                notifyItemRangeRemoved(itemCount2, itemCount - itemCount2);
            }
            notifyItemChanged(getItemCount() - 1);
            return;
        }
        C109X.LIZIZ("PadCinemaHighlightWrapperAdapter", "recyclerView is computingLayout or scrolling, do not notify");
        this.L.postDelayed(this.Z, 50L);
    }

    @Override // X.C10BA, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        OScrollStateHelper oScrollStateHelper = this.T;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.T = null;
    }

    @Override // X.C10B4, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        C2204321B8x c2204321B8x = this.U;
        Object obj = this.z;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(1, c2204321B8x, (LifecycleOwner) obj);
        this.T = oScrollStateHelper;
        oScrollStateHelper.LIZJ(recyclerView);
    }

    @Override // X.C10BA
    public final void LLLLZLLIL(C10BH response) {
        ArrayList<C19244910Aq> sectionList;
        InterfaceC19245210At interfaceC19245210AtLIZ;
        String title;
        Intrinsics.checkNotNullParameter(response, "response");
        C10CN.LIZIZ.clear();
        C2204321B8x c2204321B8x = this.U;
        c2204321B8x.getClass();
        String str = "";
        c2204321B8x.LIZIZ = "";
        this.U.LIZJ = -1;
        ChannelPageResponse channelPageResponseLIZ = response.LIZ.LIZ();
        if (channelPageResponseLIZ != null && (sectionList = channelPageResponseLIZ.getSectionList()) != null) {
            C19244910Aq c19244910Aq = (C19244910Aq) CollectionsKt___CollectionsKt.last((List) sectionList);
            if (c19244910Aq.LJIIJJI() == PadChannelSectionType.HIGHLIGHT_FEED.getType() || c19244910Aq.LJIIJJI() == PadChannelSectionType.FEED.getType()) {
                C19244510Am c19244510AmLJIIIIZZ = c19244910Aq.LJIIIIZZ();
                if (c19244510AmLJIIIIZZ != null && (interfaceC19245210AtLIZ = c19244510AmLJIIIIZZ.LIZ()) != null && (title = interfaceC19245210AtLIZ.getTitle()) != null) {
                    str = title;
                }
                C10CN.LJ = str;
                C10CB c10cb = (C10CB) this.W.getValue();
                if (c10cb != null) {
                    c10cb.fn(str);
                }
            }
        }
        super.LLLLZLLIL(response);
    }

    @Override // X.C10B4, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        ArrayList<C19244910Aq> sectionList;
        ArrayList<C19244910Aq> sectionList2;
        C19244910Aq c19244910Aq;
        int iLJIIJJI = 0;
        if (i < 0) {
            return 0;
        }
        ChannelPageResponse channelPageResponse = this.A;
        if (channelPageResponse != null) {
            channelPageResponse.getSectionList();
        }
        ChannelPageResponse channelPageResponse2 = this.A;
        if (channelPageResponse2 != null && (sectionList = channelPageResponse2.getSectionList()) != null) {
            if (i < sectionList.size()) {
                ChannelPageResponse channelPageResponse3 = this.A;
                if (channelPageResponse3 != null && (sectionList2 = channelPageResponse3.getSectionList()) != null && (c19244910Aq = sectionList2.get(i)) != null) {
                    iLJIIJJI = c19244910Aq.LJIIJJI();
                }
                i = (i * 10000) + iLJIIJJI;
                if (!this.Q.contains(Integer.valueOf(i))) {
                    this.x.getRecycledViewPool().setMaxRecycledViews(i, 1);
                }
            } else {
                return 1008611;
            }
        }
        return i;
    }

    public final void LLLLZLLLI(Fragment fragment) {
        MutableStateFlow mutableStateFlowKo;
        Flow flowOnEach;
        MutableStateFlow mutableStateFlowBt;
        Flow flowOnEach2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String strLIZ = C10CL.LIZ(this.v, this.F);
        C10CB c10cb = (C10CB) this.W.getValue();
        if (c10cb != null) {
            c10cb.setEnterFrom(strLIZ);
        }
        C10CB c10cb2 = (C10CB) this.W.getValue();
        if (c10cb2 != null) {
            c10cb2.uK0(strLIZ);
        }
        C09JB c09jbLJII = LVTServiceImpl.LJJI().LJII(fragment);
        if (c09jbLJII != null) {
            Flow flowOnEach3 = FlowKt.onEach(c09jbLJII.mQ(), new PadCinemaHighlightWrapperAdapter$initItemCollectObserver$1$1(this, null));
            Lifecycle lifecycle = fragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            CoroutinesUitlsKt.LIZIZ(flowOnEach3, LifecycleKt.getCoroutineScope(lifecycle));
        }
        C10CC c10ccLJIJ = LVTServiceImpl.LJJI().LJIJ(fragment);
        if (c10ccLJIJ != null && (mutableStateFlowBt = c10ccLJIJ.bt()) != null && (flowOnEach2 = FlowKt.onEach(mutableStateFlowBt, new PadCinemaHighlightWrapperAdapter$initRefreshFocusObserver$1(this, null))) != null) {
            Lifecycle lifecycle2 = fragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            CoroutinesUitlsKt.LIZIZ(flowOnEach2, LifecycleKt.getCoroutineScope(lifecycle2));
        }
        C10CC c10ccLJIJ2 = LVTServiceImpl.LJJI().LJIJ(fragment);
        if (c10ccLJIJ2 != null && (mutableStateFlowKo = c10ccLJIJ2.ko()) != null && (flowOnEach = FlowKt.onEach(mutableStateFlowKo, new PadCinemaHighlightWrapperAdapter$initHighLightItemPlayCompleteObserver$1(this, null))) != null) {
            Lifecycle lifecycle3 = fragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
            CoroutinesUitlsKt.LIZIZ(flowOnEach, LifecycleKt.getCoroutineScope(lifecycle3));
        }
    }

    @Override // X.C10B4, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        ViewGroup frameLayout;
        if (i == 1008611) {
            InterfaceC2392009It interfaceC2392009It = (InterfaceC2392009It) this.V.getValue();
            if (interfaceC2392009It != null) {
                if (viewGroup == null) {
                    frameLayout = new FrameLayout(this.z);
                } else {
                    frameLayout = viewGroup;
                }
                C09L0 c09l0LIZJ = interfaceC2392009It.LIZJ(frameLayout, C10CN.LIZ, this);
                if (c09l0LIZJ != null) {
                    return c09l0LIZJ;
                }
            }
            return super.onCreateBasicViewHolder(viewGroup, i);
        }
        return super.onCreateBasicViewHolder(viewGroup, i);
    }

    @Override // X.C10B4, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        if (viewHolder instanceof C09L0) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            Pair<Float, Float> pairLIZJ = C192414109h.LIZJ(DuxWindowAdaptManager.LJIIIZ());
            C09L0 c09l0 = (C09L0) viewHolder;
            View view = c09l0.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            float fFloatValue4 = 0.0f;
            if (pairLIZJ != null) {
                fFloatValue = pairLIZJ.getFirst().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int i2 = (int) fFloatValue;
            if (pairLIZJ != null) {
                fFloatValue2 = pairLIZJ.getSecond().floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            int i3 = (int) fFloatValue2;
            if (layoutParams.width != i2 || layoutParams.height != i3) {
                if (pairLIZJ != null) {
                    fFloatValue3 = pairLIZJ.getFirst().floatValue();
                } else {
                    fFloatValue3 = 0.0f;
                }
                layoutParams.width = (int) fFloatValue3;
                if (pairLIZJ != null) {
                    fFloatValue4 = pairLIZJ.getSecond().floatValue();
                }
                layoutParams.height = (int) fFloatValue4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            int i4 = i - this.E;
            ArrayList<InterfaceC2383809Fp> arrayList = this.f3886X;
            if (arrayList != null) {
                if (i4 < arrayList.size() && i4 >= 0) {
                    Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> pair = this.S;
                    if (pair != null && Intrinsics.areEqual(pair.getFirst(), viewHolder)) {
                        if (pair.getSecond().isEmpty()) {
                            InterfaceC2392009It interfaceC2392009It = (InterfaceC2392009It) this.V.getValue();
                            if (interfaceC2392009It != null) {
                                InterfaceC2383809Fp interfaceC2383809Fp = arrayList.get(i4);
                                Intrinsics.checkNotNullExpressionValue(interfaceC2383809Fp, "get(...)");
                                interfaceC2392009It.LIZLLL(c09l0, interfaceC2383809Fp, i);
                                return;
                            }
                            return;
                        }
                        InterfaceC2392009It interfaceC2392009It2 = (InterfaceC2392009It) this.V.getValue();
                        if (interfaceC2392009It2 == null) {
                            return;
                        }
                        InterfaceC2383809Fp interfaceC2383809Fp2 = arrayList.get(i4);
                        Intrinsics.checkNotNullExpressionValue(interfaceC2383809Fp2, "get(...)");
                        interfaceC2392009It2.LJ(c09l0, interfaceC2383809Fp2, i, pair.getSecond());
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("position = ");
                sb.append(i);
                sb.append(",sectionHeaderSize = ");
                sb.append(this.E);
                sb.append(",highlight.size = ");
                sb.append(arrayList.size());
                sb.append(' ');
                C109X.LIZ("PadCinemaHighlightWrapperAdapter", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.S = new Pair<>(holder, payloads);
        super.onBindViewHolder(holder, i, payloads);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0vp6] */
    public C10CA(C10CJ pageKey, String str, RecyclerView recyclerView, CinemaMainDataViewModel mainViewModel, Context ctx, Fragment fragment) {
        super(pageKey, str, recyclerView, mainViewModel, ctx);
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.U = new C2204321B8x();
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(fragment, 462));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(fragment, 463));
        this.Z = new Runnable() { // from class: X.0vp6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLZ();
            }
        };
    }
}
