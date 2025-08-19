package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.shopping.sku.inner.repo.model.SkuPassThroughItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349570DgO {
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"carrier_source", "channel_token", "creative_id", "ecom_scene_id", "enter_from", "is_package_sale", "market_channel_hot_fix", "previous_page", Scene.SCENE_SERVICE, "verify_info"});
    public Map<String, ? extends Object> LIZ;
    public String LIZIZ;

    public static List LIZJ(String str) {
        try {
            return (List) GsonHelper.get().fromJson(str, new TypeToken<List<? extends SkuPassThroughItem>>() { // from class: X.0DgN
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con2.sku30", "con1pasthrfjstr", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZLLL(com.bytedance.android.shopping.sku.inner.repo.model.SkuPassThroughItem r3) {
        /*
            r2 = 0
            if (r3 == 0) goto L24
            java.util.Map r0 = r3.getRawMap()
            if (r0 == 0) goto L1d
            if (r3 == 0) goto L2a
            java.util.Map r0 = r3.getRawMap()
            if (r0 == 0) goto L2a
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r0)
        L15:
            if (r1 == 0) goto L1c
            java.lang.String r0 = "entrance_info"
            r1.put(r0, r2)
        L1c:
            return r1
        L1d:
            if (r3 == 0) goto L24
            java.lang.String r0 = r3.getData()
            goto L25
        L24:
            r0 = r2
        L25:
            java.util.Map r1 = X.C337620D5h.LJIL(r0)
            goto L15
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349570DgO.LIZLLL(com.bytedance.android.shopping.sku.inner.repo.model.SkuPassThroughItem):java.util.Map");
    }

    public final void LIZ(IOrderSchema orderSchema) throws JSONException {
        Map<String, ? extends Object> mapLJFF;
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        String queryParam = orderSchema.getQueryParam("pass_through");
        if (queryParam != null && queryParam.length() != 0) {
            LIZIZ(orderSchema);
            return;
        }
        JSONObject jSONObjectLJIIIZ = orderSchema.LJIIIZ();
        if (jSONObjectLJIIIZ != null) {
            mapLJFF = StringExtensionsKt.LJFF(jSONObjectLJIIIZ);
        } else {
            mapLJFF = null;
        }
        this.LIZ = mapLJFF;
        orderSchema.LIZLLL();
    }

    public final void LIZIZ(IBuyNowQuery schemaQuery) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(schemaQuery, "schemaQuery");
        List<SkuPassThroughItem> listLIZJ = LIZJ(schemaQuery.getQueryParam("pass_through"));
        if (listLIZJ == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        SkuPassThroughItem skuPassThroughItem = null;
        for (SkuPassThroughItem skuPassThroughItem2 : listLIZJ) {
            List<String> to = skuPassThroughItem2.getTo();
            if (to != null) {
                for (String str : to) {
                    switch (str.hashCode()) {
                        case -2098840255:
                            if (str.equals("track.add_cart")) {
                                break;
                            } else {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            }
                        case -1793220942:
                            if (!str.equals("api.sku.entrance_info")) {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            } else {
                                List listListOf = CollectionsKt__CollectionsJVMKt.listOf("api.sku.entrance_info");
                                String data = skuPassThroughItem2.getData();
                                if (data != null) {
                                    strLIZ = C336110Czm.LIZ(data);
                                } else {
                                    strLIZ = null;
                                }
                                arrayList.add(new SkuPassThroughItem(listListOf, strLIZ, skuPassThroughItem2.getRawMap()));
                                break;
                            }
                        case -613803836:
                            if (str.equals("url.order.log_data")) {
                                break;
                            } else {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            }
                        case 54623351:
                            if (str.equals("track.client.entrance_info")) {
                                break;
                            } else {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            }
                        case 1278258638:
                            if (!str.equals("track.client")) {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            } else {
                                skuPassThroughItem = new SkuPassThroughItem(CollectionsKt__CollectionsJVMKt.listOf("track.client"), skuPassThroughItem2.getData(), skuPassThroughItem2.getRawMap());
                                break;
                            }
                        case 1953935791:
                            if (str.equals("api.add.extra")) {
                                break;
                            } else {
                                arrayList.add(skuPassThroughItem2);
                                break;
                            }
                        default:
                            arrayList.add(skuPassThroughItem2);
                            break;
                    }
                }
            }
        }
        this.LIZ = LIZLLL(skuPassThroughItem);
        schemaQuery.replaceOrAppendParam("pass_through", ECHybridGsonUtilKt.toJSONString(arrayList));
    }
}
