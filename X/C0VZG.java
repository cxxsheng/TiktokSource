package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VZG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZG {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "token_shared_preference", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = sharedPreferences.getString("X-Tt-Token", "");
        if (string != null && string.length() != 0) {
            linkedHashMap.put("x-tt-token", string);
            linkedHashMap.put("sdk-version", "2");
            linkedHashMap.put("passport-sdk-version", "601138");
        }
        return linkedHashMap;
    }
}
