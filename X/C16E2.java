package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.ParamConfig;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.ParamPredicate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16E2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16E2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        return i != 3 ? i != 4 ? i != 5 ? i != 6 ? "" : "logic非法, 应为and或者or" : "allowed和forbidden属性不能同时存在" : "required属性不存在" : "name不存在或为空";
    }

    public static Pair LIZIZ(Params params, ParamConfig config) {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getParamPredicates() == null) {
            return new Pair(1, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (TextUtils.equals(config.getLogic(), "and")) {
            for (ParamPredicate paramPredicate : config.getParamPredicates()) {
                int iLIZJ = LIZJ(params, paramPredicate, true);
                String name = paramPredicate.getName();
                if (name == null) {
                    name = "";
                }
                if (params.has(name)) {
                    strValueOf2 = String.valueOf(params.get(name));
                } else {
                    strValueOf2 = null;
                }
                if (iLIZJ != 1) {
                    linkedHashMap.put(name, strValueOf2);
                } else {
                    linkedHashMap2.put(name, strValueOf2);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                return new Pair(2, linkedHashMap);
            }
            return new Pair(1, linkedHashMap2);
        }
        if (TextUtils.equals(config.getLogic(), "or")) {
            for (ParamPredicate paramPredicate2 : config.getParamPredicates()) {
                int iLIZJ2 = LIZJ(params, paramPredicate2, true);
                String name2 = paramPredicate2.getName();
                if (name2 == null) {
                    name2 = "";
                }
                if (params.has(name2)) {
                    strValueOf = String.valueOf(params.get(name2));
                } else {
                    strValueOf = null;
                }
                if (iLIZJ2 == 1) {
                    linkedHashMap2.put(name2, strValueOf);
                    return new Pair(Integer.valueOf(iLIZJ2), linkedHashMap2);
                }
                linkedHashMap.put(name2, strValueOf);
                if (iLIZJ2 > 2) {
                    return new Pair(Integer.valueOf(iLIZJ2), linkedHashMap);
                }
            }
            return new Pair(2, linkedHashMap);
        }
        return new Pair(6, null);
    }

    public static boolean LIZLLL(Object obj, String str, String str2) {
        if (TextUtils.equals(str, "number")) {
            if (obj instanceof Double) {
                return TextUtils.equals(str2, String.valueOf((int) ((Number) obj).doubleValue()));
            }
            return false;
        }
        return TextUtils.equals(str2, obj.toString());
    }

    public static int LIZJ(Params params, ParamPredicate paramPredicate, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramPredicate, "paramPredicate");
        if (!z && !paramPredicate.isVersionSupport()) {
            return 1;
        }
        if (TextUtils.isEmpty(paramPredicate.getName())) {
            return 3;
        }
        String parentName = paramPredicate.getParentName();
        String string = null;
        Object obj = null;
        if (parentName != null && parentName.length() > 0) {
            Object obj2 = params.get(parentName);
            if (obj2 == null) {
                return 3;
            }
            try {
                if (obj2 instanceof String) {
                    objCreateFailure = new JSONObject((String) obj2);
                } else {
                    objCreateFailure = FormatExtensionKtKt.toJSONObject(obj2);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob3.par43", "isparval", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null) {
                return 2;
            }
            return LIZJ(new C1002330c56(jSONObject), paramPredicate.copy(paramPredicate.name, paramPredicate.required, paramPredicate.type, paramPredicate.allowed, paramPredicate.forbidden, paramPredicate.errorMsg, null), true);
        }
        String name = paramPredicate.getName();
        Intrinsics.checkNotNull(name);
        if (params.has(name)) {
            Object obj3 = params.get(paramPredicate.getName());
            if (obj3 instanceof String) {
                string = (String) obj3;
            } else if (obj3 == null || (string = obj3.toString()) == null) {
                string = "";
            }
        }
        if (paramPredicate.getRequired() == null) {
            return 4;
        }
        if (paramPredicate.getRequired().booleanValue()) {
            if (TextUtils.isEmpty(string) || TextUtils.equals(string, "null")) {
                return 2;
            }
        } else if (string == null || string.length() == 0) {
            return 1;
        }
        String type = paramPredicate.getType();
        if (TextUtils.equals(type, "number")) {
            if (string != null) {
                int length = string.length();
                for (int i = 0; i < length; i++) {
                    if (Character.isDigit(string.charAt(i))) {
                    }
                }
            }
            return 2;
        }
        if (string == null) {
            return 2;
        }
        List<Object> allowed = paramPredicate.getAllowed();
        List<Object> forbidden = paramPredicate.getForbidden();
        if (allowed != null) {
            if (forbidden != null) {
                return 5;
            }
            Iterator<Object> it = allowed.iterator();
            while (it.hasNext()) {
                if (LIZLLL(it.next(), type, string)) {
                    return 1;
                }
            }
            return 2;
        }
        if (forbidden != null) {
            Iterator<Object> it2 = forbidden.iterator();
            while (it2.hasNext()) {
                if (LIZLLL(it2.next(), type, string)) {
                    return 2;
                }
            }
        }
        return 1;
    }
}
