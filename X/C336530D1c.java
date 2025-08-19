package X;

import com.google.gson.annotations.SerializedName;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336530D1c {
    public static Function0<Unit> LJ;

    @SerializedName("enable_jisoo")
    public final boolean LIZ;

    @SerializedName("uid")
    public final String LIZIZ;

    @SerializedName("enable_loop")
    public final boolean LIZJ;

    @SerializedName("loop_interval")
    public final int LIZLLL;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C336530D1c() {
        this(false, "", false, 3);
    }

    public final int LIZJ() {
        int i = this.LIZLLL;
        if (i < 1) {
            return 1;
        }
        return i;
    }

    public C336530D1c(boolean z, String uid, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = z;
        this.LIZIZ = uid;
        this.LIZJ = z2;
        this.LIZLLL = i;
    }
}
