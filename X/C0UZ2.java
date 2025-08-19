package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.experiment.InterceptSchemaByParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0UZ2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZ2 {
    public static boolean LIZ(Uri uri) {
        Set<String> queryParameterNames;
        C0UQB c0uqb;
        List<String> listLIZIZ;
        Map<String, C0UZ4> mapLIZ;
        C0UZ3 c0uz3;
        Map<String, C0UZ4> mapLIZIZ = null;
        if (uri != null) {
            queryParameterNames = uri.getQueryParameterNames();
        } else {
            queryParameterNames = null;
        }
        if (queryParameterNames != null && !queryParameterNames.isEmpty() && (listLIZIZ = (c0uqb = (C0UQB) InterceptSchemaByParams.LIZIZ.getValue()).LIZIZ()) != null) {
            boolean zLIZIZ = false;
            int i = 0;
            for (Object obj : listLIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (queryParameterNames.contains(str)) {
                    Map<String, C0UZ3> mapLIZJ = c0uqb.LIZJ();
                    if (mapLIZJ != null) {
                        c0uz3 = mapLIZJ.get(str);
                    } else {
                        c0uz3 = null;
                    }
                    if (i == 0) {
                        zLIZIZ = LIZIZ(uri.getQueryParameter(str), c0uz3);
                    } else if (zLIZIZ && LIZIZ(uri.getQueryParameter(str), c0uz3)) {
                        zLIZIZ = true;
                    } else {
                        zLIZIZ = false;
                    }
                }
                i = i2;
            }
            if (zLIZIZ) {
                C0UQC c0uqcLIZ = c0uqb.LIZ();
                if (c0uqcLIZ != null) {
                    mapLIZ = c0uqcLIZ.LIZ();
                } else {
                    mapLIZ = null;
                }
                if (LIZJ(true, mapLIZ, uri)) {
                    C0UQC c0uqcLIZ2 = c0uqb.LIZ();
                    if (c0uqcLIZ2 != null) {
                        mapLIZIZ = c0uqcLIZ2.LIZIZ();
                    }
                    if (LIZJ(false, mapLIZIZ, uri)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return zLIZIZ;
        }
        return false;
    }

    public static boolean LIZIZ(String str, C0UZ3 c0uz3) {
        Object next;
        if (str == null || StringsKt__StringsKt.isBlank(str) || c0uz3 == null) {
            return false;
        }
        List<String> listLIZLLL = c0uz3.LIZLLL();
        if (listLIZLLL != null && listLIZLLL.contains(str)) {
            return false;
        }
        List<String> listLIZ = c0uz3.LIZ();
        if (listLIZ != null && listLIZ.contains(str)) {
            return true;
        }
        List<String> listLJ = c0uz3.LJ();
        Object obj = null;
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next, false, 2, null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                return false;
            }
        }
        List<String> listLIZIZ = c0uz3.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it2 = listLIZIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next2, false, 2, null)) {
                    obj = next2;
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                return true;
            }
        }
        Boolean boolLIZJ = c0uz3.LIZJ();
        if (boolLIZJ == null) {
            return false;
        }
        return boolLIZJ.booleanValue();
    }

    public static boolean LIZJ(boolean z, Map map, Uri routeUri) {
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        if (map == null) {
            return true;
        }
        Boolean boolValueOf = null;
        for (Map.Entry entry : map.entrySet()) {
            boolean z2 = false;
            if (StringsKt__StringsKt.contains((CharSequence) entry.getKey(), '.', false)) {
                List<String> listLIZ = C436301g6.LIZ((String) entry.getKey(), '.');
                if (((ArrayList) listLIZ).size() > 1) {
                    String str = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1);
                    String queryParameter = routeUri.getQueryParameter(str);
                    if (queryParameter != null && queryParameter.length() != 0) {
                        try {
                            String strOptString = new JSONObject(queryParameter).optString(str2);
                            C0UZ4 c0uz4 = (C0UZ4) entry.getValue();
                            if (StringsKt__StringsJVMKt.equals$default(c0uz4.LIZ(), "equal", false, 2, null)) {
                                if (z) {
                                    if ((boolValueOf == null || boolValueOf.booleanValue()) && strOptString.equals(c0uz4.LIZIZ())) {
                                        z2 = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z2);
                                } else {
                                    if ((boolValueOf == null || boolValueOf.booleanValue()) && !strOptString.equals(c0uz4.LIZIZ())) {
                                        z2 = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z2);
                                }
                            } else if (StringsKt__StringsJVMKt.equals$default(c0uz4.LIZ(), "nonnull", false, 2, null)) {
                                if (z) {
                                    if ((boolValueOf == null || boolValueOf.booleanValue()) && StringExtKt.isNotNullOrEmpty(strOptString)) {
                                        z2 = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z2);
                                } else {
                                    if ((boolValueOf == null || boolValueOf.booleanValue()) && !StringExtKt.isNotNullOrEmpty(strOptString)) {
                                        z2 = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z2);
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.ex.ECSearchInterceptSchemaAB", "isInterceptBySecondaryParams", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        }
        if (boolValueOf == null) {
            return true;
        }
        return boolValueOf.booleanValue();
    }
}
