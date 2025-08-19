package X;

import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: X.0OFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620570OFo {
    public static final /* synthetic */ int LIZLLL = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();
    public double LIZIZ = -1.0d;
    public double LIZJ = -1.0d;

    public final void LIZ(String str, String str2, String str3) {
        HashMap<String, String> map = this.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = str3;
        }
        map.put(str, str2);
    }
}
