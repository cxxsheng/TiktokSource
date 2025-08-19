package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.util.CommonSubscribeSLOStatistic$onRequestSuccess$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389570F9c {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String api, long j, Throwable th) {
        C389660F9l c389660F9l;
        Intrinsics.checkNotNullParameter(api, "api");
        long jLIZIZ = C1F8P.LIZ().LIZIZ() - j;
        C0F9X.LIZ.getClass();
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRequestError unknown error ");
            sb.append((String) null);
            sb.append(' ');
            sb.append(th);
            c389660F9l = new C389660F9l(99, -1, StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRequestError unknown error ");
            sb2.append(th.getMessage());
            sb2.append(' ');
            sb2.append(th);
            c389660F9l = new C389660F9l(99, -1, StringBuilderCache.release(sb2));
        }
        LIZ(api, c389660F9l.LIZ, c389660F9l.LIZIZ, c389660F9l.LIZJ, null, jLIZIZ, null);
    }

    public static void LIZLLL(long j, final BaseResponse baseResponse, final String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        final long jLIZIZ = C1F8P.LIZ().LIZIZ() - j;
        C0F9X c0f9x = C0F9X.LIZ;
        Function2 function2 = new Function2() { // from class: X.0F9j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                String str;
                ServerTimeExtra serverTimeExtra;
                String str2 = api;
                BaseResponse baseResponse2 = baseResponse;
                long j2 = jLIZIZ;
                C389660F9l result = (C389660F9l) obj;
                Long l = (Long) obj2;
                Intrinsics.checkNotNullParameter(result, "result");
                int i = result.LIZ;
                int i2 = result.LIZIZ;
                String str3 = result.LIZJ;
                if (baseResponse2 != null && (serverTimeExtra = baseResponse2.LIZJ) != null) {
                    str = serverTimeExtra.LIZIZ;
                } else {
                    str = null;
                }
                C389570F9c.LIZ(str2, i, i2, str3, str, j2, l);
                return Unit.INSTANCE;
            }
        };
        c0f9x.getClass();
        if (baseResponse == null) {
            function2.invoke(C0F9X.LIZJ(-1, "response is null"), null);
            return;
        }
        int i = baseResponse.LIZ;
        if (i != 0) {
            String str = baseResponse.LIZIZ;
            if (str == null) {
                str = "";
            }
            function2.invoke(C0F9X.LIZJ(i, str), null);
            return;
        }
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) C0F9X.LIZIZ.getValue(), null, null, new CommonSubscribeSLOStatistic$onRequestSuccess$1(api, baseResponse, C1F8P.LIZ().LIZIZ(), function2, null), 3, null);
    }

    public static void LIZIZ(int i, long j, int i2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C389380F8j.LIZ(Integer.valueOf(i), "status", linkedHashMap);
        C389380F8j.LIZ(Integer.valueOf(i2), "error_code", linkedHashMap);
        if (str != null) {
            C389380F8j.LIZIZ("error_desc", str, linkedHashMap);
        }
        C389380F8j.LIZ(Long.valueOf(j), "duration", linkedHashMap);
        C389380F8j.LIZIZ("pop_id", str2, linkedHashMap);
        C389380F8j.LIZIZ("enter_from", str3, linkedHashMap);
        C384760Ew3.LIZIZ.onEvent("common_subscribe_panel_trigger", linkedHashMap);
    }

    public static void LIZ(String str, int i, int i2, String str2, String str3, long j, Long l) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C389380F8j.LIZIZ("api", str, linkedHashMap);
        C389380F8j.LIZ(Integer.valueOf(i), "status", linkedHashMap);
        C389380F8j.LIZ(Integer.valueOf(i2), "error_code", linkedHashMap);
        if (str2 != null) {
            C389380F8j.LIZIZ("error_desc", str2, linkedHashMap);
        }
        if (str3 != null) {
            C389380F8j.LIZIZ("log_id", str3, linkedHashMap);
        }
        C389380F8j.LIZ(Long.valueOf(j), "request_duration", linkedHashMap);
        if (l != null) {
            C389380F8j.LIZ(Long.valueOf(l.longValue()), "response_validation_duration", linkedHashMap);
        }
        C384760Ew3.LIZIZ.onEvent("common_subscribe_network_finish", linkedHashMap);
    }
}
