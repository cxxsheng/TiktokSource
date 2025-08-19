package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20881116gg {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20881116gg) {
            return CheckNpe.checkEqual(((C20881116gg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterRoomFirstSeiChecker$FirstSEI:%s,%s", LIZ());
    }

    public C20881116gg(String rawSei, boolean z) {
        Intrinsics.checkNotNullParameter(rawSei, "rawSei");
        this.LIZ = rawSei;
        this.LIZIZ = z;
    }
}
