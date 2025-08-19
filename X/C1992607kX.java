package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07kX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992607kX {
    public static volatile C1992607kX LIZJ;
    public final List<C1992707kY> LIZ = new ArrayList();
    public Uri LIZIZ = null;

    public final String LIZ() {
        Uri uri = this.LIZIZ;
        if (uri == null) {
            return "";
        }
        return uri.toString();
    }

    public static final C1992607kX LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1992607kX.class) {
                if (LIZJ == null) {
                    LIZJ = new C1992607kX();
                }
            }
        }
        return LIZJ;
    }

    public final boolean LIZJ(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1992707kY c1992707kY = (C1992707kY) it.next();
                if (c1992707kY != null && TextUtils.equals(c1992707kY.LIZ, str)) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }
}
