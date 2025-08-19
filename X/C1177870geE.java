package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0geE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177870geE {
    public final boolean LIZ;
    public final float LIZIZ;
    public final ArrayList<PropertyHolder<?>> LIZJ;

    public C1177870geE() {
        this(false, 0.0f, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177870geE)) {
            return false;
        }
        C1177870geE c1177870geE = (C1177870geE) obj;
        return this.LIZ == c1177870geE.LIZ && Float.compare(this.LIZIZ, c1177870geE.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1177870geE.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((this.LIZ ? 1231 : 1237) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        ArrayList<PropertyHolder<?>> arrayList = this.LIZJ;
        return iFloatToIntBits + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundScrollStatus(inRange=");
        sb.append(this.LIZ);
        sb.append(", ratio=");
        sb.append(this.LIZIZ);
        sb.append(", targetHolders=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1177870geE(boolean z, float f, int i) {
        z = (i & 1) != 0 ? false : z;
        f = (i & 2) != 0 ? 1.0f : f;
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = null;
    }
}
