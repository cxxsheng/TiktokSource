package X;

import com.google.gson.JsonObject;

/* renamed from: X.1Hkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371041Hkx extends C2370821Hkb {
    public boolean LIZJ;
    public JsonObject LIZLLL;

    @Override // X.C2370821Hkb
    public final String LIZJ() {
        String string;
        if (!this.LIZJ) {
            synchronized (this) {
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    JsonObject jsonObject = this.LIZLLL;
                    if (jsonObject != null) {
                        string = jsonObject.toString();
                    } else {
                        string = "";
                    }
                    this.LIZIZ = string;
                }
            }
        }
        return this.LIZIZ;
    }
}
