package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler.C2ImagePriority;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHJ implements Comparable<C1BHJ> {
    public final UrlModel a;
    public final C2ImagePriority b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public long f;

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2ImageReq(");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1BHJ c1bhj) {
        C1BHJ other = c1bhj;
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.c) {
            if (!this.c) {
                return 1;
            }
        } else if (this.c) {
            return -1;
        }
        int value = other.b.getValue() - this.b.getValue();
        if (value != 0) {
            return value;
        }
        return this.d - other.d;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1BHJ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler.C2ImageRequest");
        return Intrinsics.areEqual(this.a, ((C1BHJ) obj).a);
    }

    public C1BHJ(UrlModel urlModel, C2ImagePriority priority, boolean z, int i) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.a = urlModel;
        this.b = priority;
        this.c = z;
        this.d = i;
        this.e = false;
        this.f = -1L;
    }
}
