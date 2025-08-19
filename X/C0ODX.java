package X;

import android.graphics.RectF;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ODX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODX {
    public final RectF LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C0ODX() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ODX) {
            return CheckNpe.checkEqual(((C0ODX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SectionPickerDecoration$SectionRenderInfo:%s,%s,%s", LIZ());
    }

    public C0ODX(int i) {
        this.LIZ = new RectF(Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f);
        this.LIZIZ = UserPublishActiveness.INVALID_VALUE;
        this.LIZJ = Integer.MIN_VALUE;
    }
}
