package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12W5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W5 {
    public final C19807512Va LIZ;
    public final Context LIZIZ;
    public final Lazy LIZJ;
    public final C12VK LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12W5)) {
            return false;
        }
        C12W5 c12w5 = (C12W5) obj;
        return Intrinsics.areEqual(this.LIZ, c12w5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12w5.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Context context = this.LIZIZ;
        return iHashCode + (context == null ? 0 : context.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptorModel(nativeModel=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12W5(Context context, C19807512Va nativeModel) {
        Intrinsics.checkNotNullParameter(nativeModel, "nativeModel");
        this.LIZ = nativeModel;
        this.LIZIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 444));
        this.LIZLLL = nativeModel.LIZLLL;
    }
}
