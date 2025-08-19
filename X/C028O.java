package X;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028O {
    public static final Uri LIZ(Map params, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : params.entrySet()) {
            if (C1504030p8I.LIZIZ((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "schemaBuilder.build()");
        return uriBuild;
    }
}
