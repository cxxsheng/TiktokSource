package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder.CardDisplayItemViewHolder;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder.ServiceCardDisplayItemViewHolder;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder.ServiceCardNotDisplayItemViewHolder;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10rA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19417310rA extends RecyclerView.Adapter<AbstractC19417710rE> implements C0BRD {
    public static final /* synthetic */ int f = 0;
    public final List<Pair<Integer, View>> a;
    public boolean b;
    public final boolean c;
    public final List<C19417410rB> d;
    public final InterfaceC19418210rJ e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final List<Integer> LLLLIL() {
        List<Pair<Integer, View>> list = this.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<Pair<Integer, View>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().getFirst().intValue()));
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C19417410rB) ((ArrayList) this.d).get(i)).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC19417710rE holder = (AbstractC19417710rE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.i2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC19417710rE holder = (AbstractC19417710rE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.j2();
    }

    public final void LLLLLIL(List<? extends Pair<Integer, ? extends View>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(items);
        LLLLL(this.a, this.b);
    }

    public C19417310rA(C19413610qZ builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = new ArrayList();
        this.b = builder.LIZIZ;
        this.c = builder.LIZJ;
        this.d = new ArrayList();
        this.e = builder.LIZ;
    }

    public final String LLLLJI(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(((ArrayList) this.a).size());
        sb.append('-');
        Iterator it = ((ArrayList) this.a).iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (((Number) ((Pair) it.next()).getFirst()).intValue() == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        sb.append(i2 + 1);
        return sb.toString();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC19417710rE holder = (AbstractC19417710rE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C19417410rB) ((ArrayList) this.d).get(i));
    }

    @Override // X.C0BRD
    public final void LLFII(int i, int i2) {
        Pair<Integer, View> pair;
        C19417410rB c19417410rB;
        Pair<Integer, View> pair2;
        InterfaceC19418210rJ interfaceC19418210rJ;
        C19417410rB c19417410rB2 = (C19417410rB) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c19417410rB2 != null && (pair = c19417410rB2.LIZJ) != null && (c19417410rB = (C19417410rB) CollectionsKt___CollectionsKt.getOrNull(this.d, i2)) != null && (pair2 = c19417410rB.LIZJ) != null && (interfaceC19418210rJ = this.e) != null) {
            interfaceC19418210rJ.LIZLLL(pair.getFirst().intValue(), pair2.getFirst().intValue());
        }
    }

    public final void LLLLL(List<? extends Pair<Integer, ? extends View>> list, boolean z) {
        final ArrayList arrayList = new ArrayList();
        if (this.c) {
            if (((ArrayList) this.a).isEmpty()) {
                if (z) {
                    arrayList.add(new C19417410rB(3, true, 12));
                } else {
                    arrayList.add(new C19417410rB(4, false, 12));
                }
            } else {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C19417410rB(0, z, (Pair) it.next(), this.e));
                }
            }
        } else {
            Iterator it2 = ((ArrayList) this.a).iterator();
            while (it2.hasNext()) {
                arrayList.add(new C19417410rB(1, z, (Pair) it2.next(), this.e));
            }
        }
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.d);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(arrayList);
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.10rD
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return arrayList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return mutableList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(mutableList.get(i), arrayList.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                if (mutableList.get(i).LIZIZ != arrayList.get(i2).LIZIZ) {
                    return new Object();
                }
                return super.getChangePayload(i, i2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Integer first;
                if (mutableList.get(i).LIZ == arrayList.get(i2).LIZ) {
                    Pair<Integer, View> pair = mutableList.get(i).LIZJ;
                    Integer first2 = null;
                    if (pair != null) {
                        first = pair.getFirst();
                    } else {
                        first = null;
                    }
                    Pair<Integer, View> pair2 = arrayList.get(i2).LIZJ;
                    if (pair2 != null) {
                        first2 = pair2.getFirst();
                    }
                    if (Intrinsics.areEqual(first, first2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }).dispatchUpdatesTo(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v30, types: [T, java.lang.Integer] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        return new CardDisplayItemViewHolder(new FrameLayout(parent.getContext()));
                    }
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    FrameLayout frameLayout = new FrameLayout(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    TextView textView = new TextView(context);
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f116d68);
                    callScope.setHasMatched(true);
                    DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f116d6a);
                    }
                    textView.setText(context.getString(((Number) callScope.getCallResult().value).intValue()));
                    textView.setGravity(17);
                    textView.setTextSize(2, 13.0f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                    frameLayout.addView(textView);
                    return new C19417810rF(frameLayout);
                }
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                FrameLayout frameLayout2 = new FrameLayout(context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                TextView textView2 = new TextView(context2);
                textView2.setText(context2.getString(R.string.__res_0x7f116d69));
                textView2.setGravity(17);
                textView2.setTextSize(2, 13.0f);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060198));
                frameLayout2.addView(textView2);
                textView2.setBackground(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08515d));
                frameLayout2.setLayerType(1, null);
                return new C19417910rG(frameLayout2);
            }
            FrameLayout frameLayout3 = new FrameLayout(parent.getContext());
            frameLayout3.setClipChildren(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new ViewGroup.LayoutParams(-2, -2));
            return new ServiceCardNotDisplayItemViewHolder(frameLayout3);
        }
        FrameLayout frameLayout4 = new FrameLayout(parent.getContext());
        frameLayout4.setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, new ViewGroup.LayoutParams(-2, -2));
        return new ServiceCardDisplayItemViewHolder(frameLayout4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC19417710rE holder = (AbstractC19417710rE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (CollectionsKt___CollectionsKt.getOrNull(payloads, 0) != null) {
            holder.k2((C19417410rB) ((ArrayList) this.d).get(i));
        } else {
            super.onBindViewHolder(holder, i, payloads);
        }
    }
}
