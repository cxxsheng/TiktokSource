package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.innerflow.holder.ECWindowInnerFlowFooterHolder;
import com.bytedance.android.window.shop.innerflow.holder.factory.ECShopInnerFlowHolderFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608070NmM extends AbstractC598910NUg<AbstractC608080NmN<? extends AbstractC608220Nmb>> {
    public final Activity b;
    public final Function0<Unit> c;
    public final List<AbstractC608220Nmb> d;
    public ECWindowInnerFlowFooterHolder e;
    public boolean f;

    @Override // X.AbstractC598910NUg
    public final int getBasicItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final void LLLLJI(FooterStatus footerStatus) {
        Intrinsics.checkNotNullParameter(footerStatus, "footerStatus");
        ECWindowInnerFlowFooterHolder eCWindowInnerFlowFooterHolder = this.e;
        if (eCWindowInnerFlowFooterHolder != null) {
            eCWindowInnerFlowFooterHolder.j2(footerStatus);
        }
    }

    @Override // X.AbstractC598910NUg
    public final int getBasicItemViewType(int i) {
        return ((AbstractC608220Nmb) ((ArrayList) this.d).get(i)).a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC608080NmN holder = (AbstractC608080NmN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.i2();
    }

    @Override // X.AbstractC598910NUg
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECWindowInnerFlowFooterHolder eCWindowInnerFlowFooterHolder = new ECWindowInnerFlowFooterHolder(context);
        this.e = eCWindowInnerFlowFooterHolder;
        return eCWindowInnerFlowFooterHolder;
    }

    public C608070NmM(FragmentActivity activity, Function0 firstBindCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(firstBindCallback, "firstBindCallback");
        this.b = activity;
        this.c = firstBindCallback;
        this.d = new ArrayList();
    }

    @Override // X.AbstractC598910NUg
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        AbstractC608080NmN<? extends AbstractC608220Nmb> abstractC608080NmNInvoke;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Map<Integer, Function1<Activity, AbstractC608080NmN<? extends AbstractC608220Nmb>>> map = ECShopInnerFlowHolderFactory.LIZ;
        Activity activity = this.b;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Function1<Activity, AbstractC608080NmN<? extends AbstractC608220Nmb>> function1 = ECShopInnerFlowHolderFactory.LIZ.get(Integer.valueOf(i));
        if (function1 == null || (abstractC608080NmNInvoke = function1.invoke(activity)) == null) {
            final View view = new View(activity);
            return new AbstractC608080NmN<C612950NuE>(view) { // from class: X.0NmI
                @Override // X.AbstractC608080NmN
                public final void i2() {
                }

                @Override // X.AbstractC608080NmN
                public final void h2(AbstractC608220Nmb vo) {
                    Intrinsics.checkNotNullParameter(vo, "vo");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view, null);
                    Intrinsics.checkNotNullParameter(view, "view");
                }
            };
        }
        return abstractC608080NmNInvoke;
    }

    @Override // X.AbstractC598910NUg
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC608080NmN holder = (AbstractC608080NmN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC608220Nmb vo = (AbstractC608220Nmb) ((ArrayList) this.d).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(vo, "vo");
        vo.b.LIZIZ(AbstractC608220Nmb.c, Integer.valueOf(holder.getLayoutPosition()));
        holder.h2(vo);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!this.f) {
            this.f = true;
            TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0NmO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.invoke();
                }
            });
        }
    }
}
