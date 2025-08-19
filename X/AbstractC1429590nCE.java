package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0nCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1429590nCE<R> {
    public boolean LIZ = true;
    public InterfaceC1429600nCF LIZIZ;

    public abstract void LIZJ(Map<String, Object> map);

    public final void LIZ(Throwable th) {
        InterfaceC1429600nCF interfaceC1429600nCF;
        if (this.LIZ && (interfaceC1429600nCF = this.LIZIZ) != null) {
            interfaceC1429600nCF.LIZ(th);
        }
        this.LIZ = false;
    }

    public final void LIZIZ(R r) {
        InterfaceC1429600nCF interfaceC1429600nCF;
        if (this.LIZ && (interfaceC1429600nCF = this.LIZIZ) != null) {
            interfaceC1429600nCF.onSuccess(r);
        }
        this.LIZ = false;
    }

    public final void LIZLLL(String str, C1429620nCH c1429620nCH) {
        this.LIZIZ = c1429620nCH;
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return;
        }
        HashMap map = new HashMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        LIZJ(map);
    }
}
