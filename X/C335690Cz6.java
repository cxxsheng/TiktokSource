package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Cz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335690Cz6 {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("enable_force_change")
    public final boolean LIZ;

    @SerializedName("force_slice")
    public final boolean LIZIZ;

    public C335690Cz6() {
        this(false, false);
    }

    public final Integer LIZ() {
        int i;
        if (this.LIZ) {
            if (this.LIZIZ) {
                i = 1;
            } else {
                i = 0;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    public C335690Cz6(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
