package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21070517Qu extends AbstractC21070617Qv {
    public final C21072517Ro LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21070517Qu) {
            return CheckNpe.checkEqual(((C21070517Qu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryViewModel$IconState$Visible:%s,%s,%s", LIZ());
    }

    public C21070517Qu(C21072517Ro info, boolean z) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = false;
        this.LIZJ = z;
    }
}
