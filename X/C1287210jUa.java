package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0jUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287210jUa {
    public final int LIZ;
    public int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public int LJ = 1;
    public int LJFF;

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LJ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LIZIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1287210jUa) {
            C1287210jUa c1287210jUa = (C1287210jUa) obj;
            if (c1287210jUa.LIZ == this.LIZ && c1287210jUa.LIZLLL == this.LIZLLL) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1287210jUa(int i, int i2, long j, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
        this.LIZJ = j;
    }
}
