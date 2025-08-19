package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0hlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220960hlj {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("thread_array")
    public String[] LIZIZ = {"LegoHandler", "AsyncInflateHandler"};

    @SerializedName("page_array")
    public String[] LIZJ = {"app", "main", "detail"};

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZJ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(boolean z) {
        this.LIZ = z;
    }

    public final void LJ(String[] strArr) {
        this.LIZJ = strArr;
    }

    public final void LJFF(String[] strArr) {
        this.LIZIZ = strArr;
    }
}
