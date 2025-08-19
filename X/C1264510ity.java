package X;

import org.json.JSONArray;

/* renamed from: X.0ity, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264510ity {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final C1251850iZY LIZLLL;

    public C1264510ity(boolean z, JSONArray jSONArray, int i, int i2) {
        C1251850iZY c1251850iZY;
        this.LIZ = 60000;
        this.LIZIZ = i;
        if (i2 > 0) {
            this.LIZ = i2;
        }
        this.LIZJ = z;
        if (jSONArray != null && jSONArray.length() >= 2) {
            c1251850iZY = new C1251850iZY(jSONArray);
        } else {
            c1251850iZY = null;
        }
        this.LIZLLL = c1251850iZY;
    }
}
