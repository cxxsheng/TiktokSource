package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250040iWd {
    public static final List<AbstractC1250210iWu> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1250210iWu[]{new AbstractC1250210iWu() { // from class: X.0iWw
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 100;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "(";
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWv
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 100;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return ")";
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWt
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return CameraPositionSearchWaitTime.DEFAULT;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "||";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (!C1250040iWd.LIZLLL(obj) && !C1250040iWd.LIZLLL(obj2)) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWr
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 300;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "&&";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (C1250040iWd.LIZLLL(obj) && C1250040iWd.LIZLLL(obj2)) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWe
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 400;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "==";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            try {
                if ((obj instanceof Double) || (obj2 instanceof Double)) {
                    if (Double.parseDouble(String.valueOf(obj)) == Double.parseDouble(String.valueOf(obj2))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.sd.rul1.exp11.EQOperator", "exe", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(Intrinsics.areEqual(String.valueOf(obj), String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWf
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 400;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "!=";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            try {
                if ((obj instanceof Double) || (obj2 instanceof Double)) {
                    if (Double.parseDouble(String.valueOf(obj)) != Double.parseDouble(String.valueOf(obj2))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.sd.rul1.exp11.NEOperator", "exe", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(!Intrinsics.areEqual(String.valueOf(obj), String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWj
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return LivePhotoEditExperiments.DEFAULT;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return ">";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (Double.parseDouble(String.valueOf(obj)) > Double.parseDouble(String.valueOf(obj2))) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWn
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return LivePhotoEditExperiments.DEFAULT;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return ">=";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (Double.parseDouble(String.valueOf(obj)) >= Double.parseDouble(String.valueOf(obj2))) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWp
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return LivePhotoEditExperiments.DEFAULT;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "<";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (Double.parseDouble(String.valueOf(obj)) < Double.parseDouble(String.valueOf(obj2))) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWo
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return LivePhotoEditExperiments.DEFAULT;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "<=";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            boolean z;
            if (Double.parseDouble(String.valueOf(obj)) <= Double.parseDouble(String.valueOf(obj2))) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWl
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 600;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "+";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)) + Double.parseDouble(String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWm
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 600;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)) - Double.parseDouble(String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWk
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 700;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "*";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)) * Double.parseDouble(String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWi
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 700;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "/";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)) / Double.parseDouble(String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWq
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 700;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "%";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Long.valueOf(Long.parseLong(String.valueOf(obj)) % Long.parseLong(String.valueOf(obj2)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWg
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 700;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "in";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Boolean.valueOf(((List) GsonProtectorUtils.fromJson(C1250240iWx.LIZ, String.valueOf(obj2), new TypeToken<List<? extends String>>() { // from class: X.01lN
            }.getType())).contains(String.valueOf(obj)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWh
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 700;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "out";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Boolean.valueOf(!((List) GsonProtectorUtils.fromJson(C1250240iWx.LIZ, String.valueOf(obj2), new TypeToken<List<? extends String>>() { // from class: X.01lO
            }.getType())).contains(String.valueOf(obj)));
        }
    }, new AbstractC1250210iWu() { // from class: X.0iWs
        @Override // X.AbstractC1250210iWu
        public final int LIZIZ() {
            return 800;
        }

        @Override // X.AbstractC1250210iWu
        public final String LIZJ() {
            return "!";
        }

        @Override // X.AbstractC1250210iWu
        public final Object LIZ(Object obj, Object obj2) {
            return Boolean.valueOf(!C1250040iWd.LIZLLL(obj2));
        }
    }});

    public static boolean LIZLLL(Object obj) {
        String strValueOf = String.valueOf(obj);
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (Intrinsics.areEqual(lowerCase, "true")) {
            return true;
        }
        if (Intrinsics.areEqual(lowerCase, "false")) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not valid boolean, value = ");
        sb.append(lowerCase);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static boolean LIZ(List list) {
        Object objLIZ;
        Object obj;
        String lowerCase;
        String lowerCase2;
        if (list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() == 1 && ((obj = arrayList.get(0)) == null || (obj instanceof String))) {
            String str = (String) obj;
            if (str != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, "true")) {
                return true;
            }
            if (str != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
                lowerCase2 = str.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase2 = null;
            }
            if (Intrinsics.areEqual(lowerCase2, "false")) {
                return false;
            }
        }
        Stack stack = new Stack();
        for (Object obj2 : list) {
            if (obj2 instanceof AbstractC1250210iWu) {
                if (obj2 instanceof C1250190iWs) {
                    objLIZ = ((AbstractC1250210iWu) obj2).LIZ(null, stack.pop());
                } else {
                    objLIZ = ((AbstractC1250210iWu) obj2).LIZ(stack.pop(), stack.pop());
                }
                stack.push(objLIZ);
            } else {
                stack.push(obj2);
            }
        }
        return LIZLLL(stack.pop());
    }

    public static boolean LIZIZ(String str, Map map) {
        String lowerCase;
        String string;
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "true")) {
            return true;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            String string2 = StringsKt__StringsKt.trim((CharSequence) str).toString();
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.getDefault()");
            if (string2 != null) {
                String lowerCase2 = string2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                if (!Intrinsics.areEqual(lowerCase2, "false") && !map.isEmpty()) {
                    try {
                        boolean zLIZ = LIZ(LIZJ(str, map));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getParseExecuteResult expression=");
                        sb.append(str);
                        sb.append(" result=");
                        sb.append(zLIZ);
                        C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb));
                        return zLIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.hel2.sd.rul1.exp11.ParserExecutor", "getParseExecuteResult", "java/lang/Exception", ProfileManager.VERSION);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("expression", str);
                        for (Map.Entry entry : map.entrySet()) {
                            linkedHashMap.put(entry.getKey(), String.valueOf(((Function0) entry.getValue()).invoke()));
                        }
                        C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_parser_executor_result", linkedHashMap, 17));
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    public static List LIZJ(String str, Map map) {
        String strInvoke;
        ?? next;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt__StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null) {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) str2).toString(), "$@", " ", false, 4, (Object) null);
                Iterator it2 = LIZ.iterator();
                while (true) {
                    strInvoke = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((AbstractC1250210iWu) next).LIZJ(), strReplace$default)) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
                Function0 function0 = (Function0) map.get(strReplace$default);
                if (next != 0) {
                    strReplace$default = next;
                } else if (map.containsKey(strReplace$default)) {
                    if (function0 != null) {
                        strInvoke = function0.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseExpression ");
                    sb.append(strReplace$default);
                    sb.append('=');
                    sb.append((Object) strInvoke);
                    C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb));
                    strReplace$default = strInvoke;
                }
                arrayList2.add(strReplace$default);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Stack stack = new Stack();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!(next2 instanceof AbstractC1250210iWu)) {
                arrayList3.add(next2);
            } else if (next2 instanceof C1250230iWw) {
                stack.add(next2);
            } else if (next2 instanceof C1250220iWv) {
                while (!(stack.peek() instanceof C1250230iWw)) {
                    arrayList3.add(stack.pop());
                }
                stack.pop();
            } else {
                while ((!stack.isEmpty()) && ((AbstractC1250210iWu) next2).LIZIZ() <= ((AbstractC1250210iWu) stack.peek()).LIZIZ()) {
                    arrayList3.add(stack.pop());
                }
                stack.push(next2);
            }
        }
        while (!stack.isEmpty()) {
            arrayList3.add(stack.pop());
        }
        return arrayList3;
    }
}
