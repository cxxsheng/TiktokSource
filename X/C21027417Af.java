package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21027417Af {
    public final C17AX LIZ;
    public AbstractC21034217Cv LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Long LJFF;

    public C21027417Af(C17AX sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.LIZ = sender;
    }

    public final void LIZ(Function1<? super Map<String, Object>, Unit> function1) throws JSONException {
        C17NE<?> c17neM8;
        HashMap map = new HashMap();
        function1.invoke(map);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        C17AX c17ax = this.LIZ;
        c17ax.getClass();
        if (c17ax.LIZIZ) {
            C17MI c17mi = c17ax.LIZJ;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", jSONObject);
                return;
            }
            return;
        }
        c17ax.LIZ.offer(jSONObject);
    }
}
