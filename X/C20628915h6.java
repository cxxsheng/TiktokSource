package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.ProductCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.ProductCardView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15h6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20628915h6 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final TagDetailVM a;
    public List<C20628315h0> b;
    public C05X6 c;
    public final int d;
    public final HashMap<C20629215h9, Integer> e;
    public final Set<String> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<C20628315h0> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int i = this.d;
        if (size > i) {
            size = i;
        }
        if (this.c != null) {
            return size + 1;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.c == null || i != this.d) {
            return 1;
        }
        return 0;
    }

    public C20628915h6(TagDetailVM tagDetailVM) {
        Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
        this.a = tagDetailVM;
        this.d = 5;
        this.e = new HashMap<>();
        this.f = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C20628315h0 c20628315h0;
        String string;
        String productId;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C20629215h9) {
            String productId2 = null;
            TagDetailPerformanceMonitorKt.LIZ().LIZLLL(null, "render_duration_related_product");
            Integer num = this.e.get(holder);
            if (num != null) {
                int iIntValue = num.intValue();
                List<C20628315h0> list = this.b;
                if (list != null && (c20628315h0 = list.get(iIntValue)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    Integer numLIZJ = c20628315h0.LIZJ();
                    String str = "";
                    if (numLIZJ == null || (string = numLIZJ.toString()) == null) {
                        string = "";
                    }
                    sb.append(string);
                    ProductCardStruct productCardStructLIZIZ = c20628315h0.LIZIZ();
                    if (productCardStructLIZIZ != null && (productId = productCardStructLIZIZ.getProductId()) != null) {
                        str = productId;
                    }
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!this.f.contains(strRelease)) {
                        this.f.add(strRelease);
                        TagDetailVM tagDetailVM = this.a;
                        Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
                        C20629015h7 c20629015h7 = new C20629015h7();
                        c20629015h7.LJ = "ecom_tag";
                        c20629015h7.LJI = String.valueOf(iIntValue);
                        c20629015h7.LJFF = "ecom_tag";
                        ProductCardStruct productCardStructLIZIZ2 = c20628315h0.LIZIZ();
                        if (productCardStructLIZIZ2 != null) {
                            productId2 = productCardStructLIZIZ2.getProductId();
                        }
                        c20629015h7.LJII = productId2;
                        c20629015h7.LJIIIZ = TagDetailVM.Yk1(tagDetailVM.e);
                        Integer numLIZJ2 = c20628315h0.LIZJ();
                        if (numLIZJ2 != null) {
                            if (numLIZJ2.intValue() == 1) {
                                c20629015h7.LJIIIIZZ = "product";
                            } else if (numLIZJ2.intValue() == 6) {
                                c20629015h7.LJIIIIZZ = "live";
                            } else if (numLIZJ2.intValue() == 2) {
                                c20629015h7.LJIIIIZZ = UGCMonitor.TYPE_VIDEO;
                            }
                        }
                        c20629015h7.LJI();
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C20629115h8 c20629115h8;
        C1055703xo c1055703xo;
        C20629215h9 c20629215h9;
        ProductCardView productCardView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        int itemViewType = getItemViewType(i);
        C20628315h0 c20628315h0 = null;
        if (itemViewType != 0) {
            if (itemViewType == 1 && (viewHolder instanceof C20629215h9) && (c20629215h9 = (C20629215h9) viewHolder) != null) {
                TagDetailVM tagDetailVM = this.a;
                List<C20628315h0> list = this.b;
                if (list != null) {
                    c20628315h0 = list.get(i);
                }
                Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
                ViewGroup viewGroup = c20629215h9.a;
                if ((viewGroup instanceof ProductCardView) && (productCardView = (ProductCardView) viewGroup) != null) {
                    productCardView.LIZ(tagDetailVM, c20628315h0, i);
                }
                this.e.put(c20629215h9, Integer.valueOf(i));
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C20629115h8) || (c20629115h8 = (C20629115h8) viewHolder) == null) {
            return;
        }
        C05X6 c05x6 = this.c;
        ViewGroup viewGroup2 = c20629115h8.a;
        if (!(viewGroup2 instanceof C1055703xo) || (c1055703xo = (C1055703xo) viewGroup2) == null) {
            return;
        }
        if (TiktokSkinHelper.isNightMode()) {
            c1055703xo.b.setImageResource(R.drawable.__res_0x7f081275);
        } else {
            c1055703xo.b.setImageResource(R.drawable.__res_0x7f081274);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1055703xo.a, new ACListenerS16S0200000_2(c1055703xo, c05x6, 388));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                return new C20629215h9(parent);
            }
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ProductCardView productCardView = new ProductCardView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardView, new FrameLayout.LayoutParams(C047S.LIZ(292), -2));
            return new C20629215h9(productCardView);
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1055703xo c1055703xo = new C1055703xo(context2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1055703xo, new ViewGroup.LayoutParams(-2, -1));
        return new C20629115h8(c1055703xo);
    }
}
