package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZPR, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPR {
    public static final C902410ZLo LIZ(String sei) throws JSONException {
        C902410ZLo c902410ZLoLIZIZ;
        Intrinsics.checkNotNullParameter(sei, "sei");
        JSONObject jSONObjectLJI = LJI(sei);
        if (jSONObjectLJI == null || !jSONObjectLJI.has("live_crop") || (c902410ZLoLIZIZ = C902410ZLo.LIZIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJI, "live_crop"))) == null || !c902410ZLoLIZIZ.LIZ()) {
            return null;
        }
        return c902410ZLoLIZIZ;
    }

    public static final JSONArray LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        try {
            JSONObject jSONObjectLJI = LJI(sei);
            if (jSONObjectLJI == null || !jSONObjectLJI.has("app_data")) {
                return null;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObjectLJI, "app_data");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new JSONArray(new JSONObject(new Regex("\\\\").replace(string, "")).optString("grids"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.pl.sei1", "ggri1", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.i("SeiUtils", O.C("parse sei: ", sei, " failed"));
            ALogger.i("SeiUtils", e.getMessage());
            return null;
        }
    }

    public static final double LIZLLL(JSONArray grids) {
        Double d;
        JSONObject jSONObject;
        Double dValueOf;
        Intrinsics.checkNotNullParameter(grids, "grids");
        if (grids.length() <= 0 || grids.opt(0) == null) {
            return 0.0d;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, grids.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Object objOpt = grids.opt(((IntIterator) it).nextInt());
            if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null) {
                float fOptDouble = (float) jSONObject.optDouble("w");
                float fOptDouble2 = (float) jSONObject.optDouble("h");
                double dOptDouble = jSONObject.optDouble("x");
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f && (dValueOf = Double.valueOf(dOptDouble)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.firstOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double LJ(JSONArray grids) {
        Double d;
        JSONObject jSONObject;
        Double dValueOf;
        Intrinsics.checkNotNullParameter(grids, "grids");
        if (grids.length() <= 0 || grids.opt(0) == null) {
            return 0.0d;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, grids.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Object objOpt = grids.opt(((IntIterator) it).nextInt());
            if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null) {
                float fOptDouble = (float) jSONObject.optDouble("w");
                float fOptDouble2 = (float) jSONObject.optDouble("h");
                double dOptDouble = jSONObject.optDouble("y");
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f && (dValueOf = Double.valueOf(dOptDouble)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.firstOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final JSONObject LJI(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    Object obj = rawSeiJsonObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return rawSeiJsonObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.pl.sei1", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.i("SeiUtils", e.getMessage());
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final double LIZJ(org.json.JSONArray r8) {
        /*
            java.lang.String r0 = "grids"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.length()
            if (r0 <= 0) goto L65
            r1 = 0
            java.lang.Object r0 = r8.opt(r1)
            if (r0 == 0) goto L65
            int r0 = r8.length()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r0.iterator()
        L23:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L68
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            java.lang.Object r2 = r8.opt(r0)
            boolean r0 = r2 instanceof org.json.JSONObject
            if (r0 == 0) goto L23
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            if (r2 == 0) goto L23
            java.lang.String r0 = "w"
            double r0 = r2.optDouble(r0)
            float r5 = (float) r0
            java.lang.String r0 = "h"
            double r0 = r2.optDouble(r0)
            float r4 = (float) r0
            java.lang.String r0 = "y"
            double r2 = r2.optDouble(r0)
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L23
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L23
            double r0 = (double) r4
            double r2 = r2 + r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            if (r0 == 0) goto L23
            r6.add(r0)
            goto L23
        L65:
            r2 = 0
            goto L7e
        L68:
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r6)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L65
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            java.lang.Double r0 = (java.lang.Double) r0
            if (r0 == 0) goto L65
            double r2 = r0.doubleValue()
        L7e:
            double r0 = LJ(r8)
            double r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZPR.LIZJ(org.json.JSONArray):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final double LJFF(org.json.JSONArray r8) {
        /*
            java.lang.String r0 = "grids"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.length()
            if (r0 <= 0) goto L65
            r1 = 0
            java.lang.Object r0 = r8.opt(r1)
            if (r0 == 0) goto L65
            int r0 = r8.length()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r0.iterator()
        L23:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L68
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            java.lang.Object r2 = r8.opt(r0)
            boolean r0 = r2 instanceof org.json.JSONObject
            if (r0 == 0) goto L23
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            if (r2 == 0) goto L23
            java.lang.String r0 = "w"
            double r0 = r2.optDouble(r0)
            float r5 = (float) r0
            java.lang.String r0 = "h"
            double r0 = r2.optDouble(r0)
            float r4 = (float) r0
            java.lang.String r0 = "x"
            double r2 = r2.optDouble(r0)
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L23
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L23
            double r0 = (double) r5
            double r2 = r2 + r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            if (r0 == 0) goto L23
            r6.add(r0)
            goto L23
        L65:
            r2 = 0
            goto L7e
        L68:
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r6)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L65
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            java.lang.Double r0 = (java.lang.Double) r0
            if (r0 == 0) goto L65
            double r2 = r0.doubleValue()
        L7e:
            double r0 = LIZLLL(r8)
            double r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZPR.LJFF(org.json.JSONArray):double");
    }
}
