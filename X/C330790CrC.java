package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ScrollContainerFooter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330790CrC extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C330900CrN a;
    public final InterfaceC330420Cqb b;
    public final RecyclerView c;
    public final List<HeaderContentModel> d;
    public ScrollContainerFooter e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        int size = ((ArrayList) this.d).size();
        if (this.e != null) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C330680Cr1) {
            LLLLIL(holder, (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(this.d, holder.getAdapterPosition()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < ((ArrayList) this.d).size()) {
            HeaderMediaModel media = ((HeaderContentModel) ((ArrayList) this.d).get(i)).getMedia();
            if (media != null && media.getVideo() != null) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0 && i != 1) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final C330800CrD c330800CrD = new C330800CrD(context, this.b, this.a);
            return new RecyclerView.ViewHolder(c330800CrD) { // from class: X.0CrH
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c330800CrD);
                    Intrinsics.checkNotNullParameter(c330800CrD, "itemView");
                }
            };
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final C330880CrL c330880CrL = new C330880CrL(context2, this.b, this.a);
        return new RecyclerView.ViewHolder(c330880CrL) { // from class: X.0Cr1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c330880CrL);
                Intrinsics.checkNotNullParameter(c330880CrL, "itemView");
            }
        };
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder, HeaderContentModel headerContentModel) {
        int iIntValue;
        RoundedFrameLayout roundedFrameLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        if (!(viewHolder.itemView instanceof C330800CrD) && headerContentModel != null) {
            boolean z = !this.b.isExpanded();
            Object tag = viewHolder.itemView.getTag();
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = this.a.LJIIJJI(iIntValue, z);
                marginLayoutParams.height = this.a.LJ(iIntValue, z);
                marginLayoutParams.leftMargin = this.a.LJI(iIntValue, z);
                marginLayoutParams.rightMargin = this.a.LJII(iIntValue, z);
                marginLayoutParams.topMargin = this.a.LJIIIZ(iIntValue, null, z);
                marginLayoutParams.bottomMargin = this.a.LIZLLL(iIntValue, null, z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
            }
            View view = viewHolder.itemView;
            if ((view instanceof C330880CrL) && (roundedFrameLayout = (RoundedFrameLayout) view) != null) {
                roundedFrameLayout.setRadius(this.a.LJIIIIZZ(iIntValue, z));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9 instanceof X.C330680Cr1
            r4 = 0
            if (r0 == 0) goto L2b
            java.util.List<com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel> r0 = r8.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r10)
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r2 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel) r2
            android.view.View r1 = r9.itemView
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.ItemView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0CrL r1 = (X.C330880CrL) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1.setTag(r0)
            r1.LJIIIZ(r10, r4, r2)
            r8.LLLLIL(r9, r2)
        L2a:
            return
        L2b:
            boolean r0 = r9 instanceof X.C330840CrH
            if (r0 == 0) goto L2a
            android.view.View r3 = r9.itemView
            boolean r0 = r3 instanceof X.C330800CrD
            if (r0 == 0) goto L2a
            X.0CrD r3 = (X.C330800CrD) r3
            if (r3 == 0) goto L2a
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.ScrollContainerFooter r0 = r8.e
            if (r0 == 0) goto L7a
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel r7 = r0.getSlice()
            if (r7 == 0) goto L7b
            com.bytedance.android.ecom.arch.slice.ISlice r0 = r7.getGeckoSlice()
        L47:
            r6 = -1
            r5 = -2
            java.lang.String r2 = "head-footer"
            if (r0 == 0) goto L7d
            X.0Cqb r0 = r3.a
            X.0Cjb r1 = r0.G5()
            com.bytedance.android.ecom.arch.slice.ISlice r0 = r7.getGeckoSlice()
            X.0Cjd r2 = r1.LIZIZ(r2, r0)
            if (r2 == 0) goto L2a
            boolean r0 = r2.LIZIZ
            if (r0 == 0) goto L6a
            com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper r1 = r2.LIZ
            com.bytedance.android.ecom.arch.slice.ISlice r0 = r7.getGeckoSlice()
            r1.LIZIZ(r0, r4, r4)
        L6a:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r3)
            com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper r0 = r2.LIZ
            com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView r0 = r0.LIZJ
            if (r0 == 0) goto L2a
            X.C0DU9.LIZ(r0)
            r3.addView(r0, r5, r6)
            return
        L7a:
            r7 = r4
        L7b:
            r0 = r4
            goto L47
        L7d:
            X.0Cqb r0 = r3.a
            X.0Cjb r1 = r0.G5()
            if (r7 == 0) goto Lbe
            com.bytedance.android.ecom.arch.slice.render.SlcElement r0 = r7.getSliceTemplate()
        L89:
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r2 = r1.LIZJ(r2, r0)
            if (r2 == 0) goto Lc0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r3)
            android.view.View r1 = r2.getView()
            X.C0DU9.LIZ(r1)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r0.<init>(r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
            r3.addView(r1)
            if (r7 == 0) goto Lb9
            java.util.Map r1 = r7.getSliceTemplateData()
            if (r1 == 0) goto Lb9
            java.lang.String r0 = "data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.bindData(r0, r4)
        Lb9:
            r0 = 0
            r3.setVisibility(r0)
            return
        Lbe:
            r0 = r4
            goto L89
        Lc0:
            r0 = 8
            r3.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C330790CrC.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C330790CrC(C330900CrN sizeHelper, InterfaceC330420Cqb headAbility, C330910CrO recyclerView) {
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = sizeHelper;
        this.b = headAbility;
        this.c = recyclerView;
        this.d = new ArrayList();
    }
}
