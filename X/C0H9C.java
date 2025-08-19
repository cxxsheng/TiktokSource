package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H9C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9C {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences.Editor editorPutString;
        try {
            String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            if (str != null && str.length() != 0 && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "reader_sdk_info", 0)) != null) {
                String string = sharedPreferences.getString("install_version_name", "");
                long j = sharedPreferences.getLong("install_time", 0L);
                if (Intrinsics.areEqual(string, str) && j > 0) {
                    LIZ = j;
                    return;
                }
                LIZ = SystemClock.elapsedRealtime();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (editorEdit != null && (editorPutLong = editorEdit.putLong("install_time", LIZ)) != null && (editorPutString = editorPutLong.putString("install_version_name", str)) != null) {
                    editorPutString.apply();
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
