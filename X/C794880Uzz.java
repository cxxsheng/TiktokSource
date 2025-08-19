package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794880Uzz {
    public final String LIZ;
    public final String LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794880Uzz)) {
            return false;
        }
        C794880Uzz c794880Uzz = (C794880Uzz) obj;
        return Intrinsics.areEqual(this.LIZ, c794880Uzz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794880Uzz.LIZIZ) && this.LIZJ == c794880Uzz.LIZJ && this.LIZLLL == c794880Uzz.LIZLLL && Intrinsics.areEqual(this.LJ, c794880Uzz.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(phoneNumber=");
        sb.append(this.LIZ);
        sb.append(", codes=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", step=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C794880Uzz(String phoneNumber, String codes, Scene scene, Step step, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(codes, "codes");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = phoneNumber;
        this.LIZIZ = codes;
        this.LIZJ = scene;
        this.LIZLLL = step;
        this.LJ = map;
    }
}
