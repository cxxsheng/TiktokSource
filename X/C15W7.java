package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15W7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15W7 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public boolean b;
    public RecyclerView.ViewHolder c;
    public final List<C15WD> d;
    public View.OnClickListener e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final ACListenerS40S0100000_2 i;
    public Function3<? super Long, ? super Long, ? super Long, Unit> j;
    public Function1<? super Boolean, Unit> k;
    public C1886380z4z l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4191m;
    public boolean n;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size() + 2;
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder) {
        C15VZ c15vz;
        C15VZ c15vz2;
        if (!Intrinsics.areEqual(viewHolder, this.c)) {
            if ((viewHolder instanceof C15WA) || (viewHolder instanceof C15VZ)) {
                RecyclerView.ViewHolder viewHolder2 = this.c;
                boolean z = viewHolder2 instanceof C15WA;
                if ((viewHolder2 instanceof C15VZ) && (c15vz2 = (C15VZ) viewHolder2) != null) {
                    c15vz2.j2(false);
                }
                this.c = viewHolder;
                boolean z2 = viewHolder instanceof C15WA;
                if ((viewHolder instanceof C15VZ) && (c15vz = (C15VZ) viewHolder) != null) {
                    c15vz.j2(true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r5) {
        /*
            r4 = this;
            java.util.List<X.15WD> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            r0 = -1
            return r0
        Lc:
            boolean r0 = r4.f4191m
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L6c
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            if (r5 != r0) goto L6c
            r0 = 1
        L1a:
            r4.n = r0
            java.util.List<X.15WD> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.15WD r0 = (X.C15WD) r0
            com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType r1 = r0.LIZ
            com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType r0 = com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType.CoverVideo
            if (r1 != r0) goto L59
            r2 = 1
        L2d:
            r0 = 0
        L2e:
            if (r5 != 0) goto L38
            if (r2 == 0) goto L34
            r3 = 3
        L33:
            return r3
        L34:
            if (r0 == 0) goto L38
            r3 = 2
            return r3
        L38:
            boolean r0 = r4.f4191m
            if (r0 == 0) goto L48
            java.util.List<X.15WD> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r5 >= r0) goto L48
        L46:
            r3 = 1
            return r3
        L48:
            boolean r0 = r4.f4191m
            if (r0 != 0) goto L33
            java.util.List<X.15WD> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            int r0 = r0 + 1
            if (r5 >= r0) goto L33
            goto L46
        L59:
            r2 = 0
            java.util.List<X.15WD> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.15WD r0 = (X.C15WD) r0
            com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType r1 = r0.LIZ
            com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType r0 = com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType.LivePlayback
            if (r1 != r0) goto L2d
            r0 = 1
            goto L2e
        L6c:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15W7.getItemViewType(int):int");
    }

    public C15W7(LifecycleOwner owner, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        this.b = z;
        this.d = new ArrayList();
        this.i = new ACListenerS40S0100000_2(this, 4570);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != -1 && i != 1) {
            if (i != 2) {
                if (i != 3) {
                    int i2 = C342390DNq.b;
                    C342390DNq c342390DNqLIZ = C342400DNr.LIZ(parent);
                    c342390DNqLIZ.h2(Contants$InflowType.INFEED_PRODUCT);
                    if (this.n) {
                        c342390DNqLIZ.itemView.setVisibility(8);
                        c342390DNqLIZ.itemView.getLayoutParams().width = 0;
                        this.n = false;
                    }
                    return c342390DNqLIZ;
                }
                int i3 = C15VZ.a;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1886380z4z c1886380z4z = this.l;
                LifecycleOwner owner = this.a;
                Intrinsics.checkNotNullParameter(owner, "owner");
                return new C15VZ(new C20572115Vc(context, c1886380z4z), owner);
            }
            int i4 = C15VZ.a;
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1886380z4z c1886380z4z2 = this.l;
            LifecycleOwner owner2 = this.a;
            Intrinsics.checkNotNullParameter(owner2, "owner");
            return new C15VZ(new C20572115Vc(context2, c1886380z4z2), owner2);
        }
        int i5 = C15WA.f;
        C1886380z4z c1886380z4z3 = this.l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3447, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C15WA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1886380z4z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15W7.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
