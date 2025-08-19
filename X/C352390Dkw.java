package X;

import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352390Dkw {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.android.ec.yata.YaTaInstance r9) {
        /*
            r7 = 0
            r4 = r9
            if (r4 == 0) goto L54
            java.lang.String r0 = "side_slip"
            java.lang.Object r1 = r4.LJIIIIZZ(r0)
        La:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L51
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L52
            java.lang.String r0 = "target_component_name"
            java.lang.Object r3 = r1.get(r0)
        L18:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L4f
            java.lang.String r3 = (java.lang.String) r3
        L1e:
            if (r1 == 0) goto L4d
            java.lang.String r0 = "target_yata_key"
            java.lang.Object r2 = r1.get(r0)
        L26:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L4b
            java.lang.String r2 = (java.lang.String) r2
        L2c:
            if (r1 == 0) goto L49
            java.lang.String r0 = "quit_event_name"
            java.lang.Object r1 = r1.get(r0)
        L34:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L3b
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
        L3b:
            r1 = 0
            if (r3 == 0) goto L6d
            if (r2 == 0) goto L6d
            if (r7 == 0) goto L6d
            X.0E6Y r0 = X.C352880Dlj.LIZ(r4, r3, r2)
            if (r0 != 0) goto L56
            return r1
        L49:
            r1 = r7
            goto L34
        L4b:
            r2 = r7
            goto L2c
        L4d:
            r2 = r7
            goto L26
        L4f:
            r3 = r7
            goto L1e
        L51:
            r1 = r7
        L52:
            r3 = r7
            goto L18
        L54:
            r1 = r7
            goto La
        L56:
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r1 = r4.LJIIJJI()
            X.0E63 r3 = X.C0E62.LIZIZ
            r5 = 0
            java.lang.String r6 = r0.getKey()
            java.lang.String r9 = "onBackKeyPressed"
            r8 = r5
            X.0E6k r0 = r3.LIZ(r4, r5, r6, r7, r8, r9)
            r1.LJII(r0)
            r0 = 1
            return r0
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C352390Dkw.LIZLLL(com.bytedance.android.ec.yata.YaTaInstance):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Context context, BuyNowFragment fragment) {
        InterfaceC352620DlJ interfaceC352620DlJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(context instanceof InterfaceC352620DlJ) || (interfaceC352620DlJ = (InterfaceC352620DlJ) context) == null) {
            ActivityResultCaller parentFragment = fragment.getParentFragment();
            if (!(parentFragment instanceof InterfaceC352620DlJ) || (interfaceC352620DlJ = (InterfaceC352620DlJ) parentFragment) == null) {
                C352810Dlc.LIZ(fragment.xV().c, "runtime_error", "context and parentFragment is not IBuyNowContainer");
                return;
            }
        }
        interfaceC352620DlJ.close();
    }

    public static void LIZJ(BuyNowViewModel viewModel, String closeMethod) {
        String queryParam;
        C353740Dn7 c353740Dn7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        long j = viewModel.a.LJ;
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        Map<String, ? extends Object> params = MapsKt__MapsKt.mapOf(TuplesKt.to("page_hidden", Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(ShoppingOpenAppBackLogWatcher.LJ)))), TuplesKt.to("return_method", closeMethod), TuplesKt.to("startup_status", viewModel.j), TuplesKt.to("popup_codes", CollectionsKt___CollectionsKt.joinToString$default(viewModel.k, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - j)));
        C353740Dn7 c353740Dn72 = viewModel.c;
        c353740Dn72.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        c353740Dn72.LIZIZ("order_submit_return", params);
        if (c353740Dn72.LIZ.a.LIZ()) {
            c353740Dn72.LIZIZ("wallet_cashier_back_click", MapsKt__MapsKt.emptyMap());
        }
        if (viewModel.o && (c353740Dn7 = viewModel.c) != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "close_with_loading")));
        }
        if (!Intrinsics.areEqual(viewModel.a.LJI, "continuePay")) {
            JSONObject jSONObject = new JSONObject();
            IBuyNowQuery iBuyNowQuery = viewModel.a.LIZ;
            if (iBuyNowQuery != null) {
                queryParam = iBuyNowQuery.getQueryParam("pre_session_id");
            } else {
                queryParam = null;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "pre_session_id", queryParam);
            KtSafeMethodExtensionKt.safePut(jSONObject, "buynow_session_id", viewModel.a.LIZIZ);
            KtSafeMethodExtensionKt.safePut(jSONObject, "page_scene", Integer.valueOf(!Intrinsics.areEqual(viewModel.a.LJI, "buyNow") ? 1 : 0));
            ECLiveHybridUtil.enqueueEvent("ecom.buynow.dismiss", jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context context, String closeMethod, BuyNowFragment fragment) {
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZJ(fragment.xV(), closeMethod);
        LIZ(context, fragment);
    }
}
