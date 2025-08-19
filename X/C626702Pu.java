package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626702Pu {
    public static final Map<String, String> LIZ(Uri uri) {
        Object obj;
        boolean z;
        String strPrevious;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Object obj2 = null;
        try {
            HashMap map = new HashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    List<String> queryParameters = uri.getQueryParameters(str);
                    Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
                    ListIterator<String> listIterator = queryParameters.listIterator(queryParameters.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            strPrevious = listIterator.previous();
                            String str2 = strPrevious;
                            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                break;
                            }
                        } else {
                            strPrevious = null;
                            break;
                        }
                    }
                    String str3 = strPrevious;
                    if (str3 != null) {
                        map.put(str, str3);
                    }
                }
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ut.btm5", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        HashMap map2 = (HashMap) obj2;
        if (map2 == null) {
            return new HashMap();
        }
        return map2;
    }

    public static final void LIZIZ(final String schema, final String str, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str != null && str.length() != 0 && map != null) {
            ECHybrid.INSTANCE.getClass();
            ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0MwA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Unit unit;
                    C0N50 iHybridHostEventService;
                    Map<String, Object> map2 = map;
                    String str2 = schema;
                    String str3 = str;
                    try {
                        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(map2);
                        jSONObject.remove("mall_lynx_config");
                        Uri uri = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(C626702Pu.LIZ(uri));
                        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("business", "mall");
                            jSONObject3.put("location", str3);
                            jSONObject3.put("in_schema", jSONObject);
                            jSONObject3.put("out_schema", jSONObject2);
                            jSONObject3.put("origin_schema", str2);
                            iHybridHostEventService.logV3("schema_report", jSONObject3);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ut.BtmUtilsKt$reportSchemaDiff$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }
}
