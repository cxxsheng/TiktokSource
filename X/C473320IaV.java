package X;

import android.content.Context;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473320IaV {
    public static void LIZ(int i, Context context, boolean z) {
        KevaSpAopHook.getSharedPreferences(context, "method_trace_config_sp_file", 0).edit().putBoolean("method_trace_enabled", z).putInt("sample_rate", i).apply();
    }
}
