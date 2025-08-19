package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322470Cdm extends C0D60<C0CWZ> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;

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

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView");
        ((C322830CeM) view).LIZIZ();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) throws Resources.NotFoundException {
        String shopId;
        C0CWZ item = (C0CWZ) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView");
        C322830CeM c322830CeM = (C322830CeM) view;
        CommonMeta commonMetaBl1 = this.d.bl1();
        if (commonMetaBl1 != null) {
            shopId = commonMetaBl1.getShopId();
        } else {
            shopId = null;
        }
        c322830CeM.LIZ(item, shopId, this.d);
        VisibleLogManager.LIZ(this.c, this, item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322470Cdm(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4VM anchorV4VM) {
        super(new C322830CeM(viewGroup.getContext()), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.b = viewGroup;
        this.c = logManager;
        this.d = anchorV4VM;
    }
}
