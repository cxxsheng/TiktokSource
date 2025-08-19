package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969980bEv implements InterfaceC970000bEx {
    public final AigcEnhanceAlgorithmResult LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAigcCoreRet$EnhanceAlgorithmRet:%s", this.LIZ);
    }

    public C969980bEv(AigcEnhanceAlgorithmResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969980bEv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C969980bEv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
