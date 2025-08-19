package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322040Cd5 extends C0D60<C0CWK> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final AnchorV4VM c;

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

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

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r10) throws org.json.JSONException {
        /*
            r9 = this;
            X.0CWK r10 = (X.C0CWK) r10
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.view.View r2 = r9.itemView
            boolean r0 = r2 instanceof X.C08N0
            r5 = 0
            if (r0 == 0) goto L44
            X.08N0 r2 = (X.C08N0) r2
            if (r2 == 0) goto L44
            com.bytedance.android.shopping.anchorv4.voavhs.deletedproducttip.AnchorV4DeletedProductTipDisplay r0 = r10.b
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r1 = r9.c
            if (r0 == 0) goto L3b
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r4 = r0.getDeletedTip()
            if (r4 == 0) goto L3b
            android.view.View r3 = r2.LIZ()
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r3 = (com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView) r3
            r6 = 0
            r8 = 14
            r7 = r5
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView.LIZ(r3, r4, r5, r6, r7, r8)
            android.view.View r0 = r2.LIZ()
            r0.setVisibility(r6)
            if (r1 == 0) goto L3b
            r1.hl1()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L44
        L3b:
            android.view.View r1 = r2.LIZ()
            r0 = 8
            r1.setVisibility(r0)
        L44:
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r9.c
            X.0ClX r0 = r0.l
            if (r0 == 0) goto L4d
            r0.renderFinishFirstImageFrame()
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C322040Cd5.onBind(java.lang.Object):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C322040Cd5(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new C08N0(context2), false);
        this.b = viewGroup;
        this.c = anchorV4VM;
    }
}
