package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OJ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<? super BdpPoiInfo, Unit> a;
    public final int b;
    public final int c;
    public final int d;
    public boolean e;
    public final boolean f;
    public BdpPoiInfo g;
    public BdpPoiInfo h;
    public List<? extends BdpPoiInfo> i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.i.isEmpty()) {
            if (this.e) {
                return 1;
            }
            return 0;
        }
        return this.i.size() + (this.e ? 1 : 0) + (this.f ? 1 : 0);
    }

    public final void checkAndAutoSelect() {
        if (Intrinsics.areEqual(this.g, this.h) || CollectionsKt___CollectionsKt.contains(this.i, this.h)) {
            return;
        }
        BdpPoiInfo bdpPoiInfo = this.g;
        if (!Intrinsics.areEqual(this.h, bdpPoiInfo)) {
            this.h = bdpPoiInfo;
            notifyDataSetChanged();
            BdpPoiInfo bdpPoiInfo2 = this.h;
            if (bdpPoiInfo2 != null) {
                Function1<? super BdpPoiInfo, Unit> function1 = this.a;
                Intrinsics.checkNotNull(bdpPoiInfo2);
                function1.invoke(bdpPoiInfo2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean z = this.e;
        if (z && i == 0) {
            return this.b;
        }
        int i2 = i - (z ? 1 : 0);
        if (i2 >= 0 && i2 < this.i.size()) {
            return this.c;
        }
        return this.d;
    }

    public C08OJ(Function1<? super BdpPoiInfo, Unit> selectPoiChangeListener) {
        Intrinsics.checkNotNullParameter(selectPoiChangeListener, "selectPoiChangeListener");
        this.a = selectPoiChangeListener;
        this.b = 2;
        this.c = 3;
        this.d = 4;
        this.f = true;
        BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
        this.g = bdpPoiInfo;
        this.h = bdpPoiInfo;
        this.i = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = this.e;
        if (z && i == 0 && (holder instanceof C08OI)) {
            ((C08OI) holder).h2(this.g);
            return;
        }
        int i2 = i - (z ? 1 : 0);
        if (i2 < 0 || i2 >= this.i.size() || !(holder instanceof C08OI)) {
            return;
        }
        ((C08OI) holder).h2(this.i.get(i - (this.e ? 1 : 0)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.b) {
            return new C08OI(this, parent);
        }
        if (i == this.c) {
            return new C08OI(this, parent);
        }
        if (i == this.d) {
            return new RecyclerView.ViewHolder(parent) { // from class: X.08OK
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d257a, parent, false));
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }
            };
        }
        return new RecyclerView.ViewHolder(parent) { // from class: X.08OK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d257a, parent, false));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }
}
