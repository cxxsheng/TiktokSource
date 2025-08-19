package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290190BIw implements ICrashCallback {
    public static final C290190BIw a = new C290190BIw();

    @Override // com.bytedance.crash.ICrashCallback
    public final void onCrash(CrashType crashType, String str, Thread thread) {
        Intrinsics.checkNotNullParameter(crashType, "<unused var>");
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "mall_stability_sp", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> stringSet = sharedPreferences.getStringSet("mall_crash_time", null);
        if (stringSet != null && stringSet.size() < 100) {
            linkedHashSet.addAll(stringSet);
        }
        linkedHashSet.add(String.valueOf(System.currentTimeMillis()));
        sharedPreferences.edit().putStringSet("mall_crash_time", linkedHashSet).commit();
    }
}
