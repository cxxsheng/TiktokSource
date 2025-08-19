package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0j27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269560j27 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "LeakDetectorSp", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("ld_memory_peak_dump_file", str)) != null) {
            editorPutString.commit();
        }
    }

    public static void LIZIZ(Context context, String str) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "LeakDetectorSp", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("ld_oom_dump_file", str)) != null) {
            editorPutString.commit();
        }
    }
}
