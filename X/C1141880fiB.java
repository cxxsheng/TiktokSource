package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0fiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141880fiB {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZIZ(X.C1141870fiA r5) {
        /*
            java.util.HashMap r2 = new java.util.HashMap
            if (r5 == 0) goto L78
            java.util.Map r0 = r5.LJIIJ()
            if (r0 == 0) goto L78
            int r0 = r0.size()
        Le:
            r2.<init>(r0)
            if (r5 == 0) goto L19
            java.util.Map r0 = r5.LJIIJ()
            if (r0 != 0) goto L1d
        L19:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L1d:
            r2.putAll(r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "pop_name"
            java.lang.String r0 = "new_landing"
            r4.appendParam(r1, r0)
            r4.appendParam(r2)
            java.lang.String r0 = "ad_platform"
            java.lang.String r3 = "flash"
            r4.appendParam(r0, r3)
            if (r5 == 0) goto L75
            int r0 = r5.LJIJJLI()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L75
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L63
            java.lang.String r3 = "flash_produce_card"
        L4a:
            java.lang.String r0 = "pop_type"
            r4.appendParam(r0, r3)
            if (r5 == 0) goto L60
            int r1 = r5.LJJII()
            r0 = 1
            if (r1 != r0) goto L60
            java.lang.String r1 = "activity_page"
        L5a:
            java.lang.String r0 = "position"
            r4.appendParam(r0, r1)
            return r4
        L60:
            java.lang.String r1 = "feed"
            goto L5a
        L63:
            int r1 = r2.intValue()
            r0 = 5
            if (r1 != r0) goto L6d
            java.lang.String r3 = "red"
            goto L4a
        L6d:
            int r1 = r2.intValue()
            r0 = 6
            if (r1 != r0) goto L75
            goto L4a
        L75:
            java.lang.String r3 = ""
            goto L4a
        L78:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1141880fiB.LIZIZ(X.0fiA):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public static void LIZJ(C1141870fiA c1141870fiA, boolean z) {
        String str;
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ(c1141870fiA);
        if (z) {
            str = "X";
        } else {
            str = "open";
        }
        eventMapBuilderLIZIZ.appendParam("button_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "saleDialogClickEvent", "(Lcom/ss/android/ugc/aweme/model/RedPacketData;Z)V", "0");
    }

    public static void LIZ(C1141870fiA c1141870fiA, boolean z) {
        int iIntValue;
        int size;
        Map<String, String> mapEmptyMap;
        String str;
        String str2;
        String strLIZ;
        C1142210fii c1142210fiiLJIIIIZZ;
        C1142210fii c1142210fiiLJIIIIZZ2;
        C1142210fii c1142210fiiLJIIIIZZ3;
        Map<String, String> mapLJII;
        C1142210fii c1142210fiiLJIIIIZZ4;
        Integer numLJIIIZ;
        if (c1141870fiA != null && (c1142210fiiLJIIIIZZ4 = c1141870fiA.LJIIIIZZ()) != null && (numLJIIIZ = c1142210fiiLJIIIIZZ4.LJIIIZ()) != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = 3;
        }
        if (c1141870fiA != null && (c1142210fiiLJIIIIZZ3 = c1141870fiA.LJIIIIZZ()) != null && (mapLJII = c1142210fiiLJIIIIZZ3.LJII()) != null) {
            size = mapLJII.size();
        } else {
            size = 0;
        }
        HashMap<? extends String, ? extends String> map = new HashMap<>(size);
        if (c1141870fiA == null || (c1142210fiiLJIIIIZZ2 = c1141870fiA.LJIIIIZZ()) == null || (mapEmptyMap = c1142210fiiLJIIIIZZ2.LJII()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        if (iIntValue == 4) {
            str = "coupon_product_list";
        } else {
            str = "red";
        }
        if (z) {
            str2 = "X";
        } else {
            str2 = "go";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pop_name", "new_ec");
        eventMapBuilderNewBuilder.appendParam("pop_type", str);
        eventMapBuilderNewBuilder.appendParam("button_name", str2);
        eventMapBuilderNewBuilder.appendParam(map);
        if (c1141870fiA == null || (c1142210fiiLJIIIIZZ = c1141870fiA.LJIIIIZZ()) == null || (strLIZ = c1142210fiiLJIIIIZZ.LIZ()) == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("ad_platform", strLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "ecommerceDialogClickMob", "(Lcom/ss/android/ugc/aweme/model/RedPacketData;Z)V", "0");
    }
}
