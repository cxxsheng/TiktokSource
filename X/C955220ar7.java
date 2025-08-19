package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ar7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955220ar7 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visitType-");
        sb.append(this.LIZ);
        sb.append(",targetType-");
        sb.append(this.LIZIZ);
        sb.append(",specialType-");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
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
        if (!Intrinsics.areEqual(C955220ar7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.profile.model.NewUserPageType");
        C955220ar7 c955220ar7 = (C955220ar7) obj;
        if (this.LIZ == c955220ar7.LIZ && this.LIZIZ == c955220ar7.LIZIZ && this.LIZJ == c955220ar7.LIZJ) {
            return true;
        }
        return false;
    }

    public C955220ar7(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
