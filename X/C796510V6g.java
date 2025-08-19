package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796510V6g {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C796510V6g) {
            return CheckNpe.checkEqual(((C796510V6g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BindMobileFinishData:%s,%s,%s", LIZ());
    }

    public C796510V6g(String phone, String response) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = phone;
        this.LIZIZ = response;
        this.LIZJ = false;
    }
}
