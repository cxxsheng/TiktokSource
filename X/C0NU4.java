package X;

import android.content.Context;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NU4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NU4 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return C357840Dtj.LIZIZ(Float.valueOf((number.floatValue() * (ScreenUtils.getScreenWidth() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density)) / 375));
    }

    public static String LIZ(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            return "";
        }
        return queryParameter;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.store.product.holder.LayoutTypes LIZJ(java.lang.Integer r5, java.lang.Integer r6) {
        /*
            com.bytedance.android.ec.sdk.helper.ECSPService r2 = com.bytedance.android.ec.sdk.helper.ECSPService.INSTANCE
            java.lang.String r1 = "product_card_local_layout_type"
            r0 = -1
            int r4 = r2.getInt(r1, r0)
            com.bytedance.android.ec.store.product.holder.LayoutTypes r3 = com.bytedance.android.ec.store.product.holder.LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE
            int r1 = r3.getType()
            if (r6 == 0) goto L17
            int r0 = r6.intValue()
            if (r0 == r1) goto L25
        L17:
            com.bytedance.android.ec.store.product.holder.LayoutTypes r2 = com.bytedance.android.ec.store.product.holder.LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE
            int r1 = r2.getType()
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
            if (r0 != r1) goto L3e
        L25:
            r5 = r6
        L26:
            int r1 = r3.getType()
            if (r5 == 0) goto L33
            int r0 = r5.intValue()
            if (r0 != r1) goto L33
        L32:
            return r3
        L33:
            com.bytedance.android.ec.store.product.holder.LayoutTypes r3 = com.bytedance.android.ec.store.product.holder.LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE
            r3.getType()
            if (r5 == 0) goto L32
            r5.intValue()
            return r3
        L3e:
            int r0 = r3.getType()
            if (r4 == r0) goto L4a
            int r0 = r2.getType()
            if (r4 != r0) goto L26
        L4a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NU4.LIZJ(java.lang.Integer, java.lang.Integer):com.bytedance.android.ec.store.product.holder.LayoutTypes");
    }

    public static View LJFF(Context context, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(PluginResourcesKt.pluginContext(context, true), R.style.__res_0x7f12046b);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECStoreActivityTheme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fontscale:");
        sb.append(PluginResourcesKt.pluginContext(context, true).getResources().getConfiguration().fontScale);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return ShoppingAsyncInflater.Companion.get(contextThemeWrapper).getView(i, viewGroup, false);
    }

    public static void LIZLLL(String label, String str, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (jSONObject != null) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("enable_common_ad_track"));
            if ((numValueOf == null || numValueOf.intValue() != 0) && jSONObject != null) {
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                String strOptString = jSONObject.optString("tag");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                iEShoppingHostService.postAdEvent(strOptString, label, str, strOptString2, jSONObject.optString("log_extra"), map, null, null);
            }
        }
    }

    public static void LJ(String label, String str, String tag, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (jSONObject != null) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("is_from_ad"));
            if ((numValueOf == null || numValueOf.intValue() != 0) && jSONObject != null) {
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                String strOptString = jSONObject.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                iEShoppingHostService.postAdEvent(tag, label, str, strOptString, jSONObject.optString("log_extra"), map, null, null);
            }
        }
    }
}
