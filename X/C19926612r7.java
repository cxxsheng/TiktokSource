package X;

import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19926612r7 {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final AuthInfoV4Response LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19926612r7) {
            return CheckNpe.checkEqual(((C19926612r7) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthInfoRequester$AuthInfoResult:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        if (this.LIZIZ + this.LIZJ < System.currentTimeMillis()) {
            return false;
        }
        AuthInfoV4Response authInfoV4Response = this.LIZLLL;
        if (authInfoV4Response.status_code != 0 || authInfoV4Response.LJJLIIIJLJLI() == null) {
            return false;
        }
        return true;
    }

    public C19926612r7(String requestKey, long j, AuthInfoV4Response authInfoV4Response) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(authInfoV4Response, "authInfoV4Response");
        this.LIZ = requestKey;
        this.LIZIZ = j;
        this.LIZJ = 60000L;
        this.LIZLLL = authInfoV4Response;
    }
}
