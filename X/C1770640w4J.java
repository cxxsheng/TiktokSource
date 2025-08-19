package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770640w4J {
    public static volatile C1770640w4J LIZIZ;
    public final SharedPreferences LIZ;

    public C1770640w4J(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "litecam_sp", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.LIZ = sharedPreferences;
    }
}
