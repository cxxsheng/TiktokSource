package X;

import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.ecom.arch.slice.action.ISlcActionListener;
import com.bytedance.android.ecom.arch.slice.action.SlcActionInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360980Dyn {
    public final CartViewModel LIZ;
    public final SlcRenderContext LIZIZ;
    public final C360990Dyo LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Dyo] */
    public C360980Dyn(CartViewModel cartVM, SlcRenderContext slcRenderContext) {
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        this.LIZ = cartVM;
        this.LIZIZ = slcRenderContext;
        this.LIZJ = new ISlcActionListener() { // from class: X.0Dyo
            @Override // com.bytedance.android.ecom.arch.slice.action.ISlcActionListener
            public final void onBeforeHandleAction(final SlcActionInfo actionInfo) {
                Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                final C360980Dyn c360980Dyn = this.LIZ;
                C360400Dxr.LIZJ(c360980Dyn.LIZ, "sliceClickCallBack", new Runnable() { // from class: X.0Dyp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj;
                        C0E6Y c0e6y;
                        Map<String, Object> extra = actionInfo.getTemplateViewInfo().getExtra();
                        CartViewModel cartViewModel = c360980Dyn.LIZ;
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("trigger", actionInfo.getActionType());
                        String strLJIJ = null;
                        if (extra != null) {
                            obj = extra.get("SliceEventPosterKEY");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof RenderNode) && (c0e6y = (C0E6Y) obj) != null) {
                            strLJIJ = c0e6y.LJIJ();
                        }
                        pairArr[1] = TuplesKt.to("node_name", String.valueOf(strLJIJ));
                        cartViewModel.Zk1("yata_cart_click_action", null, MapsKt__MapsKt.mapOf(pairArr));
                    }
                }, null);
            }
        };
    }
}
