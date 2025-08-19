package X;

import com.bytedance.ecg_engine.api.trace.StatusCode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1G5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330791G5i implements C1G5C {
    public static final C2330791G5i LIZIZ = new C2330791G5i(AbstractC2330871G5q.LIZ);
    public final C1G5D LIZ;

    @Override // X.C1G5C
    public final C1G5C LIZIZ(String str) {
        return this;
    }

    @Override // X.C1G5C
    public final C1G5C LIZJ(StatusCode statusCode, String str) {
        return this;
    }

    @Override // X.C1G5C
    public final void LIZLLL(long j, TimeUnit timeUnit) {
    }

    @Override // X.C1G5C
    public final C1G5C LJFF(String str, C1G5G c1g5g) {
        return this;
    }

    @Override // X.C1G5C
    public final C1G5C LJI(StatusCode statusCode) {
        return this;
    }

    @Override // X.C1G5C
    public final void end() {
    }

    @Override // X.C1G5C
    public final C1G5C setAttribute(String str, String str2) {
        return this;
    }

    @Override // X.C1G5C
    public final C1G5D LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropagatedSpan{");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2330791G5i(C1G5D c1g5d) {
        this.LIZ = c1g5d;
    }

    @Override // X.C1G5C
    public final C1G62 LJ(C1G62 c1g62) {
        return c1g62.LIZ(this);
    }
}
