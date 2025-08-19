package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471050ISm {
    public final float LIZ;
    public final long LIZIZ;

    public C471050ISm() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471050ISm) {
            return CheckNpe.checkEqual(((C471050ISm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECWindowBubbleTextConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C471050ISm(int i) {
        this(13.0f, 4279638051L);
    }

    public C471050ISm(float f, long j) {
        this.LIZ = f;
        this.LIZIZ = j;
    }
}
