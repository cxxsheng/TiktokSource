package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522111Jg {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19522111Jg) {
            return CheckNpe.checkEqual(((C19522111Jg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NfcRooterError:%s,%s", LIZ());
    }

    public C19522111Jg() {
        this(GeckoXAdapter.INVALID_BUCKET_ID, "");
    }

    public C19522111Jg(String errCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = errCode;
        this.LIZIZ = errMsg;
    }
}
