package X;

import com.google.gson.JsonObject;

/* renamed from: X.1Hky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371051Hky extends C2370821Hkb {
    public boolean LIZJ;
    public C681402eX<JsonObject> LIZLLL;

    @Override // X.C2370821Hkb
    public final String LIZJ() {
        String strLIZIZ;
        if (!this.LIZJ) {
            synchronized (this) {
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    C681402eX<JsonObject> c681402eX = this.LIZLLL;
                    if (c681402eX != null) {
                        strLIZIZ = c681402eX.LIZIZ();
                    } else {
                        strLIZIZ = "";
                    }
                    this.LIZIZ = strLIZIZ;
                    this.LIZLLL = null;
                }
            }
        }
        return this.LIZIZ;
    }
}
