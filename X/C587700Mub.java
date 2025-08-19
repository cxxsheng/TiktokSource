package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Mub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587700Mub {
    public static final void LIZ(Object obj, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (!StringsKt__StringsKt.isBlank(str) && obj != null) {
            map.put(str, obj);
        }
    }

    public static final void LIZIZ(final ECMallFeed mallFeed, final String schema, final String str) {
        Intrinsics.checkNotNullParameter(mallFeed, "mallFeed");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str != null && str.length() != 0) {
            ECHybrid.INSTANCE.getClass();
            ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mw9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Unit unit;
                    C0N50 iHybridHostEventService;
                    long jLongValue;
                    ECMallFeed eCMallFeed = mallFeed;
                    String str2 = schema;
                    String str3 = str;
                    try {
                        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(eCMallFeed.LIZIZ.getGlobalProps());
                        jSONObject.remove("mall_lynx_config");
                        Uri uri = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(C626502Ps.LJI(uri));
                        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("business", "mall");
                            jSONObject3.put("location", str3);
                            jSONObject3.put("in_schema", jSONObject);
                            jSONObject3.put("out_schema", jSONObject2);
                            jSONObject3.put("origin_schema", str2);
                            Long l = eCMallFeed.LIZJ.LJIJI;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            jSONObject3.put("gecko_id", jLongValue);
                            iHybridHostEventService.logV3("schema_report", jSONObject3);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.js.ECMallOpenSchemaJsbKt$reportSchemaDiff$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }
}
