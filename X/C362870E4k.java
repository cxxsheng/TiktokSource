package X;

import android.content.Context;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362870E4k {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).getString(key, null);
    }

    public static void LIZIZ(Context context, String key, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).edit().putString(key, value).apply();
    }
}
