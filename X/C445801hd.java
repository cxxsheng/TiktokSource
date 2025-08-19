package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C445801hd {
    public final Function1<Context, View> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C445801hd) && Intrinsics.areEqual(this.LIZ, ((C445801hd) obj).LIZ);
    }

    public final int hashCode() {
        Function1<Context, View> function1 = this.LIZ;
        if (function1 == null) {
            return 0;
        }
        return function1.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTContentConfig(preCreateView=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C445801hd() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C445801hd(Function1<? super Context, ? extends View> function1) {
        this.LIZ = function1;
    }
}
