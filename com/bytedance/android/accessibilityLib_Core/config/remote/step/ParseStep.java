package com.bytedance.android.accessibilityLib_Core.config.remote.step;

import O.O;
import X.AbstractC563080Lvz;
import X.C084R;
import X.C563070Lvy;
import X.C563130Lw4;
import X.C563140Lw5;
import X.C563150Lw6;
import X.C563160Lw7;
import X.C563180Lw9;
import X.C563190LwA;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.EventTextType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.EventType;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ParseStep extends AbstractC563080Lvz<Boolean, List<? extends C084R>> {
    public final C563070Lvy LIZ;
    public List<C084R> LIZIZ;
    public boolean LIZJ;

    public ParseStep(C563070Lvy loadStep) {
        Intrinsics.checkNotNullParameter(loadStep, "loadStep");
        this.LIZ = loadStep;
    }

    public static C563140Lw5[] LIZLLL(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("hide_exclude")) {
                return null;
            }
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "hide_exclude");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C563140Lw5 c563140Lw5LIZIZ = LIZIZ(string);
                if (C563130Lw4.LIZIZ(c563140Lw5LIZIZ)) {
                    arrayList.add(c563140Lw5LIZIZ);
                }
            }
            if (!arrayList.isEmpty()) {
                return (C563140Lw5[]) arrayList.toArray(new C563140Lw5[0]);
            }
            return new C563140Lw5[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.ste.par4", "pahiexc6ds", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
            return null;
        }
    }

    public static C563140Lw5 LIZIZ(String str) throws NumberFormatException {
        int i;
        String string;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) str).toString(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        int i2 = -1;
        if (!listSplit$default.isEmpty()) {
            i = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
        } else {
            i = -1;
        }
        if (listSplit$default.size() > 1) {
            i2 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
        }
        String string2 = "";
        if (listSplit$default.size() <= 2) {
            string = "";
        } else {
            string = StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(2)).toString();
        }
        if (listSplit$default.size() > 3) {
            string2 = StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(3)).toString();
        }
        try {
            return new C563140Lw5(i, i2, string, string2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.ste.par4", "paaid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            return null;
        }
    }

    public static C563180Lw9 LJ(JSONObject jSONObject) {
        C563150Lw6 c563150Lw6;
        if (!jSONObject.has("label")) {
            return new C563180Lw9(0);
        }
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "label");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNull(jSONObject2);
            ArrayList arrayList2 = new ArrayList();
            if (jSONObject2.has("list")) {
                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "list");
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                    if (jSONObject3.has("value")) {
                        String string = JSONObjectProtectorUtils.getString(jSONObject3, "value");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c563150Lw6 = new C563150Lw6(string, true, null);
                    } else if (jSONObject3.has("aid")) {
                        String string2 = JSONObjectProtectorUtils.getString(jSONObject3, "aid");
                        Intrinsics.checkNotNull(string2);
                        c563150Lw6 = new C563150Lw6(string2, false, LIZIZ(string2));
                    }
                    arrayList2.add(c563150Lw6);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            if (jSONObject2.has("terms")) {
                JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "terms");
                int length3 = jSONArray3.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArray3, i3);
                    Intrinsics.checkNotNull(jSONObject4);
                    C563140Lw5 c563140Lw5LJFF = LJFF("aid", jSONObject4);
                    if (C563130Lw4.LIZIZ(c563140Lw5LJFF)) {
                        arrayList3.add(c563140Lw5LJFF);
                    }
                }
            }
            arrayList.add(new C563160Lw7(arrayList2, arrayList3));
        }
        return new C563180Lw9(arrayList);
    }

    public static List LIZJ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap;
        try {
            if (!jSONObject.has("event")) {
                return null;
            }
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "event");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String string = JSONObjectProtectorUtils.getString(jSONObject2, "type");
                EventType eventType = EventType.CLICK;
                if (!Intrinsics.areEqual(string, eventType.getValue())) {
                    eventType = EventType.CHECK;
                    if (!Intrinsics.areEqual(string, eventType.getValue())) {
                        eventType = EventType.UNCHECK;
                        if (!Intrinsics.areEqual(string, eventType.getValue())) {
                            eventType = EventType.MAP;
                            if (!Intrinsics.areEqual(string, eventType.getValue())) {
                                eventType = EventType.UNKNOWN;
                            }
                        }
                    }
                }
                if (eventType != EventType.UNKNOWN) {
                    Intrinsics.checkNotNull(jSONObject2);
                    C563180Lw9 c563180Lw9LJ = LJ(jSONObject2);
                    if (eventType == EventType.MAP) {
                        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "map");
                        Iterator<String> itKeys = jSONObject3.keys();
                        linkedHashMap = new LinkedHashMap();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (Intrinsics.areEqual(next, EventTextType.NUMBER.getValue())) {
                                JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, next);
                                Intrinsics.checkNotNull(jSONObject4);
                                linkedHashMap.put(next, LJ(jSONObject4));
                            } else {
                                EventTextType eventTextType = EventTextType.DEFAULT;
                                if (Intrinsics.areEqual(next, eventTextType.getValue()) && jSONObject3.has(eventTextType.getValue())) {
                                    JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject3, eventTextType.getValue());
                                    int length2 = jSONArray2.length();
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        JSONObject jSONObject5 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                                        String string2 = JSONObjectProtectorUtils.getString(jSONObject5, "text");
                                        Intrinsics.checkNotNull(jSONObject5);
                                        linkedHashMap.put(string2, LJ(jSONObject5));
                                    }
                                }
                            }
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    arrayList.add(new C563190LwA(eventType, c563180Lw9LJ, linkedHashMap));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.ste.par4", "paeconds", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parseEventConfigDsl error = ");
            sb2.append(e);
            sb2.append(".message");
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static C563140Lw5 LJFF(String str, JSONObject jSONObject) {
        try {
            if (!jSONObject.has(str)) {
                return null;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObject, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return LIZIZ(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.ste.par4", "pavide1ds", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x032a A[Catch: Exception -> 0x0372, TryCatch #5 {Exception -> 0x0372, blocks: (B:32:0x00aa, B:35:0x00c7, B:38:0x00e5, B:79:0x01fe, B:81:0x0207, B:116:0x02e8, B:117:0x0303, B:119:0x032a, B:123:0x0336, B:125:0x035c, B:124:0x0357, B:103:0x0298, B:97:0x026a, B:91:0x0244, B:88:0x0221, B:82:0x020a, B:78:0x01e3, B:75:0x01bf, B:62:0x017a, B:56:0x0155, B:50:0x012c, B:44:0x0103, B:126:0x0360, B:45:0x011d, B:47:0x0123, B:98:0x0285, B:100:0x028d, B:51:0x0147, B:53:0x014d, B:83:0x020c, B:85:0x021a, B:86:0x021d, B:63:0x0195, B:65:0x019d, B:66:0x01a3, B:68:0x01ab, B:70:0x01b0, B:72:0x01b8, B:73:0x01bb, B:89:0x023c, B:76:0x01da, B:39:0x00f4, B:41:0x00fa), top: B:146:0x00aa, inners: #0, #1, #3, #6, #7, #11, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0357 A[Catch: Exception -> 0x0372, TryCatch #5 {Exception -> 0x0372, blocks: (B:32:0x00aa, B:35:0x00c7, B:38:0x00e5, B:79:0x01fe, B:81:0x0207, B:116:0x02e8, B:117:0x0303, B:119:0x032a, B:123:0x0336, B:125:0x035c, B:124:0x0357, B:103:0x0298, B:97:0x026a, B:91:0x0244, B:88:0x0221, B:82:0x020a, B:78:0x01e3, B:75:0x01bf, B:62:0x017a, B:56:0x0155, B:50:0x012c, B:44:0x0103, B:126:0x0360, B:45:0x011d, B:47:0x0123, B:98:0x0285, B:100:0x028d, B:51:0x0147, B:53:0x014d, B:83:0x020c, B:85:0x021a, B:86:0x021d, B:63:0x0195, B:65:0x019d, B:66:0x01a3, B:68:0x01ab, B:70:0x01b0, B:72:0x01b8, B:73:0x01bb, B:89:0x023c, B:76:0x01da, B:39:0x00f4, B:41:0x00fa), top: B:146:0x00aa, inners: #0, #1, #3, #6, #7, #11, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.Boolean r47, kotlin.coroutines.Continuation<? super java.util.List<X.C084R>> r48) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.config.remote.step.ParseStep.LIZ(java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
