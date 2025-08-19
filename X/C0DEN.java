package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowCardBuyButton;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* renamed from: X.0DEN, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DEN<T> extends JediSimpleViewHolder<T> {
    public static final /* synthetic */ int h = 0;
    public final Fragment a;
    public final ProductFeedAdapter b;
    public final BaseCardDetailView c;
    public final Lazy d;
    public C0DE8 e;
    public final C339010DAq f;
    public final Function3<View, String, String, Unit> g;

    public void i2(View view, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public void attachToWindow() {
        super.attachToWindow();
        C0DE8 c0de8 = this.e;
        if (c0de8 != null) {
            this.f.LIZ(c0de8);
        }
    }

    public final ProductFeedViewModel h2() {
        return (ProductFeedViewModel) this.d.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        super.onResume();
        TimonTransmit.android_view_View_postDelayed(this.c, new Runnable(this) { // from class: X.0DF1
            public CallbackRunnable _d_p;
            public final /* synthetic */ C0DEN<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseCardDetailView baseCardDetailView;
                View view = this.a.itemView;
                if ((view instanceof BaseCardDetailView) && (baseCardDetailView = (BaseCardDetailView) view) != null) {
                    baseCardDetailView.LJI();
                }
            }
        }, 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DEN(AbstractC334310Cws fragment, ProductFeedAdapter adapter, BaseCardDetailView view) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = fragment;
        this.b = adapter;
        this.c = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, -2));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 31));
        this.f = new C339010DAq(adapter, view.getBottomBarView().getAbilityViewView());
        this.g = new ALambdaS995S0100000_7(this, (C0DEN<Object>) 13);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public void onBind(T t2, int i, List<Object> list) {
        BaseCardDetailView baseCardDetailView;
        ActivityVO activityVO;
        InflowCardBuyButton inflowCardBuyButton;
        Pair pair;
        if (list != null && (!list.isEmpty())) {
            if (list.get(0) instanceof Pair) {
                Object obj = list.get(0);
                if (!(obj instanceof Pair) || (pair = (Pair) obj) == null || pair.getFirst() == null) {
                    super.onBind(t2, i, list);
                    return;
                }
            }
            View view = this.itemView;
            if (!(view instanceof BaseCardDetailView) || (baseCardDetailView = (BaseCardDetailView) view) == null) {
                return;
            }
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
            if (objFirstOrNull instanceof ActivityVO) {
                activityVO = (ActivityVO) objFirstOrNull;
            } else {
                activityVO = null;
            }
            View childAt = baseCardDetailView.k.g.getChildAt(0);
            if (!(childAt instanceof InflowCardBuyButton) || (inflowCardBuyButton = (InflowCardBuyButton) childAt) == null) {
                return;
            }
            inflowCardBuyButton.setDepositPresaleAppointmentButtonText(activityVO);
            return;
        }
        super.onBind(t2, i, list);
    }
}
