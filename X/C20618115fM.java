package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20618115fM extends JediBaseSingleTypeAdapter<InFeedProductV2> {
    public RecyclerView.ViewHolder A;
    public boolean B;
    public boolean C;
    public Function1<? super DeepFeedProductVH, Unit> D;
    public Function1<? super DeepFeedProductVH, Unit> E;
    public boolean F;
    public final Lazy G;
    public final LifecycleOwner w;
    public final InterfaceC20615715ey x;
    public final HashMap<InFeedProductV2, C20620215fh> y;
    public RecyclerView.ViewHolder z;

    public final boolean LLLLLLL() {
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        InFeedProductV2 inFeedProductV2 = (InFeedProductV2) DiffableAdapter.DefaultImpls.getItem$default(this, 0, false, 2, null);
        if (inFeedProductV2 == null) {
            return false;
        }
        InFeedProductPackData packData = inFeedProductV2.getPackData();
        if (packData != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.getOrNull(products, 0)) != null && c20618315fO.LIZ() != null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC342640DOp, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindFooterViewHolder(holder);
        if (this.F) {
            View view = holder.itemView;
            view.setBackgroundResource(R.drawable.__res_0x7f084e6a);
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLLLJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LifecycleOwner lifecycleOwner = this.w;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C15ZU c15zu = new C15ZU(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c15zu, new ViewGroup.LayoutParams(-1, -1));
        return new DeepFeedProductVH(lifecycleOwner, c15zu, this.y, (C1886380z4z) this.G.getValue(), this.x);
    }

    public final void LLLLLLLLLL(RecyclerView.ViewHolder viewHolder) {
        InFeedProductV2 inFeedProductV2;
        C20620215fh c20620215fh;
        if (!Intrinsics.areEqual(viewHolder, this.A) && (viewHolder instanceof DeepFeedProductVH)) {
            this.A = viewHolder;
            DeepFeedProductVH deepFeedProductVH = (DeepFeedProductVH) viewHolder;
            if (deepFeedProductVH != null && (inFeedProductV2 = deepFeedProductVH.g) != null && (c20620215fh = deepFeedProductVH.c.get(inFeedProductV2)) != null) {
                if (c20620215fh.LJFF) {
                    c20620215fh.LJ = true;
                }
                DeepFeedProductHeaderView headerView = deepFeedProductVH.b.getHeaderView();
                boolean z = c20620215fh.LJFF;
                boolean z2 = c20620215fh.LJ;
                C15W6 c15w6 = headerView.f;
                if (c15w6 != null) {
                    c15w6.h = z;
                    c15w6.i = z2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20618115fM(LifecycleOwner owner, C1364440lV9 c1364440lV9) {
        super(owner, null, 6);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.w = owner;
        this.x = c1364440lV9;
        this.y = new HashMap<>();
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(208));
    }

    public final void LLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        DeepFeedProductVH deepFeedProductVH;
        DeepFeedProductVH deepFeedProductVH2;
        if (!Intrinsics.areEqual(this.z, viewHolder) && (viewHolder instanceof DeepFeedProductVH)) {
            RecyclerView.ViewHolder viewHolder2 = this.z;
            if ((viewHolder2 instanceof DeepFeedProductVH) && (deepFeedProductVH2 = (DeepFeedProductVH) viewHolder2) != null) {
                deepFeedProductVH2.l2(false);
            }
            this.z = viewHolder;
            if ((viewHolder instanceof DeepFeedProductVH) && (deepFeedProductVH = (DeepFeedProductVH) viewHolder) != null) {
                deepFeedProductVH.l2(true);
            }
        }
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20618815fT c20618815fTLJI;
        List<InFeedUrlModel> listLIZIZ;
        ECUrlModel eCUrlModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (holder instanceof DeepFeedProductVH) {
            if (i == 0 && LLLLLLL()) {
                ((DeepFeedProductVH) holder).b.getHeaderView().LJ();
            }
            if (i == 0) {
                if (!this.C && !LLLLLLL()) {
                    LLLLLLLLL(0, holder);
                    Function1<? super DeepFeedProductVH, Unit> function1 = this.D;
                    if (function1 != null) {
                        function1.invoke(holder);
                    }
                    this.C = true;
                }
            } else if (i == 1 && !this.B) {
                LLLLLLLLLL(holder);
                Function1<? super DeepFeedProductVH, Unit> function12 = this.E;
                if (function12 != null) {
                    function12.invoke(holder);
                }
                this.B = true;
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            InFeedProductV2 inFeedProductV2 = (InFeedProductV2) DiffableAdapter.DefaultImpls.getItem$default(this, i + i2, false, 2, null);
            if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20618815fTLJI = c20618315fO.LJI()) != null && (listLIZIZ = c20618815fTLJI.LIZIZ()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                ImageHelper.LJIIIIZZ(eCUrlModel, (C1886380z4z) this.G.getValue());
            }
        }
    }
}
