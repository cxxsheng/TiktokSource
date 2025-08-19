package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987616xr {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final IRoom LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Long.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20987616xr) {
            return CheckNpe.checkEqual(((C20987616xr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApplyParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final C20987716xs LIZIZ() {
        long jLongValue;
        Long longOrNull;
        C20987716xs c20987716xs = new C20987716xs();
        c20987716xs.LJIIJ(this.LIZIZ);
        c20987716xs.LJIILIIL(this.LIZJ);
        String str = this.LJFF;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c20987716xs.LJIILJJIL(jLongValue);
        c20987716xs.LJIIL(this.LJ);
        c20987716xs.LJII(this.LIZLLL);
        c20987716xs.LJIIJJI(this.LIZ);
        c20987716xs.LJIIIIZZ(this.LJI);
        c20987716xs.LJIIIZ(this.LJIIIZ);
        return c20987716xs;
    }

    public C20987616xr(int i, long j, long j2, int i2, String secToUserId, String toUserId, long j3, IRoom targetRoom, int i3, String clientAttachedInfo) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = secToUserId;
        this.LJFF = toUserId;
        this.LJI = j3;
        this.LJII = targetRoom;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = clientAttachedInfo;
    }
}
