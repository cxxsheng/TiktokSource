package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315061Fcr {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2315061Fcr) {
            return CheckNpe.checkEqual(((C2315061Fcr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadDbBean:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2315061Fcr(String file_name, String resource_key, String uri, String res_name, long j, String businessKey) {
        Intrinsics.checkNotNullParameter(file_name, "file_name");
        Intrinsics.checkNotNullParameter(resource_key, "resource_key");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(res_name, "res_name");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        this.LIZ = file_name;
        this.LIZIZ = resource_key;
        this.LIZJ = uri;
        this.LIZLLL = res_name;
        this.LJ = j;
        this.LJFF = businessKey;
    }
}
