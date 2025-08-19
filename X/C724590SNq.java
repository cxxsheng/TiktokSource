package X;

import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0SNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724590SNq {
    public static final C724590SNq LIZIZ = new C724590SNq();
    public final Map<String, C826260WMr> LIZ = new HashMap();

    public final MutableLiveData LIZ(String str) {
        if (!((HashMap) this.LIZ).containsKey(str)) {
            ((HashMap) this.LIZ).put(str, new C826260WMr());
        }
        return (MutableLiveData) ((HashMap) this.LIZ).get(str);
    }
}
