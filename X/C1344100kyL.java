package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0kyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344100kyL {
    public static final String LIZIZ(Integer num) {
        if (num == null) {
            return "";
        }
        String str = new SimpleDateFormat("mm:ss", Locale.getDefault()).format(new Date(((int) Math.rint(num.intValue() / 1000.0d)) * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final List<String> LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("features");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.mo.dat19", "featuresList", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C0RK7.LIZIZ, O.C("parse template features fail,", e.getMessage()));
            return null;
        }
    }

    public static final boolean LIZJ(TemplateResponseItem templateResponseItem) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(templateResponseItem, "<this>");
        try {
            String extra = templateResponseItem.getExtra();
            if (extra == null) {
                extra = "";
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(extra).optJSONArray("features");
            boolean z = false;
            if (jSONArrayOptJSONArray != null) {
                Iterable iterableUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
                if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                    Iterator<Integer> it = iterableUntil.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, ((IntIterator) it).nextInt()), "AI_AVATAR")) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tem.mo.dat19", "isAIPortraitTemplate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final List LIZLLL(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(new JSONObject(str).optString("fragments"));
            int length = jSONArray.length();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                String strOptString = JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optString("gameplay_algorithm");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() <= 0) {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
                i++;
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.mo.dat19", "lvexgaslo", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C0RK7.LIZIZ, "TemplateDetailFragment", "get template game slots info fail");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("mv_id", j);
            eventMapBuilderNewBuilder.appendParam("type", "get game slot for flexible template, lvExtra");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1342610kvw.LIZ("pixel_plastic_gson_convert", mapBuilder);
            return null;
        }
    }

    public static final List LJ(long j, String str) {
        int length;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(new JSONObject(new JSONObject(str).optString("template_summary")).optString("slots"));
            int length2 = jSONArray.length();
            int i = 0;
            while (true) {
                boolean z2 = true;
                if (i >= length2) {
                    break;
                }
                JSONArray jSONArrayOptJSONArray = JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optJSONArray("processor");
                if (jSONArrayOptJSONArray != null) {
                    length = jSONArrayOptJSONArray.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(Boolean.valueOf(z));
                if (JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optInt("frozentime", -1) < 0) {
                    z2 = false;
                }
                arrayList.add(Boolean.valueOf(z2));
                i++;
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.mo.dat19", "temsum2gaslo", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C0RK7.LIZIZ, "TemplateDetailFragment", "get template game slots info fail");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("mv_id", j);
            eventMapBuilderNewBuilder.appendParam("type", "get game slot for flexible template, templateSummary");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1342610kvw.LIZ("pixel_plastic_gson_convert", mapBuilder);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[Catch: Exception -> 0x01ce, TryCatch #0 {Exception -> 0x01ce, blocks: (B:3:0x0009, B:6:0x001b, B:8:0x0032, B:10:0x0044, B:12:0x0066, B:17:0x0071, B:18:0x007b, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x0099, B:33:0x00ac, B:34:0x00b0, B:36:0x00b6, B:38:0x00c5, B:40:0x00cd, B:41:0x00cf, B:43:0x00d5, B:46:0x00e9, B:47:0x00ee, B:44:0x00d8, B:45:0x00e5, B:48:0x00ef, B:49:0x00fe, B:51:0x0104, B:82:0x01c4, B:83:0x01c7, B:52:0x011d, B:54:0x0134, B:56:0x0150, B:58:0x0156, B:59:0x015a, B:61:0x0160, B:66:0x0173, B:67:0x0177, B:69:0x017d, B:71:0x018c, B:73:0x0192, B:75:0x01a0, B:76:0x01a3, B:77:0x01a8, B:74:0x0195, B:78:0x01a9, B:79:0x01ad, B:81:0x01b3), top: B:90:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8 A[Catch: Exception -> 0x01ce, TryCatch #0 {Exception -> 0x01ce, blocks: (B:3:0x0009, B:6:0x001b, B:8:0x0032, B:10:0x0044, B:12:0x0066, B:17:0x0071, B:18:0x007b, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x0099, B:33:0x00ac, B:34:0x00b0, B:36:0x00b6, B:38:0x00c5, B:40:0x00cd, B:41:0x00cf, B:43:0x00d5, B:46:0x00e9, B:47:0x00ee, B:44:0x00d8, B:45:0x00e5, B:48:0x00ef, B:49:0x00fe, B:51:0x0104, B:82:0x01c4, B:83:0x01c7, B:52:0x011d, B:54:0x0134, B:56:0x0150, B:58:0x0156, B:59:0x015a, B:61:0x0160, B:66:0x0173, B:67:0x0177, B:69:0x017d, B:71:0x018c, B:73:0x0192, B:75:0x01a0, B:76:0x01a3, B:77:0x01a8, B:74:0x0195, B:78:0x01a9, B:79:0x01ad, B:81:0x01b3), top: B:90:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173 A[Catch: Exception -> 0x01ce, TryCatch #0 {Exception -> 0x01ce, blocks: (B:3:0x0009, B:6:0x001b, B:8:0x0032, B:10:0x0044, B:12:0x0066, B:17:0x0071, B:18:0x007b, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x0099, B:33:0x00ac, B:34:0x00b0, B:36:0x00b6, B:38:0x00c5, B:40:0x00cd, B:41:0x00cf, B:43:0x00d5, B:46:0x00e9, B:47:0x00ee, B:44:0x00d8, B:45:0x00e5, B:48:0x00ef, B:49:0x00fe, B:51:0x0104, B:82:0x01c4, B:83:0x01c7, B:52:0x011d, B:54:0x0134, B:56:0x0150, B:58:0x0156, B:59:0x015a, B:61:0x0160, B:66:0x0173, B:67:0x0177, B:69:0x017d, B:71:0x018c, B:73:0x0192, B:75:0x01a0, B:76:0x01a3, B:77:0x01a8, B:74:0x0195, B:78:0x01a9, B:79:0x01ad, B:81:0x01b3), top: B:90:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195 A[Catch: Exception -> 0x01ce, TryCatch #0 {Exception -> 0x01ce, blocks: (B:3:0x0009, B:6:0x001b, B:8:0x0032, B:10:0x0044, B:12:0x0066, B:17:0x0071, B:18:0x007b, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:28:0x0099, B:33:0x00ac, B:34:0x00b0, B:36:0x00b6, B:38:0x00c5, B:40:0x00cd, B:41:0x00cf, B:43:0x00d5, B:46:0x00e9, B:47:0x00ee, B:44:0x00d8, B:45:0x00e5, B:48:0x00ef, B:49:0x00fe, B:51:0x0104, B:82:0x01c4, B:83:0x01c7, B:52:0x011d, B:54:0x0134, B:56:0x0150, B:58:0x0156, B:59:0x015a, B:61:0x0160, B:66:0x0173, B:67:0x0177, B:69:0x017d, B:71:0x018c, B:73:0x0192, B:75:0x01a0, B:76:0x01a3, B:77:0x01a8, B:74:0x0195, B:78:0x01a9, B:79:0x01ad, B:81:0x01b3), top: B:90:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List LJFF(int r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1344100kyL.LJFF(int, java.lang.String):java.util.List");
    }
}
