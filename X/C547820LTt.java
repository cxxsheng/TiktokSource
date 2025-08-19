package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547820LTt {
    public final String LIZ;
    public final WeakReference<View> LIZIZ;
    public final AtomicInteger LIZJ;

    public C547820LTt() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547820LTt) {
            return CheckNpe.checkEqual(((C547820LTt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageInfo:%s,%s,%s", LIZ());
    }

    public C547820LTt(String url, WeakReference viewRef) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        this.LIZ = url;
        this.LIZIZ = viewRef;
        this.LIZJ = atomicInteger;
    }
}
