package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1363505Fe {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1363505Fe) {
            return CheckNpe.checkEqual(((C1363505Fe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequentChatItemData:%s,%s,%s", LIZ());
    }

    public C1363505Fe(String content, long j, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
