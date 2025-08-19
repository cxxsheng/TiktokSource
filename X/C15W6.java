package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15W6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15W6 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int p = 0;
    public final LifecycleOwner a;
    public final boolean b;
    public final Integer c;
    public RecyclerView.ViewHolder d;
    public final List<C15WD> e;
    public View.OnClickListener f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ACListenerS40S0100000_2 j;
    public Function3<? super Long, ? super Long, ? super Long, Unit> k;
    public Function1<? super Boolean, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public C1886380z4z f4190m;
    public boolean n;
    public boolean o;

    public final boolean LLLLIL() {
        HeaderBannerItemType headerBannerItemType;
        if (((ArrayList) this.e).size() <= 0) {
            return false;
        }
        C15WD c15wd = (C15WD) CollectionsKt___CollectionsKt.getOrNull(this.e, 0);
        if (c15wd != null) {
            headerBannerItemType = c15wd.LIZ;
        } else {
            headerBannerItemType = null;
        }
        if (headerBannerItemType != HeaderBannerItemType.CoverVideo) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (LLLLIL() && C1108004Ex.LIZJ != null) {
            return ((ArrayList) this.e).size() + 1;
        }
        return ((ArrayList) this.e).size() + 2;
    }

    public final void LLLLJI(RecyclerView.ViewHolder viewHolder) {
        C15WB c15wb;
        C15WB c15wb2;
        if (!Intrinsics.areEqual(viewHolder, this.d)) {
            if ((viewHolder instanceof C15W9) || (viewHolder instanceof C15WB)) {
                RecyclerView.ViewHolder viewHolder2 = this.d;
                boolean z = viewHolder2 instanceof C15W9;
                if ((viewHolder2 instanceof C15WB) && (c15wb2 = (C15WB) viewHolder2) != null) {
                    c15wb2.i2(false);
                }
                this.d = viewHolder;
                boolean z2 = viewHolder instanceof C15W9;
                if ((viewHolder instanceof C15WB) && (c15wb = (C15WB) viewHolder) != null) {
                    c15wb.i2(true);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean z;
        if (((ArrayList) this.e).isEmpty()) {
            return -1;
        }
        if ((this.n && i == getItemCount() - 1) || (i == 1 && LLLLIL())) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
        if (i == 0) {
            if (LLLLIL()) {
                return 3;
            }
        } else if (i > 0 && LLLLIL()) {
            return 0;
        }
        if (this.n && i < ((ArrayList) this.e).size()) {
            return 1;
        }
        if (this.n || i >= ((ArrayList) this.e).size() + 1) {
            return 0;
        }
        return 1;
    }

    public final void LLLLL(List<C15WD> list, boolean z) {
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(list);
        if (z) {
            notifyItemRangeChanged(0, list.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != -1 && i != 1) {
            if (i != 3) {
                int i2 = C342390DNq.b;
                C342390DNq c342390DNqLIZ = C342400DNr.LIZ(parent);
                c342390DNqLIZ.h2(Contants$InflowType.INFEED_PRODUCT);
                if (this.o) {
                    c342390DNqLIZ.itemView.setVisibility(8);
                    c342390DNqLIZ.itemView.getLayoutParams().width = 0;
                    this.o = false;
                }
                return c342390DNqLIZ;
            }
            int i3 = C15WB.a;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1886380z4z c1886380z4z = this.f4190m;
            LifecycleOwner owner = this.a;
            Integer num = this.c;
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C15WB(new C15W8(context, c1886380z4z, num), owner);
        }
        int i4 = C15W9.i;
        C1886380z4z c1886380z4z2 = this.f4190m;
        Integer num2 = this.c;
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C15W9 c15w9 = new C15W9(PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d3416, parent, false), c1886380z4z2);
        c15w9.h = num2;
        return c15w9;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[PHI: r11
      0x00e2: PHI (r11v6 int) = (r11v5 int), (r11v8 int), (r11v8 int) binds: [B:66:0x00de, B:31:0x005d, B:33:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0177  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r28, int r29) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15W6.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C15W6(LifecycleOwner owner, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        this.b = z;
        this.c = num;
        this.e = new ArrayList();
        this.j = new ACListenerS40S0100000_2(this, 4651);
    }
}
