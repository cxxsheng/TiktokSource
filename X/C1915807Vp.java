package X;

import android.net.Uri;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1915807Vp {
    public static final InterfaceC1162204Zt<Room> LIZIZ(C07OB c07ob) {
        Intrinsics.checkNotNullParameter(c07ob, "<this>");
        return ((C1640506Ns) c07ob).b.getRoom();
    }

    public static final InterfaceC1910507To LJII(InterfaceC1910407Tn interfaceC1910407Tn) {
        Intrinsics.checkNotNullParameter(interfaceC1910407Tn, "<this>");
        return (InterfaceC1910507To) interfaceC1910407Tn.getAbility(InterfaceC1910507To.class);
    }

    public static final Integer LIZJ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return (Integer) LIZLLL(jsonObject, "status_code", AFLambdaS355S0000000_3.get$arr$(528), AFLambdaS355S0000000_3.get$arr$(529));
    }

    public static final String LJ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return (String) LIZLLL(jsonObject, "status_msg", AFLambdaS355S0000000_3.get$arr$(532), AFLambdaS355S0000000_3.get$arr$(533));
    }

    public static final InterfaceC1910507To LJI(IPaidSceneScope iPaidSceneScope) {
        Intrinsics.checkNotNullParameter(iPaidSceneScope, "<this>");
        InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(iPaidSceneScope).Pg(iPaidSceneScope.getSceneEnum());
        if (interfaceC1910407TnPg != null) {
            return LJII(interfaceC1910407TnPg);
        }
        return null;
    }

    public static final String LIZ(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            for (String str2 : params.keySet()) {
                if (!queryParameterNames.contains(str2)) {
                    builderBuildUpon.appendQueryParameter(str2, params.get(str2));
                }
            }
            return builderBuildUpon.build().toString();
        }
        return str;
    }

    public static final Uri LJFF(Uri uri, String value) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "url")) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        builderClearQuery.appendQueryParameter("url", value);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final <T> T LIZLLL(JsonObject jsonObject, String str, Function1<? super JsonPrimitive, Boolean> typeValidator, Function1<? super JsonPrimitive, ? extends T> valueGetter) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(typeValidator, "typeValidator");
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        AFLambdaS355S0000000_3 typeValidator2 = AFLambdaS355S0000000_3.get$arr$(530);
        AFLambdaS355S0000000_3 valueGetter2 = AFLambdaS355S0000000_3.get$arr$(531);
        Intrinsics.checkNotNullParameter(typeValidator2, "typeValidator");
        Intrinsics.checkNotNullParameter(valueGetter2, "valueGetter");
        if (!jsonObject.has(str) || (jsonElement = jsonObject.get(str)) == null || !((Boolean) typeValidator2.invoke(jsonElement)).booleanValue()) {
            return null;
        }
        valueGetter2.invoke(jsonElement);
        if (!typeValidator.invoke(jsonElement).booleanValue()) {
            return null;
        }
        return valueGetter.invoke(jsonElement);
    }
}
