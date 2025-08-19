package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496640JSx {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C496640JSx) {
            return CheckNpe.checkEqual(((C496640JSx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreLoadDataEntity:%s,%s,%s", LIZ());
    }

    public C496640JSx(String url, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = false;
        this.LIZJ = j;
    }
}
