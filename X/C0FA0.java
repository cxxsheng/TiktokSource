package X;

import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FA0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FA0 {
    public static final C0FA0 LIZ = new C0FA0();

    public static C389670F9m LIZIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServiceAccount serviceAccount = (ServiceAccount) it.next();
            LIZ.getClass();
            C389670F9m c389670F9mLIZ = LIZ(serviceAccount);
            if (c389670F9mLIZ != null) {
                return c389670F9mLIZ;
            }
        }
        return null;
    }

    public static int LIZJ(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return -100001;
        }
        if (th instanceof UnknownHostException) {
            return -100002;
        }
        if (th instanceof ConnectException) {
            return -100003;
        }
        if (th instanceof CertPathValidatorException) {
            return -100004;
        }
        if (th instanceof SocketException) {
            return -100005;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0031 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C389670F9m LIZ(com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount r7) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FA0.LIZ(com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount):X.0F9m");
    }

    public static C389670F9m LIZLLL(int i, String str) {
        return new C389670F9m(5, i, str);
    }

    public static C389670F9m LJ(int i, String str) {
        return new C389670F9m(6, i, str);
    }
}
