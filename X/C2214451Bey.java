package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Bey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214451Bey {
    public String LIZ;
    public String LIZIZ;
    public Object LIZJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Bez] */
    public final C2214461Bez LIZ() {
        ?? r1 = new Object() { // from class: X.1Bez

            @SerializedName("module")
            public String LIZ;

            @SerializedName("event")
            public String LIZIZ;

            @SerializedName("data")
            public Object LIZJ;

            public final void LIZ(Object obj) {
                this.LIZJ = obj;
            }

            public final void LIZIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZJ(String str) {
                this.LIZ = str;
            }
        };
        r1.LIZJ(this.LIZ);
        r1.LIZIZ(this.LIZIZ);
        r1.LIZ(this.LIZJ);
        return r1;
    }
}
