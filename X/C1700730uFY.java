package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700730uFY {
    public static final C1700730uFY LIZ = new C1700730uFY();

    public static SharedPreferences LIZ() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "MainTabPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @JvmStatic
    public static final void LIZIZ() {
        LIZ.getClass();
        LIZ().edit().putBoolean("shouldShowSwipeUpGuide1", false).apply();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        LIZ.getClass();
        return LIZ().getBoolean("shouldShowSwipeUpGuide1", true);
    }
}
