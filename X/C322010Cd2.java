package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.anchorv3.detail.widget.CategoryView;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3UnifiedTipsSubView;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cd2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322010Cd2 extends C0D60<C0CZO> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onCreate() {
        super.onCreate();
        C0BRJ c0brj = C0BRI.c;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0brj.getClass();
        itemView.setTag(R.string.__res_0x7f112990, Boolean.TRUE);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        boolean z;
        Boolean boolValueOf;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0CZO item = (C0CZO) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C0BRJ c0brj = C0BRI.c;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (item.d == 0) {
            z = true;
        } else {
            z = false;
        }
        c0brj.getClass();
        itemView.setTag(R.string.__res_0x7f11298e, Boolean.valueOf(z));
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        itemView2.setTag(R.string.__res_0x7f11298f, Boolean.valueOf(item.e));
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.view.AnchorV3UnifiedTipsView");
        C322480Cdn c322480Cdn = (C322480Cdn) view;
        CommonMeta commonMetaBl1 = this.d.bl1();
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
        c322480Cdn.getClass();
        if (zLJIIIIZZ) {
            i = 12;
        } else {
            i = 8;
        }
        c322480Cdn.b.setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(0));
        if (item.d == 0) {
            if (item.e) {
                c322480Cdn.c.LJFF(new Radius(i, i, i, i));
            } else {
                c322480Cdn.c.LJFF(new Radius(i, i, 0, 0));
            }
        } else if (item.e) {
            c322480Cdn.c.LJFF(new Radius(0, 0, i, i));
        } else {
            c322480Cdn.c.LJFF(new Radius(0, 0, 0, 0));
        }
        CategoryView categoryView = (CategoryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c322480Cdn, R.id.evc);
        if (item.d > 0) {
            Intrinsics.checkNotNull(categoryView);
            categoryView.setVisibility(0);
            categoryView.LIZ(C0CSQ.LIZ, zLJIIIIZZ);
        } else {
            Intrinsics.checkNotNull(categoryView);
            categoryView.setVisibility(8);
        }
        c322480Cdn.a.setTextSize(2, 16.0f);
        String strLIZIZ = item.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            c322480Cdn.a.setVisibility(0);
            c322480Cdn.a.setText(item.LIZIZ());
        } else {
            c322480Cdn.a.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c322480Cdn.b);
        List<C05QX> listLIZ = item.LIZ();
        if (listLIZ != null) {
            int i2 = 0;
            for (Object obj2 : listLIZ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C05QX c05qx = (C05QX) obj2;
                if (i2 > 0) {
                    Context context = c322480Cdn.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    CategoryView categoryView2 = new CategoryView(context, null, 6);
                    ViewGroup.LayoutParams layoutParams = categoryView2.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(12);
                        marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(12);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(categoryView2, marginLayoutParams);
                    }
                    categoryView2.setVisibility(0);
                    categoryView2.LIZ(C0CSQ.LIZ, zLJIIIIZZ);
                    c322480Cdn.b.addView(categoryView2);
                }
                Context context2 = c322480Cdn.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AnchorV3UnifiedTipsSubView anchorV3UnifiedTipsSubView = new AnchorV3UnifiedTipsSubView(context2);
                anchorV3UnifiedTipsSubView.LIZ(c05qx, zLJIIIIZZ);
                c322480Cdn.b.addView(anchorV3UnifiedTipsSubView);
                i2 = i3;
            }
        }
        VisibleLogManager.LIZ(this.c, this, item);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322010Cd2(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C322480Cdn(context), false);
        this.b = viewGroup;
        this.c = logManager;
        this.d = viewModel;
    }
}
