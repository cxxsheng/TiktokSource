package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739080vFP {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1739080vFP) {
            return CheckNpe.checkEqual(((C1739080vFP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyWordItem:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        int i = this.LIZIZ;
        if (i == 0) {
            return "commonly_used";
        }
        if (i == 1) {
            return "operation_configuration";
        }
        return "hot_query";
    }

    public C1739080vFP(String keyWord, int i) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        this.LIZ = keyWord;
        this.LIZIZ = i;
    }
}
