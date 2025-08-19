package X;

import android.content.Context;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataStatusController;
import com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351510DjW extends AbsASyncHandleFunction {
    public final SkuYataFragment LIZ;

    public C351510DjW(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0DjC] */
    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, final Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        SkuCommonLog.LIZJ("SkuSelfFun-selfAddToCart", "selfAddToCart");
        Context context = this.LIZ.getContext();
        if (context == null) {
            chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext_is_null", null, null, 57));
            return;
        }
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII == null) {
            mapLJJII = MapsKt__MapsKt.emptyMap();
        }
        this.LIZ.getStatusController().LIZJ(SkuYataStatusController.StatusType.DOUBLE_BALL);
        InterfaceC351540DjZ skuPanelAction = this.LIZ.getSkuPanelAction();
        if (skuPanelAction != 0) {
            skuPanelAction.LJIIIZ(context, input.LJIJJLI(), this.LIZ.getBtmPageFinder(), this.LIZ, mapLJJII, new InterfaceC349840Dgp() { // from class: X.0DjC
                @Override // X.InterfaceC349840Dgp
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC349840Dgp
                public final void LIZJ(C349810Dgm c349810Dgm, Throwable th) {
                    Integer numValueOf = null;
                    if (th == null && c349810Dgm != null && c349810Dgm.LIZIZ == 0) {
                        this.LIZ.LIZ.getStatusController().LIZIZ("加购成功");
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                        return;
                    }
                    this.LIZ.LIZ.getStatusController().LIZIZ("加购失败");
                    C351510DjW c351510DjW = this.LIZ;
                    if (c349810Dgm != null) {
                        numValueOf = Integer.valueOf(c349810Dgm.LIZIZ);
                    }
                    Function1<C0E66, Unit> function1 = chainNextCallback;
                    c351510DjW.getClass();
                    C351510DjW.LIZLLL(numValueOf, th, function1);
                }

                @Override // X.InterfaceC349840Dgp
                public final void LIZLLL(SkuOuterAddToCartResponse skuOuterAddToCartResponse, Throwable th) {
                    Integer numValueOf = null;
                    if (th == null && skuOuterAddToCartResponse != null && skuOuterAddToCartResponse.getStatusCode() == 0) {
                        this.LIZ.LIZ.getStatusController().LIZIZ("加购成功");
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                        return;
                    }
                    this.LIZ.LIZ.getStatusController().LIZIZ("加购失败");
                    C351510DjW c351510DjW = this.LIZ;
                    if (skuOuterAddToCartResponse != null) {
                        numValueOf = Integer.valueOf(skuOuterAddToCartResponse.getStatusCode());
                    }
                    Function1<C0E66, Unit> function1 = chainNextCallback;
                    c351510DjW.getClass();
                    C351510DjW.LIZLLL(numValueOf, th, function1);
                }
            });
        }
    }

    public static void LIZLLL(Integer num, Throwable th, Function1 function1) {
        String message;
        if (th != null) {
            if (C440240H7z.LIZ(th)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttnet_exception:");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                function1.invoke(C0E67.LIZ(false, true, StringBuilderCache.release(sb), th, null, 49));
                return;
            }
            if (th != null) {
                function1.invoke(C0E67.LIZ(false, false, "biz_crash", th, null, 49));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("st-");
        sb2.append(num);
        function1.invoke(C0E67.LIZ(false, true, StringBuilderCache.release(sb2), th, null, 49));
    }
}
