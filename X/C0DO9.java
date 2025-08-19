package X;

import Y.ACListenerS1S0401000_7;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.searchsimilar.model.ProductFrame;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DO9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DO9 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final SimilarProductVM a;
    public String b;
    public final List<ProductFrame> c;
    public final Set<String> d;
    public int e;
    public int f;
    public final C0DOE g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0DOE] */
    public C0DO9(SimilarProductVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
        this.b = "";
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
        this.g = new C0DOF() { // from class: X.0DOE
            @Override // X.C0DOF
            public final void LIZ(int i) {
                C0DO9 c0do9 = this.LIZ;
                c0do9.f = i;
                c0do9.notifyItemChanged(c0do9.e, 1);
                C0DO9 c0do92 = this.LIZ;
                c0do92.notifyItemChanged(c0do92.f, 1);
                C0DO9 c0do93 = this.LIZ;
                c0do93.e = c0do93.f;
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0DOC(new C0DOA(context), this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        boolean z;
        C0DOA c0doa;
        String url;
        RecyclerView.ViewHolder holder = viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String url2 = null;
        if (!(holder instanceof C0DOC)) {
            holder = null;
        }
        if (holder != null) {
            ProductFrame productFrame = (ProductFrame) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
            SimilarProductVM vm = this.a;
            if (i == this.f) {
                z = true;
            } else {
                z = false;
            }
            C0DOE selectedChangeListener = this.g;
            Intrinsics.checkNotNullParameter(vm, "vm");
            Intrinsics.checkNotNullParameter(selectedChangeListener, "selectedChangeListener");
            View view = holder.itemView;
            if ((view instanceof C0DOA) && (c0doa = (C0DOA) view) != null) {
                c0doa.f = productFrame;
                c0doa.g = Integer.valueOf(i);
                c0doa.h = vm;
                SquareImageView squareImageView = c0doa.c;
                if (productFrame != null) {
                    url = productFrame.getUrl();
                } else {
                    url = null;
                }
                Context context = c0doa.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int dimensionPixelOffset = PluginResourcesKt.pluginResources(context).getDimensionPixelOffset(R.dimen.__res_0x7f0702e6);
                Context context2 = c0doa.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ECFrescoHelper.bindImage(squareImageView, url, dimensionPixelOffset, PluginResourcesKt.pluginResources(context2).getDimensionPixelOffset(R.dimen.__res_0x7f0702e6));
                SquareImageView squareImageView2 = c0doa.d;
                if (productFrame != null) {
                    url2 = productFrame.getUrl();
                }
                Context context3 = c0doa.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int dimensionPixelOffset2 = PluginResourcesKt.pluginResources(context3).getDimensionPixelOffset(R.dimen.__res_0x7f0702e7);
                Context context4 = c0doa.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ECFrescoHelper.bindImage(squareImageView2, url2, dimensionPixelOffset2, PluginResourcesKt.pluginResources(context4).getDimensionPixelOffset(R.dimen.__res_0x7f0702e7));
                c0doa.LIZ(z);
                FrameLayout frameLayout = c0doa.a;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS1S0401000_7(c0doa, productFrame, vm, selectedChangeListener, i, 1));
                }
            }
        }
        if (this.a.o) {
            C0DOI.LJFF(this.b).LJII();
            this.a.o = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C0DOA c0doa;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        boolean z = true;
        if (payloads.contains(1)) {
            if (holder instanceof C0DOC) {
                if (i != this.f) {
                    z = false;
                }
                View view = holder.itemView;
                if ((view instanceof C0DOA) && (c0doa = (C0DOA) view) != null) {
                    c0doa.LIZ(z);
                    return;
                }
                return;
            }
            return;
        }
        onBindViewHolder(holder, i);
    }
}
