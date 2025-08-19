package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21630519eG {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21630519eG) {
            return CheckNpe.checkEqual(((C21630519eG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WechatGoldTaskState:%s,%s,%s", LIZ());
    }

    public C21630519eG(String aid, int i, int i2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
