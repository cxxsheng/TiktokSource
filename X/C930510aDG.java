package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930510aDG extends RecyclerView.Adapter<AbstractC930460aDB> implements InterfaceC930500aDF {
    public final InterfaceC931920aFX a;
    public final String b = "LivePasterAdapter";
    public final int c;
    public final List<C930450aDA> d;
    public int e;
    public InterfaceC930530aDI f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // X.InterfaceC930500aDF
    public final int getItemWidth() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC930460aDB holder = (AbstractC930460aDB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onCellShow();
    }

    public C930510aDG(InterfaceC931920aFX interfaceC931920aFX) {
        Context context;
        this.a = interfaceC931920aFX;
        if (interfaceC931920aFX != null) {
            context = interfaceC931920aFX.getContext();
        } else {
            context = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, 120.0f);
        this.c = iDip2Px;
        this.d = new ArrayList();
        this.e = iDip2Px;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC930460aDB holder = (AbstractC930460aDB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C930450aDA c930450aDA = (C930450aDA) ((ArrayList) this.d).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c930450aDA;
        holder.b = interfaceC931920aFX;
        if (c930450aDA != null && !c930450aDA.LJI) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJFF <= 0) {
                C933550aIA.LJFF = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        holder.bind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        RecyclerView.ViewHolder viewHolderBK0;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC930530aDI interfaceC930530aDI = this.f;
        if (interfaceC930530aDI != null) {
            viewHolderBK0 = interfaceC930530aDI.bK0(i, "paster");
        } else {
            viewHolderBK0 = null;
        }
        if (!(viewHolderBK0 instanceof AbstractC930460aDB)) {
            int i2 = C930440aD9.g;
            int i3 = this.e;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d23a4, parent, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams()) != null) {
                layoutParams.width = i3;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C930440aD9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
        return viewHolderBK0;
    }

    public final void LLLLIL(List<C930450aDA> newData, boolean z) {
        Context context;
        Context context2;
        Intrinsics.checkNotNullParameter(newData, "newData");
        ArrayList arrayList = (ArrayList) newData;
        if (arrayList.size() != ((ArrayList) this.d).size()) {
            if (arrayList.isEmpty()) {
                this.e = this.c;
            } else {
                InterfaceC931920aFX interfaceC931920aFX = this.a;
                Context context3 = null;
                if (interfaceC931920aFX != null) {
                    context = interfaceC931920aFX.getContext();
                } else {
                    context = null;
                }
                float screenWidth = UIUtils.getScreenWidth(context);
                float f = 2;
                InterfaceC931920aFX interfaceC931920aFX2 = this.a;
                if (interfaceC931920aFX2 != null) {
                    context2 = interfaceC931920aFX2.getContext();
                } else {
                    context2 = null;
                }
                float fDip2Px = screenWidth - (f * UIUtils.dip2Px(context2, 12.0f));
                float size = arrayList.size() - 1;
                InterfaceC931920aFX interfaceC931920aFX3 = this.a;
                if (interfaceC931920aFX3 != null) {
                    context3 = interfaceC931920aFX3.getContext();
                }
                this.e = (int) ((fDip2Px - (size * UIUtils.dip2Px(context3, 6.0f))) / arrayList.size());
            }
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(arrayList);
        if (z) {
            notifyDataSetChanged();
            C932530aGW.LJ(this.b, "notify all paster data set change");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC930460aDB holder = (AbstractC930460aDB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        if (!Intrinsics.areEqual("live_paster_partial_update", payloads.get(0))) {
            return;
        }
        C930450aDA c930450aDA = (C930450aDA) ((ArrayList) this.d).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c930450aDA;
        holder.b = interfaceC931920aFX;
        if (c930450aDA != null && !c930450aDA.LJI) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJFF <= 0) {
                C933550aIA.LJFF = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        holder.h2();
    }
}
