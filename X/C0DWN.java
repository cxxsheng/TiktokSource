package X;

import com.bytedance.jedi.arch.Async;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0DWN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWN<T> extends Async<T> {
    public final Throwable LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fail(error=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Reflection.getOrCreateKotlinClass(this.LIZ.getClass()), this.LIZ.getMessage(), this.LIZ.getStackTrace()[0]});
    }

    public C0DWN(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = error;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0DWN)) {
            return false;
        }
        Throwable th = ((C0DWN) obj).LIZ;
        if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(this.LIZ.getClass()), Reflection.getOrCreateKotlinClass(th.getClass())) || !Intrinsics.areEqual(this.LIZ.getMessage(), th.getMessage()) || !Intrinsics.areEqual(this.LIZ.getStackTrace()[0], th.getStackTrace()[0])) {
            return false;
        }
        return true;
    }
}
