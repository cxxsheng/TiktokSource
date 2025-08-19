package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076240e0J {
    public final int LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1076240e0J)) {
            return false;
        }
        C1076240e0J c1076240e0J = (C1076240e0J) obj;
        return this.LIZ == c1076240e0J.LIZ && Float.compare(this.LIZIZ, c1076240e0J.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1076240e0J.LIZJ) && this.LIZLLL == c1076240e0J.LIZLLL;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        return ((iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryProgressParams(position=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", slidesPhotoPosition=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1076240e0J(int i, int i2, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = str;
        this.LIZLLL = i2;
    }
}
