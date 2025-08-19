package com.bytedance.android.ec.core.monitor.param;

import X.C0D86;
import X.InterfaceC335580Cyv;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECParamTrackerCenter {
    public static final Map<String, ECParamTracker> LIZ = new ConcurrentHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(155));

    public static ParamReportConfigSetting LIZIZ() {
        return (ParamReportConfigSetting) LIZIZ.getValue();
    }

    public static void LIZ(String str) {
        if (LIZIZ().getEnable() && str != null && str.length() != 0) {
            ThreadUtilKt.LIZIZ(new ALambdaS105S1000000_7(str, 36));
        }
    }

    public static InterfaceC335580Cyv LIZJ(String str) {
        if (LIZIZ().getEnable() && str != null && str.length() != 0) {
            return (InterfaceC335580Cyv) ((ConcurrentHashMap) LIZ).get(str);
        }
        return null;
    }

    public static void LIZLLL(final String pageName, String str) {
        ECParamTracker eCParamTracker;
        String str2;
        String strTakeIfNotEmpty;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (LIZIZ().getEnable() && str != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
            ECParamTracker eCParamTracker2 = (ECParamTracker) concurrentHashMap.get(str);
            if (eCParamTracker2 != null && (str2 = eCParamTracker2.a) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str2)) != null && Intrinsics.areEqual(strTakeIfNotEmpty, pageName)) {
                concurrentHashMap.get(str);
                return;
            }
            concurrentHashMap.put(str, new ECParamTracker(pageName, str, LIZIZ()));
            if (LIZIZ().getEnableSchemaDiff() && (eCParamTracker = (ECParamTracker) concurrentHashMap.get(str)) != null) {
                ((ArrayList) eCParamTracker.e).add(new C0D86(pageName) { // from class: X.0D1A
                    public final String LIZ;

                    {
                        Intrinsics.checkNotNullParameter(pageName, "pageName");
                        this.LIZ = pageName;
                    }

                    @Override // X.C0D86
                    public final boolean match(String curKey) {
                        Intrinsics.checkNotNullParameter(curKey, "curKey");
                        String str3 = this.LIZ;
                        if (Intrinsics.areEqual(str3, "Detail")) {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"outer_buyNow", "outer_ultimateBuy"}).contains(curKey);
                        }
                        if (Intrinsics.areEqual(str3, "Sku")) {
                            return CollectionsKt__CollectionsJVMKt.listOf("outer_buyNow").contains(curKey);
                        }
                        return false;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
                    @Override // X.C0D86
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(java.lang.String r8, java.util.Map r9, org.json.JSONObject r10) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "curKey"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.String r0 = "pageParams"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            java.lang.String r2 = r7.LIZ
                            java.lang.String r0 = "Detail"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                            r1 = 0
                            if (r0 == 0) goto L95
                            java.lang.String r2 = "productDetail"
                        L17:
                            int r0 = r8.hashCode()
                            switch(r0) {
                                case 169829394: goto L6a;
                                case 243376817: goto L73;
                                case 611142324: goto L7e;
                                case 1142016945: goto L89;
                                default: goto L1e;
                            }
                        L1e:
                            r6 = r1
                        L1f:
                            if (r2 == 0) goto L69
                            if (r6 == 0) goto L69
                            com.bytedance.android.ec.sdk.ECSdk r3 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                            java.lang.Class<com.bytedance.android.ec.host.api.core.api.IECMonitorService> r0 = com.bytedance.android.ec.host.api.core.api.IECMonitorService.class
                            java.lang.Object r4 = r3.getService(r0)
                            com.bytedance.android.ec.host.api.core.api.IECMonitorService r4 = (com.bytedance.android.ec.host.api.core.api.IECMonitorService) r4
                            if (r4 == 0) goto L69
                            r0 = 4
                            kotlin.Pair[] r5 = new kotlin.Pair[r0]
                            java.lang.String r0 = "enter_page"
                            java.lang.Object r3 = r9.get(r0)
                            java.lang.String r0 = "in_schema"
                            kotlin.Pair r3 = kotlin.TuplesKt.to(r0, r3)
                            r0 = 0
                            r5[r0] = r3
                            java.lang.String r0 = "out_schema"
                            kotlin.Pair r3 = kotlin.TuplesKt.to(r0, r10)
                            r0 = 1
                            r5[r0] = r3
                            java.lang.String r0 = "location"
                            kotlin.Pair r3 = kotlin.TuplesKt.to(r0, r6)
                            r0 = 2
                            r5[r0] = r3
                            java.lang.String r0 = "business"
                            kotlin.Pair r2 = kotlin.TuplesKt.to(r0, r2)
                            r0 = 3
                            r5[r0] = r2
                            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r5)
                            org.json.JSONObject r2 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONObject(r0)
                            java.lang.String r0 = "schema_report"
                            r4.monitorEvent(r0, r2, r1, r1)
                        L69:
                            return
                        L6a:
                            java.lang.String r0 = "request_cartAdd_new"
                            boolean r0 = r8.equals(r0)
                            if (r0 != 0) goto L92
                            goto L1e
                        L73:
                            java.lang.String r0 = "outer_ultimateBuy"
                            boolean r0 = r8.equals(r0)
                            if (r0 == 0) goto L1e
                            java.lang.String r6 = "ultimateBuy"
                            goto L1f
                        L7e:
                            java.lang.String r0 = "outer_buyNow"
                            boolean r0 = r8.equals(r0)
                            if (r0 == 0) goto L1e
                            java.lang.String r6 = "buyNow"
                            goto L1f
                        L89:
                            java.lang.String r0 = "request_cartAdd"
                            boolean r0 = r8.equals(r0)
                            if (r0 != 0) goto L92
                            goto L1e
                        L92:
                            java.lang.String r6 = "addCart"
                            goto L1f
                        L95:
                            java.lang.String r0 = "Sku"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                            if (r0 == 0) goto La1
                            java.lang.String r2 = "commonSKU"
                            goto L17
                        La1:
                            r2 = r1
                            goto L17
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0D1A.LIZ(java.lang.String, java.util.Map, org.json.JSONObject):void");
                    }
                });
            }
            concurrentHashMap.get(str);
        }
    }
}
