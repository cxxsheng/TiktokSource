package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BS extends C10BO {
    public final Context f;
    public C19244910Aq g;
    public C19244910Aq h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final RecyclerView k;
    public final RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3882m;

    @Override // X.C10BO
    public final void k2() {
        boolean z;
        C19244510Am c19244510AmLJIIIIZZ;
        C19244510Am c19244510AmLJIIIIZZ2;
        int iIntValue;
        RecyclerView.Adapter adapter;
        C19244910Aq c19244910Aq = this.g;
        int iIntValue2 = 0;
        if (c19244910Aq != null && !c19244910Aq.LJIIIZ) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView.Adapter adapter2 = null;
        if (z) {
            if (c19244910Aq != null) {
                c19244910Aq.LJIIIZ = true;
            }
            if (c19244910Aq != null) {
                c19244510AmLJIIIIZZ2 = c19244910Aq.LJIIIIZZ();
            } else {
                c19244510AmLJIIIIZZ2 = null;
            }
            String strLIZ = C19243510Ac.LIZ(c19244510AmLJIIIIZZ2);
            Integer num = this.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            C19248510Ca.LIZIZ(strLIZ, iIntValue);
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            } else {
                adapter = null;
            }
            C10BT c10bt = (C10BT) adapter;
            if (c10bt != null) {
                c10bt.LLLLJI();
            }
        }
        C19244910Aq c19244910Aq2 = this.h;
        if (c19244910Aq2 != null && !c19244910Aq2.LJIIIZ) {
            c19244910Aq2.LJIIIZ = true;
            if (c19244910Aq2 != null) {
                c19244510AmLJIIIIZZ = c19244910Aq2.LJIIIIZZ();
            } else {
                c19244510AmLJIIIIZZ = null;
            }
            String strLIZ2 = C19243510Ac.LIZ(c19244510AmLJIIIIZZ);
            Integer num2 = this.c;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            C19248510Ca.LIZIZ(strLIZ2, iIntValue2);
            RecyclerView recyclerView2 = this.k;
            if (recyclerView2 != null) {
                adapter2 = recyclerView2.getAdapter();
            }
            C10BT c10bt2 = (C10BT) adapter2;
            if (c10bt2 != null) {
                c10bt2.LLLLJI();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10BS(Context context, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = context;
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sxr);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jq2);
        this.k = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n9__res_0x7f0a5f2b);
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d7u);
        this.f3882m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_y_res_0x7f0a2c80);
    }

    public final void l2(RecyclerView recyclerView, final C19244910Aq c19244910Aq, DmtTextView dmtTextView, RecyclerView recyclerView2) {
        Integer numValueOf;
        int iMin;
        int iI2;
        dmtTextView.setText(C19243510Ac.LIZ(c19244910Aq.LJIIIIZZ()));
        int iI22 = C10BO.i2(32);
        int itemDecorationCount = recyclerView2.getItemDecorationCount();
        final int iIntValue = 0;
        for (int i = 0; i < itemDecorationCount; i++) {
            recyclerView2.removeItemDecorationAt(i);
        }
        Lazy lazy = PadUiUtil.LIZ;
        if (PadUiUtil.LIZJ(this.f)) {
            C19245410Av c19245410AvLIZLLL = c19244910Aq.LIZLLL();
            if (c19245410AvLIZLLL != null) {
                numValueOf = Integer.valueOf(c19245410AvLIZLLL.LIZIZ());
            } else {
                return;
            }
        } else {
            C19245410Av c19245410AvLIZLLL2 = c19244910Aq.LIZLLL();
            if (c19245410AvLIZLLL2 != null) {
                numValueOf = Integer.valueOf(c19245410AvLIZLLL2.LIZLLL());
            } else {
                return;
            }
        }
        if (numValueOf != null) {
            C19245410Av c19245410AvLIZLLL3 = c19244910Aq.LIZLLL();
            if (c19245410AvLIZLLL3 != null) {
                iI2 = C10BO.i2(Integer.valueOf(c19245410AvLIZLLL3.LJFF()));
                iMin = C10BO.i2(Integer.valueOf(c19245410AvLIZLLL3.LIZJ()));
            } else {
                iMin = 0;
                iI2 = 0;
            }
            int measuredWidth = (recyclerView.getMeasuredWidth() / 2) - iI22;
            int iI23 = C10BO.i2(82);
            while (numValueOf.intValue() * iI23 > measuredWidth) {
                numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("measuredWidth=");
            sb.append(recyclerView.getMeasuredWidth());
            sb.append(", marginSize=");
            sb.append(iI22);
            sb.append(", maxWidth=");
            sb.append(measuredWidth);
            sb.append(", rowCount=");
            sb.append(numValueOf);
            C109X.LIZLLL("MiniGameTwoRowSection", StringBuilderCache.release(sb));
            if (numValueOf.intValue() < 1) {
                numValueOf = 1;
            }
            if (numValueOf.intValue() > 1) {
                iMin = Math.min((measuredWidth - (numValueOf.intValue() * iI23)) / (numValueOf.intValue() - 1), iMin);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rowCount=");
            sb2.append(numValueOf);
            sb2.append(", cardPadding=");
            sb2.append(iMin);
            C109X.LIZLLL("MiniGameTwoRowSection", StringBuilderCache.release(sb2));
            if (numValueOf.intValue() * (iI23 + iMin) > measuredWidth) {
                this.f3882m.setVisibility(4);
            }
            recyclerView2.setLayoutManager(new GridLayoutManager(this.f, numValueOf.intValue()));
            recyclerView2.addItemDecoration(new C1411705Xs(iMin, iI2));
            final int iIntValue2 = numValueOf.intValue();
            final Context context = this.f;
            Integer num = this.c;
            if (num != null) {
                iIntValue = num.intValue();
            }
            recyclerView2.setAdapter(new C10BT(iIntValue2, iIntValue, context, c19244910Aq) { // from class: X.10BW
                public final int d;
                public final C19244910Aq e;
                public final int f;

                @Override // X.C10BT
                public final int LLLLIL() {
                    return this.f;
                }

                @Override // X.C10BT, androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    int size;
                    ArrayList<C19244810Ap> arrayListLIZJ = this.e.LIZJ();
                    if (arrayListLIZJ != null) {
                        size = arrayListLIZJ.size();
                    } else {
                        size = 0;
                    }
                    return Math.min(size, this.d);
                }

                @Override // X.C10BT, androidx.recyclerview.widget.RecyclerView.Adapter
                public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                    onBindViewHolder((C10BY) viewHolder, i2);
                }

                @Override // X.C10BT
                /* renamed from: LLLLL */
                public final void onBindViewHolder(C10BY holder, int i2) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onBindViewHolder(holder, i2);
                    DmtTextView dmtTextView2 = holder.f;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(8);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c19244910Aq, 0, iIntValue);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(c19244910Aq, "section");
                    this.d = iIntValue2;
                    this.e = c19244910Aq;
                    this.f = iIntValue;
                }
            });
        }
    }
}
