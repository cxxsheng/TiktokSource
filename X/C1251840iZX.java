package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251840iZX {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ});
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{activityHash=");
        sb.append(this.LIZ);
        sb.append(", activityClassName=");
        sb.append(this.LIZIZ);
        sb.append(", stage=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1251840iZX) {
            C1251840iZX c1251840iZX = (C1251840iZX) obj;
            if (c1251840iZX.LIZ == this.LIZ && C1250900iY1.LIZ().LIZ(c1251840iZX.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c1251840iZX.LIZJ, this.LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1251840iZX(Activity activity, String str) {
        this.LIZJ = str;
        new WeakReference(activity);
        this.LIZ = activity.hashCode();
        this.LIZIZ = activity.getClass().getName();
    }
}
