package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960550azi {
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
        if (obj instanceof C960550azi) {
            return CheckNpe.checkEqual(((C960550azi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetSecondPageModel:%s,%s,%s", LIZ());
    }

    public C960550azi() {
        this("", "", false);
    }

    public C960550azi(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
