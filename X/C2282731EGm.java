package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282731EGm {
    public final String LIZ;
    public final byte[] LIZIZ;
    public final TemplateBundle LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2282731EGm)) {
            return false;
        }
        C2282731EGm c2282731EGm = (C2282731EGm) obj;
        return Intrinsics.areEqual(this.LIZ, c2282731EGm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2282731EGm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2282731EGm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2282731EGm.LIZLLL) && this.LJ == c2282731EGm.LJ && this.LJFF == c2282731EGm.LJFF && this.LJI == c2282731EGm.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        byte[] bArr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        TemplateBundle templateBundle = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (templateBundle != null ? templateBundle.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((iHashCode3 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlenderPreloadItem(blenderInstanceId=");
        sb.append(this.LIZ);
        sb.append(", byteArray=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", templateBundle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", decodeSuccess=");
        sb.append(this.LJ);
        sb.append(", decodeStartTiming=");
        sb.append(this.LJFF);
        sb.append(", decodeEndTiming=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2282731EGm(String blenderInstanceId, byte[] bArr, TemplateBundle templateBundle, String schema, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(blenderInstanceId, "blenderInstanceId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = blenderInstanceId;
        this.LIZIZ = bArr;
        this.LIZJ = templateBundle;
        this.LIZLLL = schema;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = j2;
    }
}
