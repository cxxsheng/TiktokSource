package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11MM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11MM {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(C11XA c11xa) {
        String strValueOf = String.valueOf(c11xa.LIZ.LIZ);
        if (!this.LIZ.isEmpty() && this.LIZ.containsKey(strValueOf)) {
            this.LIZ.remove(strValueOf);
        }
        C11L7.LIZ.LIZLLL(new C11L8(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.LIZ))), false);
    }
}
