package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326801Fvn extends C2326621FvV {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZJ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageStyleInLine:%s", this.LIZJ);
    }

    public C2326801Fvn(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZJ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326801Fvn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2326801Fvn) obj).LIZJ}, new Object[]{this.LIZJ});
    }
}
