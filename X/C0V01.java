package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V01, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V01 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V01)) {
            return false;
        }
        C0V01 c0v01 = (C0V01) obj;
        return Intrinsics.areEqual(this.LIZ, c0v01.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v01.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v01.LIZJ) && this.LIZLLL == c0v01.LIZLLL && this.LJ == c0v01.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(phoneNumber=");
        sb.append(this.LIZ);
        sb.append(", password=");
        sb.append(this.LIZIZ);
        sb.append(", uidToVerify=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", step=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0V01(String phoneNumber, String password, String str, Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = phoneNumber;
        this.LIZIZ = password;
        this.LIZJ = str;
        this.LIZLLL = scene;
        this.LJ = step;
    }
}
