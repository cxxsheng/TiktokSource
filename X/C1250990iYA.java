package X;

import android.app.Activity;
import android.content.Intent;

/* renamed from: X.0iYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1250990iYA {
    public String LIZIZ(Activity activity) {
        String str = (String) C1250930iY4.LIZIZ(activity, "mReferrer");
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1251120iYN LIZ(Activity activity, String str) {
        C1251090iYK c1251090iYK = C1251120iYN.LJIIL;
        String name = activity.getClass().getName();
        Intent intent = activity.getIntent();
        c1251090iYK.getClass();
        return C1251090iYK.LIZ(null, intent, name, str);
    }
}
