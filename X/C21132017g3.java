package X;

import Y.AConsumerS130S0100000_43;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21132017g3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final View view, final String str, final String channelId, final String interfaceId, final String methodId, final Throwable throwable) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17gw
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Integer num) throws JSONException {
                RevenueInstanceScope scope;
                InterfaceC1605870rmY interfaceC1605870rmY;
                InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                View view2 = view;
                String str2 = str;
                JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                jSONObjectLIZIZ.put("caller", "android");
                jSONObjectLIZIZ.put("callee", "lynx");
                AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                    scope = interfaceC1605870rmY.getScope();
                } else {
                    scope = null;
                }
                String strLIZ = abstractC21092417Zf.LIZ(scope);
                if (strLIZ != null) {
                    jSONObjectLIZIZ.put("service_version", strLIZ);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("channel_id", channelId);
                linkedHashMap.put("interface_id", interfaceId);
                linkedHashMap.put("method_id", methodId);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                if (jSONObject.length() <= 0) {
                    jSONObject = null;
                }
                JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("message", String.valueOf(throwable.getMessage()));
                linkedHashMap2.put("stacktrace", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                }
                interfaceC21138417h5.zo(view2, "ttlive_aio_foundation_biz_error", str2, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                return Unit.INSTANCE;
            }
        }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
    }

    public static void LIZIZ(final View view, final String str, final int i, final String channelId, final String interfaceId, final String methodId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17h1
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Integer num) throws JSONException {
                RevenueInstanceScope scope;
                InterfaceC1605870rmY interfaceC1605870rmY;
                InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                View view2 = view;
                String str2 = str;
                JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                String str3 = interfaceId;
                String str4 = methodId;
                if (str3 != null) {
                    jSONObjectLIZIZ.put("interface_id", str3);
                }
                if (str4 != null) {
                    jSONObjectLIZIZ.put("method_id", str4);
                }
                jSONObjectLIZIZ.put("caller", "android");
                jSONObjectLIZIZ.put("callee", "lynx");
                AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                    scope = interfaceC1605870rmY.getScope();
                } else {
                    scope = null;
                }
                String strLIZ = abstractC21092417Zf.LIZ(scope);
                if (strLIZ != null) {
                    jSONObjectLIZIZ.put("service_version", strLIZ);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("status", Integer.valueOf(i));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                if (jSONObject.length() <= 0) {
                    jSONObject = null;
                }
                JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str));
                String str5 = channelId;
                if (str5 != null) {
                    jSONObjectLIZIZ2.put("channel_id", str5);
                }
                for (Map.Entry entry3 : new LinkedHashMap().entrySet()) {
                    jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                }
                interfaceC21138417h5.zo(view2, "ttlive_aio_foundation_call_all", str2, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, true);
                return Unit.INSTANCE;
            }
        }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
    }

    public static void LIZJ(final View view, final String str, final String channelId, final String interfaceId, final String methodId, final Throwable throwable, final String caller, final String callee) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(callee, "callee");
        Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17gx
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Integer num) throws JSONException {
                RevenueInstanceScope scope;
                InterfaceC1605870rmY interfaceC1605870rmY;
                InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                View view2 = view;
                String str2 = str;
                JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                String str3 = callee;
                if (str3 != null) {
                    jSONObjectLIZIZ.put("interface_id", str3);
                }
                jSONObjectLIZIZ.put("caller", "android");
                jSONObjectLIZIZ.put("callee", "lynx");
                AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                    scope = interfaceC1605870rmY.getScope();
                } else {
                    scope = null;
                }
                String strLIZ = abstractC21092417Zf.LIZ(scope);
                if (strLIZ != null) {
                    jSONObjectLIZIZ.put("service_version", strLIZ);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("channel_id", channelId);
                linkedHashMap.put("interface_id", interfaceId);
                linkedHashMap.put("method_id", methodId);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                if (jSONObject.length() <= 0) {
                    jSONObject = null;
                }
                JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str));
                String str4 = caller;
                if (str4 != null) {
                    jSONObjectLIZIZ2.put("channel_id", str4);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("message", String.valueOf(throwable.getMessage()));
                linkedHashMap2.put("stacktrace", ExceptionsKt__ExceptionsKt.stackTraceToString(throwable));
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                }
                interfaceC21138417h5.zo(view2, "ttlive_aio_foundation_internal_error", str2, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                return Unit.INSTANCE;
            }
        }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
    }
}
