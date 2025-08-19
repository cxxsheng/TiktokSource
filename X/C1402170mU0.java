package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402170mU0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public C1402170mU0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1402170mU0)) {
            return false;
        }
        C1402170mU0 c1402170mU0 = (C1402170mU0) obj;
        return this.LIZ == c1402170mU0.LIZ && this.LIZIZ == c1402170mU0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1402170mU0.LIZJ) && this.LIZLLL == c1402170mU0.LIZLLL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetGuideShowParam(shouldShow=");
        sb.append(this.LIZ);
        sb.append(", forceShow=");
        sb.append(this.LIZIZ);
        sb.append(", guideEnterFrom=");
        sb.append(this.LIZJ);
        sb.append(", widgetGuideType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1402170mU0(int i) {
        this(0, null, false, true);
    }

    public C1402170mU0(int i, String str, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = i;
    }
}
