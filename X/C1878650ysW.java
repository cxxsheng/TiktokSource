package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878650ysW {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1878650ysW) {
            return CheckNpe.checkEqual(((C1878650ysW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaInfo:%s,%s,%s", LIZ());
    }

    public C1878650ysW(String path, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
