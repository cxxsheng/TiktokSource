package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395520mJH extends SlipEffect {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1395520mJH) {
            return CheckNpe.checkEqual(((C1395520mJH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlipEffect$NativeTextDiyEffect:%s,%s", LIZ());
    }

    public C1395520mJH(int i) {
        super(0);
        this.LIZ = i;
        this.LIZIZ = "自定义";
    }
}
