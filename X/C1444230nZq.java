package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444230nZq {
    public static final /* synthetic */ int LIZJ = 0;
    public final Keva LIZ;
    public final String LIZIZ;

    public C1444230nZq(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LIZIZ = "has_dot_record_init";
    }

    public final C959100axN LIZ(String dotKey) {
        Intrinsics.checkNotNullParameter(dotKey, "dotKey");
        if (!this.LIZ.contains(dotKey)) {
            return new C959100axN(0);
        }
        return new C959100axN(this.LIZ.getInt(dotKey, 0));
    }

    public final void LIZIZ(String dotKey, C959100axN state) {
        Intrinsics.checkNotNullParameter(dotKey, "dotKey");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ.storeInt(dotKey, state.LIZ);
    }
}
