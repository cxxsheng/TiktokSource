package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483460Iqr {
    @JvmStatic
    public static void LIZ(Context context, String appId) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("permission_");
        sb.append(appId);
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(context, StringBuilderCache.release(sb));
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null && (editorClear = editorEdit.clear()) != null) {
            editorClear.commit();
        }
    }
}
