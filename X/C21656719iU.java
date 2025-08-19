package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21656719iU extends JSONObject {
    public int LIZ;

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C21656719iU() {
    }

    public final void LIZ() {
        this.LIZ += 6;
    }

    public C21656719iU(String str) {
        super(str);
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public final void LIZJ(int i, int i2, String str) throws JSONException {
        this.LIZ += str.length() + 4 + i2;
        put(str, i);
    }

    public final void LIZLLL(int i, long j, String str) throws JSONException {
        this.LIZ += str.length() + 4 + i;
        put(str, j);
    }

    public final void LJ(int i, String str, String str2) throws JSONException {
        this.LIZ += str.length() + 4 + i + 2;
        put(str, str2);
    }
}
