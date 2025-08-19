package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833610WgG {
    public static SharedPreferences LIZ() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "MainTabPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
