package X;

import android.content.Context;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21687819nV {
    public static int LIZ(int i, Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return KevaSpAopHook.getSharedPreferences(context, "profile_performance", 0).getInt(key, i);
    }

    public static void LIZIZ(int i, Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        KevaSpAopHook.getSharedPreferences(context, "profile_performance", 0).edit().putInt(key, i).apply();
    }
}
