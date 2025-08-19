package X;

import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652520szn {
    public final DIYGiftCardInfo LIZ;
    public final C1652300szR LIZIZ;
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1652520szn) {
            return CheckNpe.checkEqual(((C1652520szn) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VMDIYInfo:%s,%s,%s", LIZIZ());
    }

    public final DIYGiftCardInfo LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final C1652300szR LIZLLL() {
        return this.LIZIZ;
    }

    public C1652520szn(DIYGiftCardInfo diyInfo, C1652300szR showImageInfo, long j) {
        Intrinsics.checkNotNullParameter(diyInfo, "diyInfo");
        Intrinsics.checkNotNullParameter(showImageInfo, "showImageInfo");
        this.LIZ = diyInfo;
        this.LIZIZ = showImageInfo;
        this.LIZJ = j;
    }
}
