package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X48, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X48 {
    public final int LIZ;
    public final String LIZIZ;
    public final float[] LIZJ;
    public final long LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BolderInfo(borderWidth=");
        sb.append(this.LIZ);
        sb.append(", borderColor=");
        sb.append(this.LIZIZ);
        sb.append(", radius=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", fadeInDuration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        float[] fArr = this.LIZJ;
        if (fArr != null) {
            iHashCode2 = Arrays.hashCode(fArr);
        }
        int i3 = (i2 + iHashCode2) * 31;
        long j = this.LIZLLL;
        return i3 + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0X48.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.ui.ECMallBolderView.Companion.BolderInfo");
        C0X48 c0x48 = (C0X48) obj;
        if (this.LIZ != c0x48.LIZ || !Intrinsics.areEqual(this.LIZIZ, c0x48.LIZIZ)) {
            return false;
        }
        float[] fArr = this.LIZJ;
        if (fArr != null) {
            float[] fArr2 = c0x48.LIZJ;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (c0x48.LIZJ != null) {
            return false;
        }
        if (this.LIZLLL == c0x48.LIZLLL) {
            return true;
        }
        return false;
    }

    public C0X48(long j, String str, float[] fArr, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = fArr;
        this.LIZLLL = j;
    }
}
