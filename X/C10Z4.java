package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Z4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Z4 implements C039G {
    public final View LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10Z4) && Intrinsics.areEqual(this.LIZ, ((C10Z4) obj).LIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        if (view == null) {
            return 0;
        }
        return view.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCreateViewPayPayload(view=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10Z4() {
        this(null);
    }

    public C10Z4(View view) {
        this.LIZ = view;
    }
}
