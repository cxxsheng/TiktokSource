package X;

import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveTextFrom;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JOT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOT {
    public final String LIZ;
    public final SensitiveTextFrom LIZIZ;
    public final ArrayList<UnisusSecuritySearchResult> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JOT) {
            return CheckNpe.checkEqual(((C0JOT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleRecord:%s,%s,%s", LIZ());
    }

    public C0JOT(SensitiveTextFrom textFrom, String text, ArrayList detectResult) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textFrom, "textFrom");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        this.LIZ = text;
        this.LIZIZ = textFrom;
        this.LIZJ = detectResult;
    }
}
