package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Duh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358440Duh extends AbsASyncHandleFunction {
    public final C360930Dyi LIZ;
    public final CartViewModel LIZIZ;

    public C358440Duh(C360930Dyi c360930Dyi) {
        CartViewModel cartViewModel = c360930Dyi.LIZ;
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        this.LIZ = c360930Dyi;
        this.LIZIZ = cartViewModel;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, final Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        final String str;
        Object obj2;
        final String str2;
        Object obj3;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        Map<String, Object> mapLJJII = input.LJJII();
        final Map map = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("schema");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(this.LIZIZ, "OpenCrossShopDiscountFunction", new Runnable() { // from class: X.0Dv4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objLJIIIIZZ = this.a.LIZ.LIZIZ.LIZ.invoke().LJIIIIZZ("mix_storage_param");
                if (!(objLJIIIIZZ instanceof String) || objLJIIIIZZ == null) {
                    objLJIIIIZZ = "";
                }
                Context contextLIZJ = this.a.LIZ.LIZJ();
                if (contextLIZJ != null) {
                    NativeProviderFactory.providerNativeStorage(contextLIZJ).setStorageItem("ECOM_CART", objLJIIIIZZ);
                }
            }
        }, null);
        if (mapLJJII != null) {
            obj2 = mapLJJII.get("btm");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (mapLJJII != null) {
            obj3 = mapLJJII.get("bcm");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Map) {
            map = (Map) obj3;
        }
        C360400Dxr.LJFF(new Runnable() { // from class: X.0Dug
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                boolean z;
                String str4 = str;
                Context contextLIZJ = this.LIZ.LIZJ();
                Function1<C0E66, Unit> function1 = chainNextCallback;
                String str5 = str2;
                Map<String, Object> map2 = map;
                C358440Duh c358440Duh = this;
                if (str4 != null && contextLIZJ != null) {
                    if (str4.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        function1.invoke(C0E67.LIZJ(false, null, null, 7));
                    } else {
                        if (str5 != null && str5.length() != 0) {
                            Uri uriLIZ = C346300Db7.LIZ(contextLIZJ, c358440Duh.LIZ.LIZIZ.LJ, str4, str5, map2);
                            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                            if (iAdapterService != null) {
                                IAdapterService.DefaultImpls.handleSchemaWithLive$default(iAdapterService, contextLIZJ, uriLIZ, true, null, 8, null);
                            }
                        } else {
                            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                            if (iAdapterService2 != null) {
                                Uri uri = Uri.parse(str4);
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                IAdapterService.DefaultImpls.handleSchemaWithLive$default(iAdapterService2, contextLIZJ, uri, true, null, 8, null);
                            }
                        }
                        function1.invoke(C0E67.LIZJ(false, null, null, 7));
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                String str6 = str;
                Function1<C0E66, Unit> function12 = chainNextCallback;
                if (str6 != null && str6.length() != 0) {
                    str3 = "context is null";
                } else {
                    str3 = "schema is null";
                }
                function12.invoke(C0E67.LIZ(false, false, str3, null, null, 57));
            }
        });
    }
}
