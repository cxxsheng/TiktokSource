package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1380705Lu extends BaseAdapter<InterfaceC1381205Lz> {
    public Function0<Unit> A;
    public Function0<Unit> x;
    public Function0<Unit> y;
    public Function1<? super C1016000cR9, Unit> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (C410370FwG.LIZ(this.mItems) || i >= this.mItems.size() || this.mItems.get(i) == null) {
            return 0;
        }
        return ((InterfaceC1381205Lz) this.mItems.get(i)).getType();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1380805Lv abstractC1380805Lv;
        if (!C410370FwG.LIZ(this.mItems) && i < this.mItems.size() && (viewHolder instanceof AbstractC1380805Lv) && (abstractC1380805Lv = (AbstractC1380805Lv) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            abstractC1380805Lv.h2((InterfaceC1381205Lz) obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(final ViewGroup viewGroup, int i) {
        final Context applicationContext;
        AbstractC1380805Lv c1380505Ls;
        if (viewGroup == null || (applicationContext = viewGroup.getContext()) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        c1380505Ls = new AbstractC1380805Lv<C16NN>(applicationContext) { // from class: X.05Lw
                            @Override // X.AbstractC1380805Lv
                            public final void i2() {
                            }

                            @Override // X.AbstractC1380805Lv
                            public final /* bridge */ /* synthetic */ void h2(InterfaceC1381205Lz interfaceC1381205Lz) {
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(new View(applicationContext));
                                Intrinsics.checkNotNullParameter(applicationContext, "ctx");
                            }
                        };
                    } else {
                        c1380505Ls = new AbstractC1380805Lv<C16NO>(applicationContext, viewGroup) { // from class: X.05Lt
                            @Override // X.AbstractC1380805Lv
                            public final void i2() {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3n2_res_0x7f0ac091);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                                }
                            }

                            @Override // X.AbstractC1380805Lv
                            public final /* bridge */ /* synthetic */ void h2(InterfaceC1381205Lz interfaceC1381205Lz) {
                            }

                            /* JADX WARN: Illegal instructions before constructor call */
                            {
                                Intrinsics.checkNotNullParameter(applicationContext, "ctx");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(applicationContext), R.layout.__res_0x7f0d4588, viewGroup, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            }
                        };
                    }
                } else {
                    c1380505Ls = new C1380405Lr(applicationContext, viewGroup, this.A);
                }
            } else {
                C1381005Lx c1381005Lx = new C1381005Lx(applicationContext, viewGroup);
                c1381005Lx.c = this.x;
                c1380505Ls = c1381005Lx;
            }
        } else {
            c1380505Ls = new C1380505Ls(applicationContext, viewGroup, this.z);
        }
        c1380505Ls.i2();
        c1380505Ls.a = this.y;
        return c1380505Ls;
    }
}
