package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20989516yA {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.04SB] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.04SB] */
    public static final C20989416y9 LIZ(AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(abstractC20957716t2, "<this>");
        AbstractC20956016sl abstractC20956016sl = abstractC20957716t2.LIZ;
        final int i = abstractC20956016sl.LIZLLL;
        final long j = abstractC20956016sl.LIZ;
        ?? r4 = new Object(i, j) { // from class: X.04SB

            @SerializedName("state")
            public final int LIZ;

            @SerializedName("channel_id")
            public final long LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C04SB) {
                    return CheckNpe.checkEqual(((C04SB) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("StateInfo:%s,%s", LIZ());
            }

            {
                this.LIZ = i;
                this.LIZIZ = j;
            }
        };
        AbstractC20956016sl abstractC20956016sl2 = abstractC20957716t2.LIZIZ;
        final int i2 = abstractC20956016sl2.LIZLLL;
        final long j2 = abstractC20956016sl2.LIZ;
        return new C20989416y9(r4, new Object(i2, j2) { // from class: X.04SB

            @SerializedName("state")
            public final int LIZ;

            @SerializedName("channel_id")
            public final long LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C04SB) {
                    return CheckNpe.checkEqual(((C04SB) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("StateInfo:%s,%s", LIZ());
            }

            {
                this.LIZ = i2;
                this.LIZIZ = j2;
            }
        });
    }
}
