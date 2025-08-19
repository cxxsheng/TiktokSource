package X;

import Y.ACallableS427S0100000_40;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.MarginLayoutParamsEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202438142v extends BaseAdapter<C141Y> implements C143K {
    public final List<Integer> A;
    public final boolean B;
    public Map<SecType, C202406141p> C;
    public C143G D;
    public SkylightNegativeFeedbackHelper E;
    public final C202386140v x;
    public RecyclerView y;
    public AnonymousClass1437 z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.y = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C141Y c141y = (C141Y) this.mItems.get(i);
        if (c141y != null) {
            return c141y.LIZ;
        }
        return super.getBasicItemViewType(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.B && (holder instanceof AnonymousClass1430)) {
            ((AnonymousClass1430) holder).startAnimation();
        }
        RecyclerView recyclerView = this.y;
        if (recyclerView != null) {
            childAdapterPosition = recyclerView.getChildAdapterPosition(holder.itemView);
        } else {
            childAdapterPosition = -1;
        }
        ((ArrayList) this.A).add(Integer.valueOf(childAdapterPosition));
        LLLLZIL(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C142N c142n;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof AbstractC202437142u) {
            ((AbstractC202437142u) holder).onViewRecycled();
        } else {
            if (!(holder instanceof C142N) || (doubleColorBallAnimationView = (c142n = (C142N) holder).a) == null || !doubleColorBallAnimationView.isAnimating()) {
                return;
            }
            c142n.a.stopAnimate();
            c142n.a.setProgress(0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        int childAdapterPosition;
        C142N c142n;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        RecyclerView recyclerView = this.y;
        if (recyclerView != null) {
            childAdapterPosition = recyclerView.getChildAdapterPosition(holder.itemView);
        } else {
            childAdapterPosition = -1;
        }
        if (((ArrayList) this.A).contains(Integer.valueOf(childAdapterPosition))) {
            ((ArrayList) this.A).remove(Integer.valueOf(childAdapterPosition));
        }
        if (this.B && (holder instanceof AnonymousClass1430)) {
            ((AnonymousClass1430) holder).LJJJLIIL();
        }
        if ((holder instanceof C142N) && (doubleColorBallAnimationView = (c142n = (C142N) holder).a) != null && doubleColorBallAnimationView.isAnimating()) {
            c142n.a.stopAnimate();
            c142n.a.setProgress(0.0f);
        }
    }

    public final void LLLLZIL(RecyclerView.ViewHolder holder) {
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AnonymousClass1437 anonymousClass1437 = this.z;
        if ((anonymousClass1437 == null || anonymousClass1437.getUserVisibleHint()) && (holder instanceof AbstractC202437142u)) {
            AbstractC202437142u vh = (AbstractC202437142u) holder;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if (C018A.LIZ) {
                Task.call(new ACallableS427S0100000_40(vh, 42), ThreadPoolHelper.getDefaultExecutor());
            } else {
                vh.l2();
            }
            SkylightNegativeFeedbackHelper skylightNegativeFeedbackHelper = this.E;
            if (skylightNegativeFeedbackHelper != null) {
                RecyclerView recyclerView = this.y;
                if (recyclerView != null) {
                    childAdapterPosition = recyclerView.getChildAdapterPosition(holder.itemView);
                } else {
                    childAdapterPosition = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShow: ");
                sb.append(childAdapterPosition);
                C202442142z.LIZ(StringBuilderCache.release(sb));
                if ((SkylightNegativeFeedbackHelper.LJFF & 7) != 7 && childAdapterPosition >= 0 && childAdapterPosition < ((ArrayList) skylightNegativeFeedbackHelper.LJ).size()) {
                    Object obj = ((ArrayList) skylightNegativeFeedbackHelper.LJ).get(childAdapterPosition);
                    if (((C143U) obj).LIZLLL != 0) {
                        obj = null;
                    }
                    C143U c143u = (C143U) obj;
                    if (c143u != null) {
                        c143u.LIZLLL = System.currentTimeMillis();
                    }
                }
            }
        }
    }

    @Override // X.C143K
    public final int LJLJL(int i, SecType secType) {
        Intrinsics.checkNotNullParameter(secType, "secType");
        C202406141p c202406141p = this.C.get(secType);
        if (c202406141p != null) {
            return i - c202406141p.LIZJ;
        }
        return -1;
    }

    public C202438142v(C143M listStateGetter, C202386140v skylightViewModel) {
        Intrinsics.checkNotNullParameter(listStateGetter, "listStateGetter");
        Intrinsics.checkNotNullParameter(skylightViewModel, "skylightViewModel");
        this.x = skylightViewModel;
        this.A = new ArrayList();
        this.B = true;
        this.C = new LinkedHashMap();
        setShowFooter(false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        C141R<Object> c141rLIZIZ;
        C141S c141s = this.x.p;
        if (c141s != null && (c141rLIZIZ = c141s.LIZIZ(i)) != null) {
            Intrinsics.checkNotNull(viewGroup);
            RecyclerView.ViewHolder viewHolderLJII = c141rLIZIZ.LJII(viewGroup, i, this.D);
            if (viewHolderLJII instanceof AbstractC202437142u) {
                ((AbstractC202437142u) viewHolderLJII).e = this;
            }
            return viewHolderLJII;
        }
        Intrinsics.checkNotNull(viewGroup);
        RecyclerView.ViewHolder viewHolderLIZ = C142L.LIZ(viewGroup, i, this.D, null, null);
        if (viewHolderLIZ instanceof AbstractC202437142u) {
            ((AbstractC202437142u) viewHolderLIZ).e = this;
        }
        return viewHolderLIZ;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (viewHolder instanceof AbstractC202437142u) {
            AbstractC202437142u abstractC202437142u = (AbstractC202437142u) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C141Y data = (C141Y) obj;
            abstractC202437142u.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            abstractC202437142u.c = data;
            abstractC202437142u.d = i;
            abstractC202437142u.k2();
            abstractC202437142u.h.setTextSize(11.0f);
            abstractC202437142u.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(abstractC202437142u.b, R.color.__res_0x7f060095));
            TextView textView = abstractC202437142u.h;
            try {
                Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
                Object[] objArr = new Object[1];
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = EasyReflectKt.__generateDefaultLayoutParams(textView);
                }
                objArr[0] = layoutParams;
                Object objNewInstance = constructor.newInstance(objArr);
                Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
                ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
                ((MarginLayoutParamsEnv) iLayoutParamsEnv).setMarginTop(UnitUtils.dp2px(6.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, iLayoutParamsEnv.getTarget());
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.abs14", "set3testycom", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            abstractC202437142u.m2();
            abstractC202437142u.h2();
        }
    }
}
