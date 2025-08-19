package X;

import android.text.TextUtils;
import com.ss.optimizer.live.sdk.dns.IDns;

/* renamed from: X.0OYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625430OYg {
    public static String LIZ(IDns iDns, String str) {
        if (!TextUtils.isEmpty(str) && iDns != null) {
            String strLookup = iDns.lookup(str);
            if (!TextUtils.isEmpty(strLookup)) {
                return strLookup;
            }
            return null;
        }
        return null;
    }
}
