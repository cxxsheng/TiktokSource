package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HLX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLX extends AbstractC465820I8j {
    public final Context LIZIZ;
    public final SharedPreferences LIZJ;
    public final C466050I9g LIZLLL;

    @Override // X.AbstractC465820I8j
    public final String[] LJFF() {
        String string = LJIIIZ("sim_serial_number").getString("sim_serial_number", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string.split("\n");
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final String LIZ(String str) {
        return LJIIIZ(str).getString(str, null);
    }

    @Override // X.AbstractC465820I8j
    public final void LIZLLL(String[] strArr) {
        if (strArr != null) {
            String strJoin = TextUtils.join("\n", strArr);
            if (!TextUtils.isEmpty(strJoin)) {
                SharedPreferences.Editor editorEdit = LJIIIZ("sim_serial_number").edit();
                editorEdit.putString("sim_serial_number", strJoin);
                editorEdit.apply();
            }
        }
    }

    public final SharedPreferences LJIIIZ(String str) {
        if (!"device_id".equals(str) && !"install_id".equals(str) && !"bd_did".equals(str)) {
            return C466460IAv.LIZ(this.LIZIZ, this.LIZLLL);
        }
        return this.LIZJ;
    }

    @Override // X.AbstractC465820I8j
    public final void LJ(List<String> list) {
        if (list == null) {
            return;
        }
        HashMap map = new HashMap();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                SharedPreferences sharedPreferencesLJIIIZ = LJIIIZ(str);
                SharedPreferences.Editor editorEdit = (SharedPreferences.Editor) map.get(sharedPreferencesLJIIIZ);
                if (editorEdit == null) {
                    editorEdit = LJIIIZ(str).edit();
                    map.put(sharedPreferencesLJIIIZ, editorEdit);
                }
                if (sharedPreferencesLJIIIZ != null && sharedPreferencesLJIIIZ.contains(str)) {
                    editorEdit.remove(str);
                }
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((SharedPreferences.Editor) ((Map.Entry) it.next()).getValue()).apply();
        }
        super.LJ(list);
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final void LIZIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor editorEdit = LJIIIZ(str).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }

    public C0HLX(Context context, SharedPreferences sharedPreferences, C466050I9g c466050I9g) {
        if (context != null) {
            this.LIZIZ = context;
            this.LIZJ = sharedPreferences;
            this.LIZLLL = c466050I9g;
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }
}
