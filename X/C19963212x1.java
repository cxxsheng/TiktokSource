package X;

import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.12x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19963212x1 {
    public static boolean LIZ;
    public static C19963412x3 LIZIZ;
    public static final ConcurrentLinkedQueue<C967350bAg> LIZJ = new ConcurrentLinkedQueue<>();
    public static int LIZLLL = 4;

    /* JADX WARN: Removed duplicated region for block: B:38:0x006b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0048 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() throws org.json.JSONException {
        /*
            boolean r0 = X.C19963212x1.LIZ
            if (r0 != 0) goto L5
            return
        L5:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r1 = "scene"
            java.lang.String r0 = "time_series_feature_tracker"
            r9.put(r1, r0)
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
            com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesFeatureTrackerConfig r0 = X.C19963512x4.LIZ()
            if (r0 == 0) goto Lc1
            java.util.HashSet r5 = r0.getNotReportFeatureList()
            if (r5 == 0) goto Lc1
        L22:
            java.util.concurrent.ConcurrentLinkedQueue<X.0bAg> r0 = X.C19963212x1.LIZJ
            java.util.Iterator r8 = r0.iterator()
        L28:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r8.next()
            X.0ISC r0 = (X.C0ISC) r0
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.LIZ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r7 = r0.iterator()
        L48:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r6 = r7.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r1 = r6.getKey()
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r1.hashCode()
            switch(r0) {
                case -150697212: goto L79;
                case 55126294: goto La1;
                case 936651271: goto L82;
                case 1209000268: goto L98;
                default: goto L61;
            }
        L61:
            java.lang.Object r0 = r6.getKey()
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L48
            java.lang.Object r1 = r6.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r6.getValue()
            r2.put(r1, r0)
            goto L48
        L79:
            java.lang.String r0 = "feature_id"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La9
            goto L61
        L82:
            java.lang.String r0 = "report_index"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L61
            java.lang.Object r1 = r6.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r6.getValue()
            r2.put(r1, r0)
            goto L48
        L98:
            java.lang.String r0 = "feature_mode"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La9
            goto L61
        La1:
            java.lang.String r0 = "timestamp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L61
        La9:
            java.lang.Object r1 = r6.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r6.getValue()
            r3.put(r1, r0)
            goto L48
        Lb7:
            java.lang.String r0 = "schedule_feature_map"
            r3.put(r0, r2)
            r4.put(r3)
            goto L28
        Lc1:
            java.util.Set r5 = kotlin.collections.SetsKt__SetsKt.emptySet()
            goto L22
        Lc7:
            java.lang.String r1 = "schedule_feature_list"
            java.lang.String r0 = r4.toString()
            r9.put(r1, r0)
            java.lang.String r8 = "prf_schedule_feature_rpt"
            java.lang.String r10 = "com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesReportManager"
            java.lang.String r11 = "com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesReportManager"
            java.lang.String r12 = "timeSeriesFeatureReport"
            java.lang.String r13 = "()V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            java.util.concurrent.ConcurrentLinkedQueue<X.0bAg> r0 = X.C19963212x1.LIZJ
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19963212x1.LIZ():void");
    }
}
