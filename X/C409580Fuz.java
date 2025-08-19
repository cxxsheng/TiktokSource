package X;

import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409580Fuz {
    public final Function3<Integer, LocalAigcProcessResponse, Exception, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCDownloadResourceOutPut:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C409580Fuz(Function3<? super Integer, ? super LocalAigcProcessResponse, ? super Exception, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = onFinish;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409580Fuz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C409580Fuz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
