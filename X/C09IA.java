package X;

import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IA<T> extends C09I5<T> {
    public final Exception LIZIZ;
    public BaseResponse LIZJ;
    public List<Header> LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    @Override // X.C09I5
    public final String toString() {
        return CheckNpe.toStringFormat("Result$Error:%s", this.LIZIZ);
    }

    public C09IA(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZIZ = exception;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09IA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C09IA) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
