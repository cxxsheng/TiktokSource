package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19661411pR<T> implements InterfaceC19626311jm {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final T LIZLLL;

    public C19661411pR() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19661411pR)) {
            return false;
        }
        C19661411pR c19661411pR = (C19661411pR) obj;
        return this.LIZ == c19661411pR.LIZ && this.LIZIZ == c19661411pR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19661411pR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19661411pR.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        T t2 = this.LIZLLL;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonPageState(loading=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19661411pR(int i) {
        this(true, CameraPositionSearchWaitTime.DEFAULT, null, null);
    }

    public C19661411pR(boolean z, int i, String str, T t2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = t2;
    }

    public static C19661411pR LIZJ(C19661411pR c19661411pR, boolean z, int i, String str, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            z = c19661411pR.LIZ;
        }
        if ((i2 & 2) != 0) {
            i = c19661411pR.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            str = c19661411pR.LIZJ;
        }
        if ((i2 & 8) != 0) {
            obj = c19661411pR.LIZLLL;
        }
        c19661411pR.getClass();
        return new C19661411pR(z, i, str, obj);
    }
}
