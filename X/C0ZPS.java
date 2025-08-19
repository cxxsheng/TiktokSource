package X;

import O.O;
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
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZPS, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPS {
    public static final double LIZLLL(JSONArray grids) {
        Intrinsics.checkNotNullParameter(grids, "grids");
        return LJFF(grids) - LJII(grids);
    }

    public static final double LJIIIIZZ(JSONArray grids) {
        Intrinsics.checkNotNullParameter(grids, "grids");
        return LJ(grids) - LJI(grids);
    }

    public static final int LJIIJJI(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optInt("game_full_v2");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.pl.ut.sei1", "getPkInGameFull", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public static final JSONArray LIZJ(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("grids");
                if (jSONArrayOptJSONArray != null) {
                    return jSONArrayOptJSONArray;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ut.sei1", "getGridsByJson", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (jSONObject != null && (strOptString = jSONObject.optString("grids")) != null) {
            return new JSONArray(strOptString);
        }
        return null;
    }

    public static final float LJIIJ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("stream_size");
                if (jSONObjectOptJSONObject != null) {
                    return (float) JSONObjectProtectorUtils.getDouble(jSONObjectOptJSONObject, "game_ratio");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ut.sei1", "getPkGameRatio", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return 1.78f;
    }

    public static final JSONArray LIZIZ(String sei) {
        String str = "";
        Intrinsics.checkNotNullParameter(sei, "sei");
        try {
            JSONObject jSONObjectLJIIIZ = LJIIIZ(sei);
            if (jSONObjectLJIIIZ == null || !jSONObjectLJIIIZ.has("app_data")) {
                return null;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObjectLJIIIZ, "app_data");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new JSONArray(new JSONObject(new Regex("\\\\").replace(string, "")).optString("grids"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ut.sei1", "ggri1", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZLLL("SeiUtils", O.C("parse sei: ", sei, " failed"));
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            C21223317um.LIZLLL("SeiUtils", str);
            return null;
        }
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
                double dOptDouble = jSONObject.optDouble("x");
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f && (dValueOf = Double.valueOf(dOptDouble + fOptDouble)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.lastOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double LJFF(JSONArray grids) {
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
                if (fOptDouble > 0.0f && fOptDouble2 > 0.0f && (dValueOf = Double.valueOf(dOptDouble + fOptDouble2)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.lastOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double LJI(JSONArray grids) {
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

    public static final double LJII(JSONArray grids) {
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

    public static final JSONObject LJIIIZ(String str) {
        boolean z;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("info") && jSONObject.has("source") && Intrinsics.areEqual(jSONObject.optString("source"), "zego")) {
                    Object obj = jSONObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ut.sei1", "gjobbsei", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                C21223317um.LIZLLL("SeiUtils", message);
                return null;
            }
        }
        return null;
    }

    public static final C0ZN8 LIZ(String sei, boolean z) {
        JSONObject jSONObjectLJIIIZ;
        C0ZN8 c0zn8LIZ;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if ((z && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "live_crop", false, 2, (Object) null)) || (jSONObjectLJIIIZ = LJIIIZ(sei)) == null || !jSONObjectLJIIIZ.has("live_crop") || (c0zn8LIZ = C0ZN9.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIZ, "live_crop"))) == null || !c0zn8LIZ.LJI()) {
            return null;
        }
        return c0zn8LIZ;
    }
}
