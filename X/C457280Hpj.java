package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: X.0Hpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457280Hpj {
    public static void LIZ(Context context, C0IBU c0ibu, C466050I9g c466050I9g) {
        SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(context, c466050I9g);
        SharedPreferences sharedPreferencesLIZ2 = c0ibu.LIZ(c466050I9g);
        boolean z = false;
        if (sharedPreferencesLIZ.getBoolean("dr_install_migrate", false)) {
            return;
        }
        SharedPreferences sharedPreferencesLIZJ = c466050I9g.LIZJ();
        String string = sharedPreferencesLIZJ.getString("device_id", null);
        String string2 = sharedPreferencesLIZJ.getString("bd_did", null);
        String string3 = sharedPreferencesLIZJ.getString("install_id", null);
        String string4 = sharedPreferencesLIZJ.getString("ssid", null);
        SharedPreferences.Editor editorEdit = sharedPreferencesLIZ2.edit();
        if (!TextUtils.isEmpty(string)) {
            editorEdit.putString("device_id", string);
            z = true;
        }
        if (!TextUtils.isEmpty(string2)) {
            editorEdit.putString("bd_did", string2);
            z = true;
        }
        if (!TextUtils.isEmpty(string3)) {
            editorEdit.putString("install_id", string3);
            z = true;
        }
        if (!TextUtils.isEmpty(string4)) {
            editorEdit.putString("ssid", string4);
        } else {
            if (z) {
            }
            sharedPreferencesLIZ.edit().putBoolean("dr_install_migrate", true).apply();
        }
        editorEdit.apply();
        sharedPreferencesLIZ.edit().putBoolean("dr_install_migrate", true).apply();
    }
}
