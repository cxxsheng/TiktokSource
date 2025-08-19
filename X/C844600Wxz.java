package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844600Wxz extends AbstractC844610Wy0 {
    public final Throwable LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassroomCourseDataSource$RequestResult$Error:%s", this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C844600Wxz(Throwable throwable) {
        super(null);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZIZ = throwable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C844600Wxz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C844600Wxz) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
