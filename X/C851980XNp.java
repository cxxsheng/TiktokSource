package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851980XNp {
    public final int LIZ;
    public final String LIZIZ;
    public final C0KUW LIZJ;
    public final InterfaceC851870XNe LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final List<C851920XNj> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Long.valueOf(this.LJFF), this.LJI, Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C851980XNp) {
            return CheckNpe.checkEqual(((C851980XNp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayUploadParam:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C851980XNp(int i, String str, C0KUW uploadType, InterfaceC851870XNe trigger, String did, long j, String channel, int i2, String extra, List<C851920XNj> items) {
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = uploadType;
        this.LIZLLL = trigger;
        this.LJ = did;
        this.LJFF = j;
        this.LJI = channel;
        this.LJII = i2;
        this.LJIIIIZZ = extra;
        this.LJIIIZ = items;
    }
}
