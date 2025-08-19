package X;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;

/* renamed from: X.0HvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C460710HvG {
    public String LIZ;
    public String LIZIZ;
    public Activity LIZJ;
    public String LIZLLL;
    public String LJ = "";
    public boolean LJFF = false;
    public ArrayList<String> LJI = new ArrayList<>();

    public final void LIZ(Activity activity) {
        this.LIZJ = activity;
        String string = this.LJ;
        if (TextUtils.isEmpty(string)) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, "ssoDeviceID", 0);
            string = sharedPreferences.getString("device_id", "");
            if (TextUtils.isEmpty(string)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                string = C460700HvF.LJIIIIZZ();
                editorEdit.putString("device_id", string);
                editorEdit.commit();
            }
        }
        this.LJ = string;
    }
}
