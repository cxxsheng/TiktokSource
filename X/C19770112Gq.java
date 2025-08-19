package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.12Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19770112Gq {
    public static final SharedPreferences LIZ;

    static {
        SharedPreferences sharedPreferences;
        C12HE appInfo;
        Context contextLJFF;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (appInfo = interfaceC19768712GcLIZ.getAppInfo()) != null && (contextLJFF = appInfo.LJFF()) != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(contextLJFF, "outertest_version_records", 0);
        } else {
            sharedPreferences = null;
        }
        LIZ = sharedPreferences;
    }

    public static boolean LIZ() {
        C12HE appInfo;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ == null || (appInfo = interfaceC19768712GcLIZ.getAppInfo()) == null) {
            return false;
        }
        String strLJII = appInfo.LJII();
        SharedPreferences sharedPreferences = LIZ;
        if (sharedPreferences == null || sharedPreferences.getInt(strLJII, 0) != 1) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        C12HE appInfo;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && (appInfo = interfaceC19768712GcLIZ.getAppInfo()) != null) {
            String strLJII = appInfo.LJII();
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutInt = editorEdit.putInt(strLJII, 1)) != null) {
                editorPutInt.apply();
            }
        }
    }
}
