package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabAnimHolderLeakFix;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931670aF8 extends RecyclerView.Adapter<AbstractC931660aF7> {
    public final InterfaceC931920aFX a;
    public final C931680aF9 b;
    public final String c;
    public final List<C931600aF1> d;
    public InterfaceC930530aDI e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C931600aF1) ((ArrayList) this.d).get(i)).LIZJ.getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC931660aF7 holder = (AbstractC931660aF7) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!holder.isAnimating()) {
            holder.k2();
        }
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            holder.onCellShow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC931660aF7 holder = (AbstractC931660aF7) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.i2();
        if (((Boolean) LiveTabAnimHolderLeakFix.LIZ.getValue()).booleanValue()) {
            holder.l2();
        } else {
            if (!holder.isAnimating()) {
                return;
            }
            holder.l2();
        }
    }

    public C931670aF8(InterfaceC931920aFX interfaceC931920aFX, C931680aF9 interceptorManager) {
        Intrinsics.checkNotNullParameter(interceptorManager, "interceptorManager");
        this.a = interfaceC931920aFX;
        this.b = interceptorManager;
        this.c = "LiveMainTabSkyLightAdapter";
        this.d = new ArrayList();
    }

    public final void LLLLIL(List<? extends C931600aF1> data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(data);
        if (z) {
            notifyDataSetChanged();
            C932530aGW.LJ(this.c, "notify all skylight data set change");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        RecyclerView.ViewHolder viewHolderBK0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC930530aDI interfaceC930530aDI = this.e;
        if (interfaceC930530aDI != null) {
            viewHolderBK0 = interfaceC930530aDI.bK0(i, "sky_light");
        } else {
            viewHolderBK0 = null;
        }
        if (!(viewHolderBK0 instanceof AbstractC931660aF7)) {
            AbstractC931660aF7 abstractC931660aF7LIZ = this.b.LIZ(i, parent);
            if (abstractC931660aF7LIZ == null) {
                final Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AbstractC931660aF7(context) { // from class: X.0aF4
                    @Override // X.AbstractC931660aF7
                    public final void LLJLL() {
                    }

                    @Override // X.AbstractC931660aF7
                    public final void bind() {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(new View(context));
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.itemView.setVisibility(8);
                    }
                };
            }
            return abstractC931660aF7LIZ;
        }
        return viewHolderBK0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        LiveSkyLightBizType liveSkyLightBizType;
        AbstractC931660aF7 holder = (AbstractC931660aF7) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C931600aF1 c931600aF1 = (C931600aF1) ((ArrayList) this.d).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c931600aF1;
        holder.b = interfaceC931920aFX;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType == LiveSkyLightBizType.LIVING) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJ <= 0) {
                C933550aIA.LJ = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJJJJL > 0 && !C933550aIA.LJJJJLI) {
            RunnableC931700aFB runnableC931700aFB = RunnableC931700aFB.a;
            C933550aIA.LJJJJLI = true;
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), runnableC931700aFB);
        }
        holder.bind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        LiveSkyLightBizType liveSkyLightBizType;
        AbstractC931660aF7 holder = (AbstractC931660aF7) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        if (!Intrinsics.areEqual("live_skylight_partial_update", payloads.get(0))) {
            return;
        }
        C931600aF1 c931600aF1 = (C931600aF1) ((ArrayList) this.d).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c931600aF1;
        holder.b = interfaceC931920aFX;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType == LiveSkyLightBizType.LIVING) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJ <= 0) {
                C933550aIA.LJ = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJJJJL > 0 && !C933550aIA.LJJJJLI) {
            RunnableC931700aFB runnableC931700aFB = RunnableC931700aFB.a;
            C933550aIA.LJJJJLI = true;
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), runnableC931700aFB);
        }
        holder.j2();
    }
}
