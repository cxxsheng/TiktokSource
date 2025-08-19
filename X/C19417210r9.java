package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder.CardDisplayItemViewHolder;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.viewholder.CardNotDisplayItemViewHolder;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;

/* renamed from: X.10r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19417210r9 extends RecyclerView.Adapter<AbstractC19417710rE> implements C0BRD, InterfaceC19416810r5, InterfaceC19416210qz {
    public static final /* synthetic */ int j = 0;
    public final List<Pair<Integer, View>> a;
    public final List<Pair<Integer, View>> b;
    public boolean c;
    public final List<C19417410rB> d;
    public final InterfaceC19418210rJ e;
    public int f;
    public final RecyclerView g;
    public IntRange h;
    public IntRange i;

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

    public C19417210r9(C19413510qY builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = builder.LIZIZ;
        this.d = new ArrayList();
        this.e = builder.LIZJ;
        this.f = -1;
        this.g = builder.LIZ;
    }

    @Override // X.InterfaceC19416210qz
    public final int LJJLIIIJ(int i) {
        int spanCount;
        GridLayoutManager gridLayoutManager;
        if (i == -1) {
            return -1;
        }
        RecyclerView recyclerView = this.g;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            spanCount = gridLayoutManager.getSpanCount();
        } else {
            spanCount = 4;
        }
        if (((C19417410rB) ((ArrayList) this.d).get(i)).LIZ == 0) {
            return i % spanCount;
        }
        if (((C19417410rB) ((ArrayList) this.d).get(i)).LIZ != 1) {
            return -1;
        }
        return ((i - this.f) - 1) % spanCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC19417710rE holder = (AbstractC19417710rE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C19417410rB) ((ArrayList) this.d).get(i));
    }

    @Override // X.InterfaceC19416810r5
    public final int LJJZZIII(int i, int i2) {
        if (((C19417410rB) ((ArrayList) this.d).get(i)).LIZ != 2 && ((C19417410rB) ((ArrayList) this.d).get(i)).LIZ != 3 && ((C19417410rB) ((ArrayList) this.d).get(i)).LIZ != 4) {
            return 1;
        }
        return i2;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0AuT, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v35, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v45, types: [T, java.lang.Integer] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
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
                        callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f116d61);
                        callScope.setHasMatched(true);
                        DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f116d63);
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
                    textView2.setText(context2.getString(R.string.__res_0x7f116d62));
                    textView2.setGravity(17);
                    textView2.setTextSize(2, 13.0f);
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060198));
                    frameLayout2.addView(textView2);
                    textView2.setBackground(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08515d));
                    frameLayout2.setLayerType(1, null);
                    return new C19417910rG(frameLayout2);
                }
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final FrameLayout frameLayout3 = new FrameLayout(context3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new ViewGroup.LayoutParams(-1, -2));
                TextView textView3 = new TextView(context3);
                textView3.setText(context3.getString(R.string.__res_0x7f116d6b));
                textView3.setTextSize(2, 13.0f);
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.TextSecondary));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.gravity = 8388627;
                frameLayout3.addView(textView3, layoutParams);
                return new AbstractC19417710rE(frameLayout3) { // from class: X.10rH
                    public final View a;

                    @Override // X.AbstractC19417710rE
                    public final void h2(C19417410rB model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(frameLayout3);
                        Intrinsics.checkNotNullParameter(frameLayout3, "itemView");
                        this.a = frameLayout3;
                    }
                };
            }
            final Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ?? r1 = new FrameLayout(context4) { // from class: X.0AuT
                @Override // android.view.ViewGroup, android.view.ViewManager
                public final void removeView(View view) {
                    RemoveViewLancet.addHookInfoIfEnabled(this, view);
                    super.removeView(view);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context4, null, 0);
                    Intrinsics.checkNotNullParameter(context4, "context");
                }

                @Override // android.view.ViewGroup, android.view.View
                public final boolean dispatchTouchEvent(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    return super.dispatchTouchEvent(ev);
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.CustomFrameLayout", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_CustomFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            r1.setClipChildren(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, new ViewGroup.LayoutParams(-2, -2));
            return new CardNotDisplayItemViewHolder(r1);
        }
        final Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        FrameLayout frameLayout4 = new FrameLayout(context5) { // from class: X.0AuT
            @Override // android.view.ViewGroup, android.view.ViewManager
            public final void removeView(View view) {
                RemoveViewLancet.addHookInfoIfEnabled(this, view);
                super.removeView(view);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context5, null, 0);
                Intrinsics.checkNotNullParameter(context5, "context");
            }

            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                return super.dispatchTouchEvent(ev);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.CustomFrameLayout", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_CustomFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        frameLayout4.setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, new ViewGroup.LayoutParams(-2, -2));
        return new CardDisplayItemViewHolder(frameLayout4);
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

    public final void LLLLJI(List<? extends Pair<Integer, ? extends View>> list, List<? extends Pair<Integer, ? extends View>> list2, boolean z) {
        final ArrayList arrayList = new ArrayList();
        this.h = CollectionsKt__CollectionsKt.getIndices(list);
        ArrayList arrayList2 = (ArrayList) list;
        if (arrayList2.isEmpty()) {
            if (z) {
                arrayList.add(new C19417410rB(3, true, 12));
            } else {
                arrayList.add(new C19417410rB(4, false, 12));
            }
        } else {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(new C19417410rB(0, z, (Pair) it.next(), this.e));
            }
        }
        ArrayList arrayList3 = (ArrayList) list2;
        if (!arrayList3.isEmpty() || z) {
            this.f = arrayList.size();
            arrayList.add(new C19417410rB(2, z, 12));
        }
        this.i = CollectionsKt__CollectionsKt.getIndices(arrayList3);
        if (!arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new C19417410rB(1, z, (Pair) it2.next(), this.e));
            }
        }
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.d);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(arrayList);
        DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.10rC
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
}
