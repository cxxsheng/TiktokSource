package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053807uP {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2053807uP) {
            return CheckNpe.checkEqual(((C2053807uP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PdNavInfo:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        if (this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(this.LIZLLL);
            sb.append('/');
            sb.append(this.LIZJ);
            return StringBuilderCache.release(sb);
        }
        return this.LIZ;
    }

    public C2053807uP(String nameStr, boolean z, int i) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        this.LIZ = nameStr;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = 1;
    }
}
