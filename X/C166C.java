package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.166C, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166C {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZIZ(RelationPoiCommonItem relationPoiCommonItem, PoiBundle poiBundle, String enterMethod) throws JSONException {
        String poiBackendType;
        String poiId;
        String coiReqId;
        SimplePoiInfoStruct poiInfo;
        SimplePoiInfoStruct poiInfo2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(relationPoiCommonItem, poiBundle, enterMethod);
        eventMapBuilderLIZJ.appendParam("enter_from", "poi_page");
        String str = "";
        if (relationPoiCommonItem == null || (poiInfo2 = relationPoiCommonItem.getPoiInfo()) == null || (poiBackendType = poiInfo2.getPoiBackendType()) == null) {
            poiBackendType = "";
        }
        eventMapBuilderLIZJ.appendParam("poi_backend_type", poiBackendType);
        if (relationPoiCommonItem == null || (poiInfo = relationPoiCommonItem.getPoiInfo()) == null || (poiId = poiInfo.getPoiId()) == null) {
            poiId = "";
        }
        eventMapBuilderLIZJ.appendParam("coi_poi_id", poiId);
        if (relationPoiCommonItem != null && (coiReqId = relationPoiCommonItem.getCoiReqId()) != null) {
            str = coiReqId;
        }
        eventMapBuilderLIZJ.appendParam("rec_poi_id", str);
        eventMapBuilderLIZJ.appendParam("enter_method", enterMethod);
        return eventMapBuilderLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZ(int r10, com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem r11, com.ss.android.ugc.aweme.poi.model.PoiBundle r12) {
        /*
            java.lang.String r8 = "poi_page"
            r3 = 0
            if (r11 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r0 = r11.getPoiInfo()
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.trackerParams
        Ld:
            java.lang.String r6 = "1"
            java.lang.String r5 = "poi_device_same_city"
            r4 = -1
            if (r0 == 0) goto L3a
            goto L17
        L15:
            r0 = r3
            goto Ld
        L17:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L37
            r1.<init>(r0)     // Catch: java.lang.Exception -> L37
            java.lang.String r0 = "poi_distance_m"
            boolean r0 = r1.has(r0)     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L2b
            java.lang.String r0 = "coi_poi_device_distance_m"
            int r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r1, r0)     // Catch: java.lang.Exception -> L37
            goto L2c
        L2b:
            r9 = -1
        L2c:
            boolean r0 = r1.has(r5)     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L55
            int r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r1, r5)     // Catch: java.lang.Exception -> L3c
            goto L55
        L37:
            r7 = move-exception
            r9 = -1
            goto L3d
        L3a:
            r7 = -1
            goto L57
        L3c:
            r7 = move-exception
        L3d:
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.new1.com3.f.coi2.coi6"
            java.lang.String r0 = "buildCoiCardEventBuilder"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r2, r6)
            java.lang.String r1 = "Parse trackerParamsJsonStr failed: "
            java.lang.String r0 = r7.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "CoiMobUtils"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        L55:
            r7 = r4
            r4 = r9
        L57:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = LIZJ(r11, r12, r8)
            if (r12 == 0) goto Ld3
            java.lang.String r1 = r12.sessionId
        L5f:
            java.lang.String r0 = "rec_enter_session_id"
            r2.appendParam(r0, r1)
            if (r12 == 0) goto Ld1
            long r0 = r12.poiDeviceDistance
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
        L70:
            java.lang.String r0 = "page_poi_device_distance_m"
            r2.appendParam(r0, r1)
            if (r12 == 0) goto Lcf
            java.lang.String r0 = r12.cityCode
        L79:
            boolean r0 = X.C160M.LIZJ(r0)
            if (r0 != 0) goto L81
            java.lang.String r6 = "0"
        L81:
            java.lang.String r0 = "page_poi_device_same_city"
            r2.appendParam(r0, r6)
            java.lang.String r0 = "poi_device_distance_m"
            r2.appendParam(r0, r4)
            r2.appendParam(r5, r7)
            java.lang.String r0 = "position"
            r2.appendParam(r0, r10)
            if (r11 == 0) goto Lcd
            com.ss.android.ugc.aweme.poi.coi.model.PoiSpuListModuleStruct r0 = r11.getProductInfo()
            if (r0 == 0) goto Lcd
            java.util.List r0 = r0.getSpuList()
            if (r0 == 0) goto Lcd
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lcd
            r0 = 0
        La8:
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = X.C1007370cDE.LIZLLL(r0)
            java.lang.String r0 = "coi_has_service"
            r2.appendParam(r0, r1)
            if (r12 == 0) goto Lc7
            java.lang.String r1 = r12.bizCode
            if (r1 == 0) goto Lc7
            java.lang.String r0 = "deliver"
            boolean r0 = r1.equals(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        Lc7:
            java.lang.String r0 = "is_deliver_poi"
            r2.appendParam(r0, r3)
            return r2
        Lcd:
            r0 = 1
            goto La8
        Lcf:
            r0 = r3
            goto L79
        Ld1:
            r1 = r3
            goto L70
        Ld3:
            r1 = r3
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C166C.LIZ(int, com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem, com.ss.android.ugc.aweme.poi.model.PoiBundle):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.model.PoiBundle LIZLLL(com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem r14, com.ss.android.ugc.aweme.poi.model.PoiBundle r15, int r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C166C.LIZLLL(com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem, com.ss.android.ugc.aweme.poi.model.PoiBundle, int):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZJ(com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem r14, com.ss.android.ugc.aweme.poi.model.PoiBundle r15, java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C166C.LIZJ(com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem, com.ss.android.ugc.aweme.poi.model.PoiBundle, java.lang.String):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }
}
