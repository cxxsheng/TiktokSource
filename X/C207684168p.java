package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.168p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207684168p implements InterfaceC207680168l {
    public final String LIZ;
    public final JSONObject LIZIZ = new JSONObject();

    @Override // X.InterfaceC207680168l
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.InterfaceC207680168l
    public final JSONObject toJson() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC207680168l
    public final void put(Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        this.LIZIZ.put("suffix", obj);
    }

    public C207684168p(String str) {
        this.LIZ = "";
        this.LIZ = str;
    }

    @Override // X.InterfaceC207680168l
    public final void put(String str, Object obj) throws JSONException {
        this.LIZIZ.put(str, obj);
    }
}
