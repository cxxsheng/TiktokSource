package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962470b2o {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962470b2o)) {
            return false;
        }
        C962470b2o c962470b2o = (C962470b2o) obj;
        return this.LIZ == c962470b2o.LIZ && this.LIZIZ == c962470b2o.LIZIZ && Intrinsics.areEqual(this.LIZJ, c962470b2o.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemParams(position=");
        sb.append(this.LIZ);
        sb.append(", bindCount=");
        sb.append(this.LIZIZ);
        sb.append(", configType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962470b2o(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
