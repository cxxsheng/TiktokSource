package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20298914Oa {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20298914Oa) {
            return CheckNpe.checkEqual(((C20298914Oa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetBubbleModel:%s,%s,%s", LIZ());
    }

    public C20298914Oa() {
        this("", "", false);
    }

    public C20298914Oa(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
