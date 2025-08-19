package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iTJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247980iTJ {
    public final String LIZ;
    public Lifecycle.Event LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1247980iTJ)) {
            return false;
        }
        C1247980iTJ c1247980iTJ = (C1247980iTJ) obj;
        if (!TextUtils.equals(this.LIZ, c1247980iTJ.LIZ) || this.LIZIZ != c1247980iTJ.LIZIZ) {
            return false;
        }
        return true;
    }

    public C1247980iTJ(Activity activity, Lifecycle.Event event) {
        this.LIZ = activity.toString();
        this.LIZIZ = event;
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
        this.LIZJ = name;
        activity.hashCode();
    }
}
