package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092970eRI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1092970eRI() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1092970eRI) {
            return CheckNpe.checkEqual(((C1092970eRI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniLunaShareUrlSettings$MiniLunaShareUrlStruct:%s,%s,%s", LIZ());
    }

    public C1092970eRI(int i) {
        this.LIZ = "https://luna-web.douyin.com/feedback/index.html";
        this.LIZIZ = "https://api.amemv.com/falcon/fe_douyin_security_react/mortise/7dc7eca8-61cf-4de2-9f53-60dfea35b953";
        this.LIZJ = "https://api.amemv.com/falcon/fe_douyin_security_react/mortise/d57e279d-8d4b-4972-a8d9-9797528787e9";
    }
}
